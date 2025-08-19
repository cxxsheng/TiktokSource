package X;

import android.view.View;
import com.aweme.im.platform.host.business.friends.wrapper.TransitionSceneStub;
import com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381141I2z implements C1I31, InterfaceC2381021I2n {
    public final C1I31 a;

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public final List<View> getAllSkylineView() {
        return this.a.getAllSkylineView();
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public final View getPublishTransitionView() {
        return this.a.getPublishTransitionView();
    }

    @Override // X.C1I31
    public final TransitionSceneStub getSkylineTypeProxy() {
        return this.a.getSkylineTypeProxy();
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public final void playExitAnimViewAfterShareAnim(String enterPageUid, String uid, long j, long j2, Function0<Unit> finishCallback) {
        Intrinsics.checkNotNullParameter(enterPageUid, "enterPageUid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(finishCallback, "finishCallback");
        this.a.playExitAnimViewAfterShareAnim(enterPageUid, uid, 0L, 150L, finishCallback);
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public final void playPublishAnimAfterLandingIM() {
        this.a.playPublishAnimAfterLandingIM();
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public final void playPublishAnimViewAfterShareAnim(long j, long j2, Function0<Unit> finishCallback) {
        Intrinsics.checkNotNullParameter(finishCallback, "finishCallback");
        this.a.playPublishAnimViewAfterShareAnim(0L, 150L, finishCallback);
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public final void prepareExitAnim(String enterPageUid, String uid) {
        Intrinsics.checkNotNullParameter(enterPageUid, "enterPageUid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.a.prepareExitAnim(enterPageUid, uid);
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public final void preparePublishAnim() {
        this.a.preparePublishAnim();
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public final void rePositionAnimSkylineView() {
        this.a.rePositionAnimSkylineView();
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public final void resetAllSkylineViewTransitionName(String str) {
        this.a.resetAllSkylineViewTransitionName("moment_skyline_transitionName_backup");
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public final void scrollByUid(String uid, String enterPageUid, Function0<Unit> complete) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterPageUid, "enterPageUid");
        Intrinsics.checkNotNullParameter(complete, "complete");
        this.a.scrollByUid(uid, enterPageUid, complete);
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public final void setViewPublishTransitionByUid(String uid, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.a.setViewPublishTransitionByUid(uid, "moment_skyline_transitionName_page");
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public final boolean setViewTransitionNameByUid(String enterPageUid, String uid, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(enterPageUid, "enterPageUid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.a.setViewTransitionNameByUid(enterPageUid, uid, "moment_skyline_transitionName_avatar", "moment_skyline_transitionName_content", "moment_skyline_transitionName_backup");
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SkyLineViewProxyKt$unwrap$SkyLineViewInternal:%s", this.a);
    }

    @Override // X.InterfaceC2381021I2n
    public final IMomentPageShareAnimService.TransitionScene LIZ() {
        TransitionSceneStub skylineTypeProxy = this.a.getSkylineTypeProxy();
        Intrinsics.checkNotNullParameter(skylineTypeProxy, "<this>");
        int i = C1405130mYm.LIZ[skylineTypeProxy.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return IMomentPageShareAnimService.TransitionScene.IM_SESSION_AND_CHAT;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return IMomentPageShareAnimService.TransitionScene.NOTIFICATION;
            }
            return IMomentPageShareAnimService.TransitionScene.IM_SKYLINE;
        }
        return IMomentPageShareAnimService.TransitionScene.FAMILIAR_SKYLINE;
    }

    public C2381141I2z(C1I31 real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2381141I2z)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2381141I2z) obj).a}, new Object[]{this.a});
    }
}
