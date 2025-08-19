package X;

import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0yA0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851050yA0 extends C1851100yA5 {
    public static final /* synthetic */ int LIZLLL = 0;
    public boolean LIZIZ;
    public boolean LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1851050yA0(InterfaceC1851070yA2 iListHandler) {
        super(iListHandler);
        Intrinsics.checkNotNullParameter(iListHandler, "iListHandler");
        this.LIZJ = true;
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendsActionEvent(C1851020y9x event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZIZ = true;
        LIZIZ(event.LIZ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUcColorRingDataNotReady(C1851170yAC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZIZ = true;
        event.getClass();
        LIZIZ(5);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUnreadCloseFriendChangeEvent(C1851210yAG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZJ) {
            IMLog.i("close friend refresh");
            this.LIZ.refresh(true, "source_close_friend_top_online_refresh");
        } else {
            IMLog.i("close friend resetLastFetchTime");
            this.LIZ.handleAction(0, 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(int r7) {
        /*
            r6 = this;
            boolean r0 = r6.LIZIZ
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            r4 = 1
            r6.LIZIZ = r4
            X.0yA2 r0 = r6.LIZ
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse r5 = r0.getResponse()
            com.im.platform.PlatformAbility r1 = com.im.platform.PlatformAbility.LIZIZ
            X.0yAl r0 = r1.getFriends()
            r0.LJIILLIIL()
            if (r7 == 0) goto L53
            X.0yAl r0 = r1.getFriends()
            r0.LJJI()
            if (r7 == r4) goto L53
            X.0yAl r0 = r1.getFriends()
            r0.LJIIL()
            r0 = 6
            if (r7 == r0) goto L53
            X.0yAl r0 = r1.getFriends()
            r0.LJIJ()
            r0 = 2
            if (r7 == r0) goto L53
            X.0yAl r0 = r1.getFriends()
            r0.LJJJJJ()
            r0 = 4
            if (r7 == r0) goto L53
            X.0yAl r0 = r1.getFriends()
            r0.LJJIJLIJ()
            r0 = 5
            if (r7 != r0) goto L52
            X.0yA2 r1 = r6.LIZ
            java.lang.String r0 = "source_close_friend_top_online_refresh"
            r1.refresh(r4, r0)
        L52:
            return r4
        L53:
            if (r5 == 0) goto L52
            X.0yA2 r3 = r6.LIZ
            java.lang.String r2 = "close_friends_action"
            r1 = 0
            r0 = 1
            r3.sortAndUpdate(r5, r1, r2, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1851050yA0.LIZIZ(int):boolean");
    }
}
