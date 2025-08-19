package com.bytedance.android.live.liveinteract.plantform.core;

import X.C0C6Z;
import X.C0C9E;
import X.C0C9G;
import X.C0C9I;
import X.C0CB7;
import X.C12M5;
import X.C1637570sbg;
import X.C21248617yr;
import X.C270050AbQ;
import X.C309430Bxq;
import X.C945080aal;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import Y.AObjectS146S0100000_6;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse;
import com.bytedance.android.livesdk.chatroom.model.LinkFinishResult;
import com.bytedance.android.livesdk.chatroom.model.interact.KickOutResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS3S2100100_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class AdminLinkManager implements OnMessageListener {
    public final DataCenter a;
    public final IMessageManager b;
    public final CompositeDisposable c;
    public final IRoom d;
    public final boolean e;
    public final ArrayList<C0C9I> f;
    public final HashSet<String> g;
    public final HashSet<String> h;
    public boolean i;
    public boolean j;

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

    public final void LJ() {
        Boolean bool = (Boolean) this.a.get("cmd_ready_starting_live", (String) Boolean.FALSE);
        AObjectS146S0100000_6 aObjectS146S0100000_6 = new AObjectS146S0100000_6(this, 28);
        if (!bool.booleanValue()) {
            this.a.observe("cmd_ready_starting_live", aObjectS146S0100000_6);
            return;
        }
        this.a.removeObserver(aObjectS146S0100000_6);
        if (this.i) {
            return;
        }
        this.i = true;
        C0C6Z.LIZ("join channel");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJIILJJIL();
        this.c.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).joinChannelV1(this.d.getId()).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(80), 5)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 38), 119), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 39), 119)));
    }

    public final void LIZ(C0C9I linkListener) {
        Intrinsics.checkNotNullParameter(linkListener, "linkListener");
        this.f.add(linkListener);
    }

    public final void LJII(C0C9I linkListener) {
        Intrinsics.checkNotNullParameter(linkListener, "linkListener");
        if (this.f.contains(linkListener)) {
            this.f.remove(linkListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        if (iMessage instanceof ILinkMicMessageBridge) {
            switch ((int) ((C0C9G) iMessage).getType()) {
                case 13:
                    ILinkMicMessageBridge iLinkMicMessageBridge = (ILinkMicMessageBridge) iMessage;
                    C0CB7.LIZIZ(iLinkMicMessageBridge.getReplyType(), iLinkMicMessageBridge.getMessageId());
                    InteractLinkFullLinkMonitor.LJJIJIL((ILinkMicMessage) iLinkMicMessageBridge.castToOrNull(ILinkMicMessage.class));
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    ILinkMicMessage iLinkMicMessage = (ILinkMicMessage) iLinkMicMessageBridge.castToOrNull(ILinkMicMessage.class);
                    talkRoomBusinessFullLinkMonitor.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJLI(iLinkMicMessage);
                    Iterator<C0C9I> it = this.f.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        C0C9I next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        next.s3(iLinkMicMessageBridge);
                    }
                    break;
                case 14:
                    ILinkMicMessageBridge iLinkMicMessageBridge2 = (ILinkMicMessageBridge) iMessage;
                    C0CB7.LIZJ(iLinkMicMessageBridge2.getMessageId(), iLinkMicMessageBridge2.getFromUserIdStr());
                    Iterator<C0C9I> it2 = this.f.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        C0C9I next2 = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                        next2.Nf(iLinkMicMessageBridge2);
                    }
                    break;
                case 15:
                    ILinkMicMessageBridge iLinkMicMessageBridge3 = (ILinkMicMessageBridge) iMessage;
                    InteractLinkFullLinkMonitor.LJJIJIIJIL((ILinkMicMessage) iLinkMicMessageBridge3.castToOrNull(ILinkMicMessage.class));
                    Iterator<C0C9I> it3 = this.f.iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        C0C9I next3 = it3.next();
                        Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                        next3.G1(iLinkMicMessageBridge3);
                    }
                    break;
            }
            return;
        }
        if (!(iMessage instanceof ILinkMicGuideMessageBridge)) {
            return;
        }
        Iterator<C0C9I> it4 = this.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            C0C9I next4 = it4.next();
            Intrinsics.checkNotNullExpressionValue(next4, "next(...)");
            next4.Kb((ILinkMicGuideMessageBridge) iMessage);
        }
    }

    public AdminLinkManager(DataCenter dataCenter, C0C9E dataHolder) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.a = dataCenter;
        this.b = (IMessageManager) dataCenter.get("data_message_manager");
        this.c = new CompositeDisposable();
        Object obj = dataCenter.get("data_room", (String) C21248617yr.LIZLLL(IRoom.class));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.d = (IRoom) obj;
        Object obj2 = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        this.e = ((Boolean) obj2).booleanValue();
        this.f = new ArrayList<>();
        this.g = new HashSet<>();
        this.h = new HashSet<>();
    }

    public final void LIZJ(int i, String requestFrom) {
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        if (this.j) {
            return;
        }
        this.j = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<LinkFinishResult>> singleFinishV1 = ((LinkApi) LiveClient.get().getService(LinkApi.class)).finishV1(this.d.getId(), i, requestFrom);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.c.add(singleFinishV1.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(this, jCurrentTimeMillis, requestFrom, 10), 119), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(this, jCurrentTimeMillis, requestFrom, 11), 119)));
    }

    public final void LJI(String uid, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (this.g.contains(uid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("permit request already sent for ");
            sb.append(uid);
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
            return;
        }
        if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId() != 0) {
            ToastUtil.centerToast(R.string.__res_0x7f119ae5);
            return;
        }
        this.g.add(uid);
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJJIIZI(uid, str);
        Single<C12M5<PermitResponse>> singlePermit = ((LinkApi) LiveClient.get().getService(LinkApi.class)).permit(this.d.getId(), uid, uid, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.c.add(singlePermit.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS3S2100100_6(this, uid, str, jCurrentTimeMillis, 2), 119), new AConsumerS94S0100000_6((Function1) new ALambdaS3S2100100_6(this, uid, str, jCurrentTimeMillis, 3), 119)));
    }

    public final void LJFF(String uid, String str, String requestFrom) throws JSONException {
        String str2;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJIIZILJ(uid);
        Single<C12M5<KickOutResponse>> singleKickOut = ((LinkApi) LiveClient.get().getService(LinkApi.class)).kickOut(this.d.getId(), uid, uid, str, requestFrom);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.c.add(singleKickOut.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS3S2100100_6(this, uid, jCurrentTimeMillis, str, 0), 119), new AConsumerS94S0100000_6((Function1) new ALambdaS3S2100100_6(this, uid, jCurrentTimeMillis, str, 1), 119)));
        if (this.e) {
            str2 = "anchor";
        } else {
            str2 = "administrator";
        }
        TalkRoomLogUtils.LJI(uid, str2, C309430Bxq.LJJLIIIJJI(uid));
    }

    public static void LIZLLL(final AdminLinkManager adminLinkManager, long j, final String uid, final String secUid, int i, final int i2, long j2, int i3) throws JSONException {
        long j3 = j2;
        final IBaseUser iBaseUser = null;
        final int i4 = 0;
        if ((i3 & 128) != 0) {
            j3 = 0;
        }
        adminLinkManager.getClass();
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        if (adminLinkManager.h.contains(uid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invite request already sent for ");
            sb.append(uid);
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
            return;
        }
        adminLinkManager.h.add(uid);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJIIJJI(uid, secUid);
        Observable<C12M5<ILinkMultiInviteResponse>> observableInvite = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).invite(j, secUid, uid, null, null, i, i2, 0, 0, j3, 0);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        final long j4 = j3;
        final long j5 = j3;
        adminLinkManager.c.add(observableInvite.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<ILinkMultiInviteResponse>, Unit>() { // from class: com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager$invite$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12M5<ILinkMultiInviteResponse> c12m5) throws JSONException {
                ILinkMultiInviteResponse iLinkMultiInviteResponse;
                IBaseUser iBaseUser2;
                C12M5<ILinkMultiInviteResponse> c12m52 = c12m5;
                this.this$0.h.remove(uid);
                if (c12m52 != null && (iLinkMultiInviteResponse = c12m52.LIZJ) != null) {
                    String str = uid;
                    String str2 = secUid;
                    long j6 = jCurrentTimeMillis;
                    int i5 = i2;
                    int i6 = i4;
                    long j7 = j4;
                    AdminLinkManager adminLinkManager2 = this.this$0;
                    IBaseUser iBaseUser3 = iBaseUser;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j6;
                    String str3 = c12m52.logId;
                    ILinkMultiInviteResponse data = c12m52.LIZJ;
                    Intrinsics.checkNotNullExpressionValue(data, "data");
                    InteractLinkFullLinkMonitor.LJIILIIL(str, str2, jCurrentTimeMillis2, str3, data);
                    str.toString();
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - j6;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("pos=");
                    sb2.append(i5);
                    sb2.append(", teamId=");
                    sb2.append(i6);
                    sb2.append(", msgBoardItemId=");
                    sb2.append(j7);
                    C0CB7.LJJ(jCurrentTimeMillis3, str, StringBuilderCache.release(sb2));
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJJJIZL(j6, c12m52, str, str2);
                    Iterator<C0C9I> it = adminLinkManager2.f.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        C0C9I next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        C0C9I c0c9i = next;
                        if (iBaseUser3 == null) {
                            iBaseUser2 = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
                        } else {
                            iBaseUser2 = iBaseUser3;
                        }
                        c0c9i.D7(str, iBaseUser2, iLinkMultiInviteResponse);
                    }
                    if (j7 != 0) {
                        RxBus.LIZJ().LIZ(new C270050AbQ(true));
                    }
                }
                return Unit.INSTANCE;
            }
        }, 119), new AConsumerS94S0100000_6((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager$invite$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                Throwable th2 = th;
                this.this$0.h.remove(uid);
                Iterator<C0C9I> it = this.this$0.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C0C9I next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.LLJJLIIIJLLLLLLLZ(uid, th2);
                }
                InteractLinkFullLinkMonitor.LJIIL(uid, System.currentTimeMillis() - jCurrentTimeMillis, secUid, th2);
                String str = uid;
                str.toString();
                C0CB7.LJJI(str, th2, System.currentTimeMillis() - jCurrentTimeMillis);
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                String str2 = uid;
                String str3 = secUid;
                long j6 = jCurrentTimeMillis;
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJJI(str2, j6, str3, th2);
                if (j5 != 0) {
                    RxBus.LIZJ().LIZ(new C270050AbQ(false));
                }
                return Unit.INSTANCE;
            }
        }, 119)));
    }
}
