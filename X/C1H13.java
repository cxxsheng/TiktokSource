package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H13, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H13 implements IGestureViewManager {
    public final View LIZ;
    public final ViewGroup LIZIZ;
    public final C06FF LIZJ;
    public final ILivePlayerPosition LIZLLL;
    public final C1H15 LJ;
    public final C1H16 LJFF;
    public final C1H14 LJI;
    public final C1H17 LJII;
    public boolean LJIIIIZZ;
    public final float LJIIIZ;
    public final float LJIIJ;
    public final float LJIIJJI;
    public final float LJIIL;

    public final void LIZIZ() {
        C1H15 c1h15 = this.LJ;
        c1h15.d = 1.0f;
        c1h15.e = 1.0f;
        c1h15.i = false;
        c1h15.j = true;
        C1H14 c1h14 = this.LJI;
        c1h14.d = 1.0f;
        c1h14.u = 1.0f;
        c1h14.v = 1.0f;
        c1h14.e = 0.0f;
        c1h14.f = 0.0f;
        c1h14.g = 0.0f;
        c1h14.h = 0.0f;
        c1h14.i = 0.0f;
        c1h14.j = 0.0f;
        c1h14.k = false;
        c1h14.l = 0;
        c1h14.f4956m = 0;
        c1h14.n = 0;
        c1h14.o = 0;
        c1h14.p = 0.0f;
        c1h14.q = 0.0f;
        c1h14.r = 0.0f;
        c1h14.s = 0.0f;
    }

    public void LIZ(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        C06FF c06ff = this.LIZJ;
        if (c06ff != null && (mutableLiveData = c06ff.g) != null) {
            mutableLiveData.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager
    public final void setFullGroup(boolean z) {
        this.LJ.f = z;
        this.LJI.f4957t = z;
        if (!LiveInitSettingKeys.get_LIVE_PLAYER_LAYOUT_V1_ENABLE()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.LIZ.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0lSR
                /* JADX WARN: Removed duplicated region for block: B:9:0x0056  */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean onPreDraw() {
                    /*
                        r8 = this;
                        X.1H13 r0 = r8.a
                        android.view.View r0 = r0.LIZ
                        android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(r0, r8)
                        X.1H13 r0 = r8.a
                        android.view.View r0 = r0.LIZ
                        int r0 = r0.getWidth()
                        float r6 = (float) r0
                        X.1H13 r0 = r8.a
                        android.view.View r0 = r0.LIZ
                        int r0 = r0.getHeight()
                        float r7 = (float) r0
                        X.1H13 r0 = r8.a
                        android.view.ViewGroup r0 = r0.LIZIZ
                        int r0 = r0.getWidth()
                        float r5 = (float) r0
                        X.1H13 r0 = r8.a
                        android.view.ViewGroup r0 = r0.LIZIZ
                        int r0 = r0.getHeight()
                        float r4 = (float) r0
                        X.1H13 r0 = r8.a
                        android.view.View r0 = r0.LIZ
                        android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
                        float r2 = r5 / r6
                        float r1 = r4 / r7
                        int r0 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
                        if (r0 >= 0) goto L56
                        float r2 = r2 * r7
                        int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                        if (r0 > 0) goto L56
                        int r0 = (int) r5
                        r3.width = r0
                        int r0 = (int) r2
                        r3.height = r0
                    L4a:
                        X.1H13 r0 = r8.a
                        android.view.View r0 = r0.LIZ
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r3)
                        r0 = 0
                        com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.cancelCount = r0
                        r0 = 1
                        return r0
                    L56:
                        int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
                        if (r0 >= 0) goto L4a
                        float r1 = r1 * r6
                        int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                        if (r0 > 0) goto L4a
                        int r0 = (int) r4
                        r3.height = r0
                        int r0 = (int) r1
                        r3.width = r0
                        goto L4a
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnPreDrawListenerC1362760lSR.onPreDraw():boolean");
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager
    public boolean resetPlayerView(String resetType) {
        Intrinsics.checkNotNullParameter(resetType, "resetType");
        if (this.LIZ.getScaleX() == 1.0f && this.LIZ.getScaleY() == 1.0f) {
            return false;
        }
        this.LIZ.setScaleX(1.0f);
        this.LIZ.setScaleY(1.0f);
        this.LIZ.setX(this.LJIIJJI);
        this.LIZ.setY(this.LJIIL);
        this.LIZ.setPivotX(this.LJIIIZ);
        this.LIZ.setPivotY(this.LJIIJ);
        LIZIZ();
        LIZ(false);
        C1875507Gc.LJ = false;
        ILivePlayerPosition iLivePlayerPosition = this.LIZLLL;
        if (iLivePlayerPosition != null) {
            iLivePlayerPosition.setScaleX(1.0f);
            iLivePlayerPosition.setScaleY(1.0f);
            iLivePlayerPosition.setTranslationX(0.0f);
            iLivePlayerPosition.setTranslationY(0.0f);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007a A[PHI: r1
      0x007a: PHI (r1v1 float) = (r1v0 float), (r1v53 float) binds: [B:29:0x0070, B:31:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleOnTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1H13.handleOnTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1H17] */
    public C1H13(final Context context, View targetView, ViewGroup viewGroup, C06FF c06ff, ILivePlayerPosition iLivePlayerPosition) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.LIZ = targetView;
        this.LIZIZ = viewGroup;
        this.LIZJ = c06ff;
        this.LIZLLL = iLivePlayerPosition;
        C1H15 c1h15 = new C1H15(targetView, viewGroup, iLivePlayerPosition);
        this.LJ = c1h15;
        this.LJFF = new C1H16(context, c1h15);
        final C1H14 c1h14 = new C1H14(targetView, viewGroup, iLivePlayerPosition);
        this.LJI = c1h14;
        this.LJII = new GestureDetector(context, c1h14) { // from class: X.1H17
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, c1h14);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(c1h14, "scrollGestureListener");
                new GestureDetector(context, c1h14);
            }
        };
        this.LJIIIIZZ = true;
        targetView.setClickable(false);
        this.LJIIJJI = targetView.getX();
        this.LJIIL = targetView.getY();
        this.LJIIIZ = targetView.getPivotX();
        this.LJIIJ = targetView.getPivotY();
    }
}
