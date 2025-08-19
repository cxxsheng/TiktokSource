package X;

import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.aliencard.AlienCardViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.platform.collect.api.ICollectService;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tgJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678880tgJ extends AbstractC1676830td0 {
    public final InterfaceC1659530tB6 b;
    public Function0<Unit> c;
    public WeakReference<AlienCardViewHolder> d;

    @Override // X.AbstractC1676830td0
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        Function0<Unit> function0 = this.c;
        if (function0 != null) {
            function0.invoke();
        }
        this.c = null;
    }

    public C1678880tgJ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowEvent(final FollowStatus followStatus) {
        if (followStatus == null) {
            return;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0tgL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.sendFollowEvent(followStatus);
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(final C21629419e5 c21629419e5) {
        if (c21629419e5 == null) {
            return;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0tgK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str;
                C21629419e5 c21629419e52 = c21629419e5;
                if (c21629419e52.LIZ == 13) {
                    Object obj = c21629419e52.LIZIZ;
                    if ((obj instanceof String) && (str = (String) obj) != null) {
                        C1678880tgJ c1678880tgJ = this;
                        Integer num = c21629419e52.LJJIJIIJI;
                        Intrinsics.checkNotNullExpressionValue(num, "getDiggStatus(...)");
                        c1678880tgJ.sendUserDiggEvent(str, num.intValue());
                    }
                }
            }
        });
    }

    @Override // X.AbstractC1676830td0
    public void onCardHide(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardHide(cardInfo);
        EventBusWrapper.unregister(this);
        Function0<Unit> function0 = this.c;
        if (function0 != null) {
            function0.invoke();
        }
        this.c = null;
    }

    public final void sendFollowEvent(FollowStatus followStatus) throws JSONException {
        AlienCardViewHolder alienCardViewHolder;
        WeakReference<AlienCardViewHolder> weakReference = this.d;
        if (weakReference != null && (alienCardViewHolder = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("user_id", followStatus.getUserId());
            jSONObject.put("sec_user_id", followStatus.getSecUserId());
            jSONObject.put("follow_status", followStatus.getFollowStatus());
            alienCardViewHolder.LJLLI("interest_aweme_follow_event", jSONObject);
        }
    }

    @Override // X.AbstractC1676830td0
    public void onCardShow(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardShow(cardInfo);
        EventBusWrapper.register(this);
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.b;
        Aweme aweme = cardInfo.LIZIZ;
        String aid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        IFeedViewHolder viewHolderByAwemeId = interfaceC1659530tB6.getViewHolderByAwemeId(aid);
        if ((viewHolderByAwemeId instanceof AlienCardViewHolder) && viewHolderByAwemeId != null) {
            this.d = new WeakReference<>(viewHolderByAwemeId);
            ICollectService.LIZ.getClass();
            this.c = C1121320fB1.LIZ().LIZ().LJ(new InterfaceC1341310ktq() { // from class: X.0kts
                @Override // X.InterfaceC1341310ktq
                public final void LIZ(InterfaceC1340790kt0 interfaceC1340790kt0, ICollectEventManager.CollectEventReason reason, String str) throws JSONException {
                    C1341050ktQ collectData = (C1341050ktQ) interfaceC1340790kt0;
                    Intrinsics.checkNotNullParameter(collectData, "collectData");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    String str2 = "";
                    switch (C1341260ktl.LIZ[reason.ordinal()]) {
                        case 1:
                            C1678880tgJ c1678880tgJ = this.a;
                            String aid2 = collectData.LIZ.getAid();
                            if (aid2 != null) {
                                str2 = aid2;
                            }
                            c1678880tgJ.sendCollectEvent(str2, 1);
                            return;
                        case 2:
                            C1678880tgJ c1678880tgJ2 = this.a;
                            String aid3 = collectData.LIZ.getAid();
                            if (aid3 != null) {
                                str2 = aid3;
                            }
                            c1678880tgJ2.sendCollectEvent(str2, 0);
                            return;
                        case 3:
                            C1678880tgJ c1678880tgJ3 = this.a;
                            String aid4 = collectData.LIZ.getAid();
                            if (aid4 != null) {
                                str2 = aid4;
                            }
                            c1678880tgJ3.sendCollectEvent(str2, 0);
                            return;
                        case 4:
                            C1678880tgJ c1678880tgJ4 = this.a;
                            String aid5 = collectData.LIZ.getAid();
                            if (aid5 != null) {
                                str2 = aid5;
                            }
                            c1678880tgJ4.sendCollectEvent(str2, 1);
                            return;
                        case 5:
                            C1678880tgJ c1678880tgJ5 = this.a;
                            String aid6 = collectData.LIZ.getAid();
                            if (aid6 != null) {
                                str2 = aid6;
                            }
                            c1678880tgJ5.sendCollectEvent(str2, 1);
                            return;
                        case 6:
                            C1678880tgJ c1678880tgJ6 = this.a;
                            String aid7 = collectData.LIZ.getAid();
                            if (aid7 != null) {
                                str2 = aid7;
                            }
                            c1678880tgJ6.sendCollectEvent(str2, 0);
                            return;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
            }, this.b.getFragmentP());
        }
    }

    public final void sendCollectEvent(String str, int i) throws JSONException {
        AlienCardViewHolder alienCardViewHolder;
        WeakReference<AlienCardViewHolder> weakReference = this.d;
        if (weakReference != null && (alienCardViewHolder = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aweme_id", str);
            jSONObject.put("favorite_status", i);
            alienCardViewHolder.LJLLI("interest_aweme_favorite_event", jSONObject);
        }
    }

    public final void sendUserDiggEvent(String str, int i) throws JSONException {
        AlienCardViewHolder alienCardViewHolder;
        WeakReference<AlienCardViewHolder> weakReference = this.d;
        if (weakReference != null && (alienCardViewHolder = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aweme_id", str);
            jSONObject.put("digg_status", i);
            alienCardViewHolder.LJLLI("interest_aweme_digg_event", jSONObject);
        }
    }
}
