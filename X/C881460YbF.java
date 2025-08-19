package X;

import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchEnterDetailFeedAnimOpt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881460YbF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C0YXW c0yxw, Aweme aweme, View view, IPlayerManager iPlayerManager) {
        Bundle bundleLIZIZ;
        AFLambdaS319S0000000_21 forceInterceptAnim = AFLambdaS319S0000000_21.get$arr$(501);
        Intrinsics.checkNotNullParameter(c0yxw, "<this>");
        Intrinsics.checkNotNullParameter(forceInterceptAnim, "forceInterceptAnim");
        if (((Boolean) SearchEnterDetailFeedAnimOpt.LIZJ.getValue()).booleanValue() && (bundleLIZIZ = LIZIZ(c0yxw.LIZLLL, aweme, view, iPlayerManager, false, ((Boolean) SearchEnterDetailFeedAnimOpt.LIZLLL.getValue()).booleanValue(), forceInterceptAnim)) != null) {
            c0yxw.LIZIZ(bundleLIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.Bundle LIZIZ(com.bytedance.router.SmartRoute r7, com.ss.android.ugc.aweme.feed.model.Aweme r8, android.view.View r9, com.ss.android.ugc.aweme.video.IPlayerManager r10, boolean r11, boolean r12, kotlin.jvm.functions.Function0 r13) {
        /*
            java.lang.Object r0 = r13.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r4 = 0
            if (r0 == 0) goto Le
            return r4
        Le:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            r5 = 0
            if (r9 == 0) goto L48
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "w-h "
            r1.append(r0)
            int r0 = r9.getWidth()
            r1.append(r0)
            r0 = 45
            r1.append(r0)
            int r0 = r9.getHeight()
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            int r1 = r9.getWidth()
            int r0 = r9.getHeight()
            X.1EAQ r0 = androidx.core.app.ActivityOptionsCompat.LIZJ(r9, r5, r5, r1, r0)
            android.os.Bundle r0 = r0.toBundle()
            r7.withBundleAnimation(r0)
        L48:
            if (r8 == 0) goto Lee
            boolean r0 = r8.isLive()
            r3 = 1
            if (r0 == r3) goto Lee
            boolean r0 = X.C21629519e6.LJJJIL(r8)
            if (r0 != 0) goto Lee
            if (r10 == 0) goto Le4
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r6 = r10.LLIIJLIL()
            if (r6 == 0) goto Le2
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r6.getVideoInfoProvider()
            if (r0 == 0) goto Le2
            com.ss.android.ugc.playerkit.model.PrepareData r0 = r0.LJJIJIIJI()
            if (r0 == 0) goto Le2
            java.lang.String r1 = r0.LJI
        L6d:
            if (r10 == 0) goto Le4
            if (r6 == 0) goto Le4
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IPlayState r0 = r6.getPlayState()
            boolean r0 = r0.isPlaying()
            if (r0 != 0) goto L85
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IPlayState r0 = r6.getPlayState()
            boolean r0 = r0.isPaused()
            if (r0 == 0) goto Le4
        L85:
            java.lang.String r0 = r8.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L9f
            com.ss.android.ugc.aweme.feed.model.Video r0 = r8.getVideo()
            if (r0 == 0) goto L99
            java.lang.String r4 = r0.getSourceId()
        L99:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r0 == 0) goto Le4
        L9f:
            if (r11 == 0) goto Lee
            if (r9 == 0) goto Le1
            r0 = 2
            int[] r1 = new int[r0]
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r9, r1)
            com.ss.android.ugc.aweme.detail.model.VideoViewLocation r4 = new com.ss.android.ugc.aweme.detail.model.VideoViewLocation
            r4.<init>()
            r0 = r1[r5]
            r4.x = r0
            r0 = r1[r3]
            r4.y = r0
            int r0 = r9.getWidth()
            r4.width = r0
            int r0 = r9.getHeight()
            r4.height = r0
            java.lang.String r0 = r8.getAid()
            r4.aid = r0
            r4.oneOff = r3
            com.ss.android.ugc.aweme.detail.model.VideoViewLocation.aweme = r8
            long r0 = java.lang.System.currentTimeMillis()
            r4.token = r0
            int r0 = X.C14HE.LJIIJJI()
            r4.topSpaceHeight = r0
            int r0 = X.C14HE.LJIJ
            r4.bottomSpaceHeight = r0
            r4.optSurfaceSize = r3
            X.C867720XuB.LIZ(r4, r2)
        Le1:
            return r2
        Le2:
            r1 = r4
            goto L6d
        Le4:
            if (r12 == 0) goto Lee
            com.ss.android.ugc.aweme.detail.extensions.anim.DetailCoverScaleUpConfig r0 = new com.ss.android.ugc.aweme.detail.extensions.anim.DetailCoverScaleUpConfig
            r0.<init>(r9, r8)
            X.C555660Lk1.LIZIZ(r7, r0)
        Lee:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C881460YbF.LIZIZ(com.bytedance.router.SmartRoute, com.ss.android.ugc.aweme.feed.model.Aweme, android.view.View, com.ss.android.ugc.aweme.video.IPlayerManager, boolean, boolean, kotlin.jvm.functions.Function0):android.os.Bundle");
    }
}
