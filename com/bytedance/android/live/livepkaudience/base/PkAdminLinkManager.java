package com.bytedance.android.live.livepkaudience.base;

import X.C0CAA;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C294070BXu;
import X.C304860BqT;
import X.C316620CMn;
import X.C945080aal;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult;
import com.bytedance.android.livesdk.chatroom.model.interact.KickOutResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse;
import com.bytedance.android.livesdk.config.link.PkLinkABUtils;
import com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge;
import com.bytedance.android.livesdk.message.model.LinkMicMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S3100100_6;
import kotlin.jvm.internal.ALambdaS3S2100100_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class PkAdminLinkManager implements OnMessageListener {
    public final DataCenter a;
    public final IMessageManager b;
    public final CompositeDisposable c;
    public final Room d;
    public final boolean e;
    public final ArrayList<C0CAA> f;
    public final HashSet<String> g;
    public final HashSet<String> h;
    public boolean i;

    public final void LIZIZ() {
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        if (!this.c.isDisposed()) {
            this.c.dispose();
        }
        this.f.clear();
        this.g.clear();
        this.h.clear();
    }

    public final void LIZ(C0CAA linkListener) {
        Intrinsics.checkNotNullParameter(linkListener, "linkListener");
        this.f.add(linkListener);
    }

    public final void LJFF(C0CAA linkListener) {
        Intrinsics.checkNotNullParameter(linkListener, "linkListener");
        if (this.f.contains(linkListener)) {
            this.f.remove(linkListener);
        }
    }

    public PkAdminLinkManager(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.b = (IMessageManager) dataCenter.get("data_message_manager");
        this.c = new CompositeDisposable();
        Object obj = dataCenter.get("data_room", (String) new Room());
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.d = (Room) obj;
        Object obj2 = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        this.e = ((Boolean) obj2).booleanValue();
        this.f = new ArrayList<>();
        this.g = new HashSet<>();
        this.h = new HashSet<>();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        if (iMessage instanceof LinkMicMessage) {
            LinkMicMessage linkMicMessage = (LinkMicMessage) iMessage;
            int type = (int) linkMicMessage.getType();
            if (type != 13) {
                if (type == 14) {
                    C316620CMn.LJJIIJZLJL(linkMicMessage, linkMicMessage.mChannelId, (int) linkMicMessage.getType(), System.currentTimeMillis(), new JSONObject());
                    Iterator<C0CAA> it = this.f.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        C0CAA next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        next.M5(linkMicMessage);
                    }
                    return;
                }
                return;
            }
            int i = linkMicMessage.replyType;
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIIL(jSONObject, "reply_type", i);
            C316620CMn.LJJIIJZLJL(linkMicMessage, linkMicMessage.mChannelId, (int) linkMicMessage.getType(), System.currentTimeMillis(), jSONObject);
            C316620CMn.LJJIIJZLJL(linkMicMessage, linkMicMessage.mChannelId, (int) linkMicMessage.getType(), System.currentTimeMillis(), new JSONObject());
            Iterator<C0CAA> it2 = this.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                C0CAA next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                next2.Q5(linkMicMessage);
            }
        }
    }

    public final void LJ(String uid, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (this.g.contains(uid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("permit request already sent for ");
            sb.append(uid);
            ALogger.e("ttlive_pk", StringBuilderCache.release(sb));
            return;
        }
        if (C294070BXu.LIZ().getChannelId() != 0 && !PkLinkABUtils.INSTANCE.canOpenAudienceLinkInPk()) {
            ToastUtil.centerToast(R.string.__res_0x7f119ae5);
            return;
        }
        this.g.add(uid);
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        long id = this.d.getId();
        uid.toString();
        Single<C12M5<PermitResponse>> singlePermit = linkApi.permit(id, uid, uid, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.c.add(singlePermit.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS3S2100100_6(this, uid, str, jCurrentTimeMillis, 8), 223), new AConsumerS94S0100000_6((Function1) new ALambdaS3S2100100_6(this, uid, str, jCurrentTimeMillis, 9), 223)));
    }

    public final void LIZLLL(String uid, String str, String requestFrom) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<KickOutResponse>> singleKickOut = ((LinkApi) LiveClient.get().getService(LinkApi.class)).kickOut(this.d.getId(), uid, uid, str, requestFrom);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.c.add(singleKickOut.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS0S3100100_6(this, uid, str, jCurrentTimeMillis, requestFrom, 0), 223), new AConsumerS94S0100000_6((Function1) new ALambdaS0S3100100_6(this, uid, str, jCurrentTimeMillis, requestFrom, 1), 223)));
    }

    public static void LIZJ(final PkAdminLinkManager pkAdminLinkManager, long j, final String uid, final String str, int i, final int i2, long j2, int i3) {
        final long j3 = j2;
        if ((i3 & 64) != 0) {
            j3 = 0;
        }
        pkAdminLinkManager.getClass();
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (C304860BqT.LIZ()) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119be3));
            return;
        }
        if (pkAdminLinkManager.h.contains(uid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invite request already sent for ");
            sb.append(uid);
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
            return;
        }
        pkAdminLinkManager.h.add(uid);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<C12M5<ILinkInviteResultBridge>> observableInvite = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).invite(j, str, i, i2, 0, j3);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        final int i4 = 0;
        pkAdminLinkManager.c.add(observableInvite.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<ILinkInviteResultBridge>, Unit>() { // from class: com.bytedance.android.live.livepkaudience.base.PkAdminLinkManager$invite$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12M5<ILinkInviteResultBridge> c12m5) throws JSONException {
                ILinkInviteResultBridge iLinkInviteResultBridge;
                String str2;
                C12M5<ILinkInviteResultBridge> c12m52 = c12m5;
                this.this$0.h.remove(uid);
                if (c12m52 != null && (iLinkInviteResultBridge = c12m52.LIZJ) != null) {
                    String toUserId = uid;
                    String str3 = str;
                    long j4 = jCurrentTimeMillis;
                    PkAdminLinkManager pkAdminLinkManager2 = this.this$0;
                    int i5 = i2;
                    int i6 = i4;
                    long j5 = j3;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j4;
                    if (pkAdminLinkManager2.e) {
                        str2 = "anchor";
                    } else {
                        str2 = "administrator";
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("pos=");
                    sb2.append(i5);
                    sb2.append(", teamId=");
                    sb2.append(i6);
                    sb2.append(", msgBoardItemId=");
                    sb2.append(j5);
                    String extraStr = StringBuilderCache.release(sb2);
                    Intrinsics.checkNotNullParameter(toUserId, "toUserId");
                    Intrinsics.checkNotNullParameter(extraStr, "extraStr");
                    JSONObject jSONObject = new JSONObject();
                    toUserId.toString();
                    BaseMonitor.LJIILJJIL(jSONObject, "to_user_id", toUserId);
                    BaseMonitor.LJIILJJIL(jSONObject, "sec_to_user_id", String.valueOf(str3));
                    BaseMonitor.LJIILJJIL(jSONObject, "operate_role_type", str2);
                    BaseMonitor.LJIILJJIL(jSONObject, "extra_params", extraStr);
                    C316620CMn.LJJIIZI(jCurrentTimeMillis2, "audience_invite", "", jSONObject, 0);
                    Iterator<C0CAA> it = pkAdminLinkManager2.f.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        C0CAA next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        next.Q7(toUserId, (LinkInviteResult) iLinkInviteResultBridge);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 223), new AConsumerS94S0100000_6((Function1) new ALambdaS3S2100100_6(pkAdminLinkManager, uid, str, jCurrentTimeMillis, 7), 223)));
    }
}
