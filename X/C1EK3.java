package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyVideoTrackAdapter;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import com.ss.ugc.android.editor.track.maintrack.FrameItemView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EK3, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EK3 {
    public final ViewGroup LIZ;
    public final VideoFrameCache LIZIZ;
    public final FrameItemView LIZJ;
    public final FrameItemView LIZLLL;
    public final FrameItemView LJ;
    public final int LJFF;

    public final void LIZIZ() {
        this.LIZLLL.setVisibility(4);
        this.LIZJ.setVisibility(4);
        this.LJ.setVisibility(4);
    }

    public static void LIZJ(float f, FrameItemView frameItemView) {
        ViewGroup.LayoutParams layoutParams = frameItemView.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.width = (int) f;
        frameItemView.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006a A[PHI: r6
      0x006a: PHI (r6v6 java.lang.String) = (r6v3 java.lang.String), (r6v7 java.lang.String) binds: [B:23:0x0068, B:21:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8 A[PHI: r6
      0x00c8: PHI (r6v4 java.lang.String) = (r6v3 java.lang.String), (r6v6 java.lang.String) binds: [B:23:0x0068, B:25:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final X.C1EK1 r10, final X.C1EK1 r11, final X.C1EK1 r12, android.animation.Animator.AnimatorListener r13) {
        /*
            r9 = this;
            java.lang.String r0 = "centerData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.ss.ugc.android.editor.track.maintrack.FrameItemView r0 = r9.LIZLLL
            r5 = 0
            r0.setVisibility(r5)
            com.ss.ugc.android.editor.track.maintrack.FrameItemView r1 = r9.LIZLLL
            float r0 = r11.LIZIZ
            r1.setTranslationX(r0)
            com.ss.ugc.android.editor.track.maintrack.FrameItemView r1 = r9.LIZLLL
            float r0 = r11.LIZLLL
            LIZJ(r0, r1)
            com.ss.ugc.android.editor.track.maintrack.FrameItemView r7 = r9.LIZLLL
            com.ss.ugc.android.editor.track.frame.VideoFrameCache r8 = r9.LIZIZ
            X.1EK5 r1 = r11.LIZ
            java.lang.String r4 = ""
            if (r1 == 0) goto L30
            X.1EKE r0 = r1.LIZJ
            if (r0 == 0) goto L30
            java.lang.String r6 = r0.LIZJ
            if (r6 != 0) goto L31
        L30:
            r6 = r4
        L31:
            r2 = 0
            if (r1 == 0) goto Lcb
            X.1EKE r0 = r1.LIZJ
            if (r0 == 0) goto Lcb
            long r0 = r0.LIZLLL
        L3b:
            android.graphics.Bitmap r0 = r8.LJFF(r5, r0, r6)
            r7.setFrameBitmap(r0)
            if (r10 == 0) goto L77
            com.ss.ugc.android.editor.track.maintrack.FrameItemView r0 = r9.LIZJ
            r0.setVisibility(r5)
            com.ss.ugc.android.editor.track.maintrack.FrameItemView r1 = r9.LIZJ
            float r0 = r10.LIZIZ
            r1.setTranslationX(r0)
            com.ss.ugc.android.editor.track.maintrack.FrameItemView r1 = r9.LIZJ
            float r0 = r10.LIZLLL
            LIZJ(r0, r1)
            com.ss.ugc.android.editor.track.maintrack.FrameItemView r7 = r9.LIZJ
            com.ss.ugc.android.editor.track.frame.VideoFrameCache r8 = r9.LIZIZ
            X.1EK5 r1 = r10.LIZ
            if (r1 == 0) goto L67
            X.1EKE r0 = r1.LIZJ
            if (r0 == 0) goto L67
            java.lang.String r6 = r0.LIZJ
            if (r6 != 0) goto L6a
        L67:
            r6 = r4
            if (r1 == 0) goto Lc8
        L6a:
            X.1EKE r0 = r1.LIZJ
            if (r0 == 0) goto Lc8
            long r0 = r0.LIZLLL
        L70:
            android.graphics.Bitmap r0 = r8.LJFF(r5, r0, r6)
            r7.setFrameBitmap(r0)
        L77:
            if (r12 == 0) goto Laa
            com.ss.ugc.android.editor.track.maintrack.FrameItemView r0 = r9.LJ
            r0.setVisibility(r5)
            com.ss.ugc.android.editor.track.maintrack.FrameItemView r1 = r9.LJ
            float r0 = r12.LIZIZ
            r1.setTranslationX(r0)
            com.ss.ugc.android.editor.track.maintrack.FrameItemView r1 = r9.LJ
            float r0 = r12.LIZLLL
            LIZJ(r0, r1)
            com.ss.ugc.android.editor.track.maintrack.FrameItemView r7 = r9.LJ
            com.ss.ugc.android.editor.track.frame.VideoFrameCache r6 = r9.LIZIZ
            X.1EK5 r1 = r12.LIZ
            if (r1 == 0) goto La3
            X.1EKE r0 = r1.LIZJ
            if (r0 == 0) goto L9d
            java.lang.String r0 = r0.LIZJ
            if (r0 == 0) goto L9d
            r4 = r0
        L9d:
            X.1EKE r0 = r1.LIZJ
            if (r0 == 0) goto La3
            long r2 = r0.LIZLLL
        La3:
            android.graphics.Bitmap r0 = r6.LJFF(r5, r2, r4)
            r7.setFrameBitmap(r0)
        Laa:
            r0 = 2
            float[] r0 = new float[r0]
            r0 = {x00d0: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofFloat(r0)
            long r0 = r11.LJFF
            r2.setDuration(r0)
            X.1EK2 r0 = new X.1EK2
            r0.<init>()
            r2.addUpdateListener(r0)
            t.TimonTransmit.android_animation_Animator_addListener(r2, r13)
            r2.start()
            return
        Lc8:
            r0 = 0
            goto L70
        Lcb:
            r0 = 0
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EK3.LIZ(X.1EK1, X.1EK1, X.1EK1, android.animation.Animator$AnimatorListener):void");
    }

    public C1EK3(ViewGroup fakeFrameLayout, VideoFrameCache videoFrameCache, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(fakeFrameLayout, "fakeFrameLayout");
        Intrinsics.checkNotNullParameter(videoFrameCache, "videoFrameCache");
        this.LIZ = fakeFrameLayout;
        this.LIZIZ = videoFrameCache;
        float fLIZ = C0SW1.LIZ(8.0f);
        this.LJFF = UnifyVideoTrackAdapter.R;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fakeFrameLayout, R.id.on__res_0x7f0a6204);
        FrameItemView frameItemView = (FrameItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        frameItemView.getLayoutParams().width = i;
        frameItemView.getLayoutParams().height = i2;
        frameItemView.b = true;
        frameItemView.c = i3;
        FrameItemView.RoundCorner roundCorner = FrameItemView.RoundCorner.FULL;
        frameItemView.LIZIZ(fLIZ, roundCorner);
        frameItemView.j = true;
        frameItemView.i = i3;
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.LIZJ = frameItemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fakeFrameLayout, R.id.c_w_res_0x7f0a195a);
        FrameItemView frameItemView2 = (FrameItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        frameItemView2.getLayoutParams().width = i;
        frameItemView2.getLayoutParams().height = i2;
        frameItemView2.b = true;
        frameItemView2.c = i3;
        frameItemView2.LIZIZ(fLIZ, roundCorner);
        frameItemView2.j = true;
        frameItemView2.i = i3;
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.LIZLLL = frameItemView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fakeFrameLayout, R.id.v_f);
        FrameItemView frameItemView3 = (FrameItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        frameItemView3.getLayoutParams().width = i;
        frameItemView3.getLayoutParams().height = i2;
        frameItemView3.b = true;
        frameItemView3.c = i3;
        frameItemView3.LIZIZ(fLIZ, roundCorner);
        frameItemView3.j = true;
        frameItemView3.i = i3;
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "apply(...)");
        this.LJ = frameItemView3;
        LIZIZ();
    }
}
