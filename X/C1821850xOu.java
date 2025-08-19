package X;

import android.view.View;
import com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$GestureType;
import com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion;
import com.bytedance.android.xr.group.commonpreview.FeedShareMemberInfoDisplayView;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821850xOu extends AbstractC1821840xOt {
    public VideoWindowPreviewConfig$VideoWindowPreviewRegion LJIIIZ;
    public VideoWindowPreviewConfig$VideoWindowPreviewRegion LJIIJ;
    public InterfaceC1822120xPL LJIIJJI;

    @Override // X.AbstractC1821840xOt
    public final float LJIIJJI() {
        return 1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL() {
        /*
            r8 = this;
            android.view.View r0 = r8.LIZ
            android.view.ViewPropertyAnimator r4 = r0.animate()
            r3 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            r1 = 1041865114(0x3e19999a, float:0.15)
            r0 = 1039516303(0x3df5c28f, float:0.12)
            android.view.animation.Interpolator r3 = androidx.core.view.animation.PathInterpolatorCompat.create(r1, r0, r3, r2)
            java.lang.String r0 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            android.view.View r0 = r8.LIZ
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L21
            return
        L21:
            android.view.View r0 = r8.LIZ
            android.view.ViewParent r0 = r0.getParent()
            java.lang.String r7 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r7)
            android.view.View r0 = (android.view.View) r0
            int r2 = r0.getWidth()
            android.view.View r0 = r8.LIZ
            int r0 = r0.getWidth()
            int r2 = r2 - r0
            com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion r1 = r8.LJIIIZ
            com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion r0 = com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_FREE
            r6 = 2
            if (r1 != r0) goto L66
            android.view.View r0 = r8.LIZ
            float r5 = r0.getX()
            android.view.View r0 = r8.LIZ
            android.view.ViewParent r0 = r0.getParent()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r7)
            android.view.View r0 = (android.view.View) r0
            int r1 = r0.getWidth()
            android.view.View r0 = r8.LIZ
            int r0 = r0.getWidth()
            int r1 = r1 - r0
            int r1 = r1 / r6
            float r0 = (float) r1
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 >= 0) goto Ld4
            com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion r0 = com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_ONE
        L64:
            r8.LJIIIZ = r0
        L66:
            com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion r0 = r8.LJIIIZ
            int[] r5 = X.C1821860xOv.LIZ
            int r0 = r0.ordinal()
            r1 = r5[r0]
            r0 = 1
            if (r1 == r0) goto Lc5
            if (r1 == r6) goto Lbc
            r0 = 3
            if (r1 == r0) goto Lb3
            r0 = 4
            if (r1 == r0) goto Lce
            r2 = 0
        L7c:
            com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion r0 = r8.LJIIJ
            int r0 = r0.ordinal()
            r1 = r5[r0]
            r0 = 5
            if (r1 == r0) goto Laa
            r0 = 6
            if (r1 == r0) goto La1
            if (r2 == 0) goto L97
        L8c:
            r4.setInterpolator(r3)
            r0 = 300(0x12c, double:1.48E-321)
            r4.setDuration(r0)
            r4.start()
        L97:
            X.0xPL r1 = r8.LJIIJJI
            if (r1 == 0) goto La0
            android.view.View r0 = r8.LIZ
            r1.LJIILJJIL(r0)
        La0:
            return
        La1:
            double r1 = r8.LJIILJJIL()
            float r0 = (float) r1
            r4.y(r0)
            goto L8c
        Laa:
            double r1 = r8.LJIIJ()
            float r0 = (float) r1
            r4.y(r0)
            goto L8c
        Lb3:
            double r1 = r8.LJIIL()
            float r0 = (float) r1
            r4.x(r0)
            goto Ld2
        Lbc:
            double r1 = r8.LJIILIIL()
            float r0 = (float) r1
            r4.x(r0)
            goto Ld2
        Lc5:
            double r1 = r8.LJIIL()
            float r0 = (float) r1
            r4.x(r0)
            goto Ld2
        Lce:
            float r0 = (float) r2
            r4.x(r0)
        Ld2:
            r2 = 1
            goto L7c
        Ld4:
            com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion r0 = com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_FOUR
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1821850xOu.LJIILL():void");
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LJ(Float f) {
        if (!this.LIZJ) {
            return;
        }
        LJIIIZ(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1821850xOu(FeedShareMemberInfoDisplayView host) {
        super(host, XrSceneEnum.INTERACT, true, true);
        Intrinsics.checkNotNullParameter(host, "host");
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_INIT;
        this.LJIIIZ = videoWindowPreviewConfig$VideoWindowPreviewRegion;
        this.LJIIJ = videoWindowPreviewConfig$VideoWindowPreviewRegion;
    }

    @Override // X.AbstractC1821840xOt
    public final void LJIIIZ(Float f) {
        Boolean bool;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("backToSide, isanimating = ");
        InterfaceC1822120xPL interfaceC1822120xPL = this.LJIIJJI;
        if (interfaceC1822120xPL != null) {
            interfaceC1822120xPL.isAnimating();
            bool = Boolean.FALSE;
        } else {
            bool = null;
        }
        sb.append(bool);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] AbsorbWindowDetectListener", StringBuilderCache.release(sb), 1);
        this.LIZ.animate();
        InterfaceC1822120xPL interfaceC1822120xPL2 = this.LJIIJJI;
        if (interfaceC1822120xPL2 != null) {
            interfaceC1822120xPL2.isAnimating();
        }
        LJIILL();
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LJI(int i, int i2) {
        if (!this.LIZJ) {
            return;
        }
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = this.LIZ.getTranslationX();
        this.LJII = this.LIZ.getTranslationY();
        InterfaceC1822120xPL interfaceC1822120xPL = this.LJIIJJI;
        if (interfaceC1822120xPL != null) {
            interfaceC1822120xPL.LJIILIIL(this.LIZ);
        }
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LIZIZ(int i, int i2) {
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion2;
        if (!this.LIZJ) {
            return;
        }
        Object parent = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        int width = ((View) parent).getWidth();
        Object parent2 = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
        int height = ((View) parent2).getHeight();
        int width2 = (width - this.LIZ.getWidth()) / 2;
        int width3 = (this.LIZ.getWidth() + width) / 2;
        InterfaceC1822120xPL interfaceC1822120xPL = this.LJIIJJI;
        if (interfaceC1822120xPL != null) {
            interfaceC1822120xPL.isAnimating();
        }
        float x = this.LIZ.getX();
        float y = this.LIZ.getY();
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion3 = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_FREE;
        this.LJIIIZ = videoWindowPreviewConfig$VideoWindowPreviewRegion3;
        this.LJIIJ = videoWindowPreviewConfig$VideoWindowPreviewRegion3;
        double d = x;
        if (d < LJIIL()) {
            this.LJIIIZ = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_LEFT;
        } else if (d > LJIILIIL()) {
            this.LJIIIZ = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_RIGHT;
        }
        double d2 = y;
        if (d2 < LJIILJJIL()) {
            this.LJIIJ = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_TOP;
        } else if (d2 > LJIIJ()) {
            this.LJIIJ = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_BOTTOM;
        }
        if (this.LJIIIZ == videoWindowPreviewConfig$VideoWindowPreviewRegion3 && this.LJIIJ == videoWindowPreviewConfig$VideoWindowPreviewRegion3) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMoveDoing, currentX = ");
            sb.append(x);
            sb.append(" parentWidth = ");
            sb.append(width);
            sb.append(", hostWidth = ");
            sb.append(this.LIZ.getWidth());
            sb.append(" triggerLeft = ");
            sb.append(width2);
            sb.append(", triggerRight = ");
            sb.append(width3);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] AbsorbWindowDetectListener", StringBuilderCache.release(sb), 1);
            if (x < width2) {
                videoWindowPreviewConfig$VideoWindowPreviewRegion = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_ONE;
            } else {
                videoWindowPreviewConfig$VideoWindowPreviewRegion = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_FOUR;
            }
            if (0.0f <= y && y <= height / 2.0f) {
                videoWindowPreviewConfig$VideoWindowPreviewRegion2 = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_TWO;
            } else {
                videoWindowPreviewConfig$VideoWindowPreviewRegion2 = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_THREE;
            }
            super.LIZIZ(i, i2);
            this.LJIIIZ = videoWindowPreviewConfig$VideoWindowPreviewRegion;
            this.LJIIJ = videoWindowPreviewConfig$VideoWindowPreviewRegion2;
        }
        InterfaceC1822120xPL interfaceC1822120xPL2 = this.LJIIJJI;
        if (interfaceC1822120xPL2 != null) {
            interfaceC1822120xPL2.LIZIZ(this.LIZ, this.LJIIIZ, this.LJIIJ, x, VideoWindowPreviewConfig$GestureType.MOVE);
        }
    }
}
