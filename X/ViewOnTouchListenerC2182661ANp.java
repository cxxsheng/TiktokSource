package X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.effect.VEEffectSeekLayout;
import com.ss.android.ugc.tools.utils.UIUtils;

/* renamed from: X.1ANp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class ViewOnTouchListenerC2182661ANp implements View.OnTouchListener {
    public final FrameLayout a;
    public final RelativeLayout.LayoutParams b;
    public final int c = 1;
    public final /* synthetic */ VEEffectSeekLayout d;

    public final void LIZIZ(float f) {
        this.b.setMargins(Math.round(LIZ(f, this.c)), 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, this.b);
        if (this.c == 1) {
            VEEffectSeekLayout vEEffectSeekLayout = this.d;
            vEEffectSeekLayout.setStartTime(vEEffectSeekLayout.getCursorPosition());
        }
        VEEffectSeekLayout vEEffectSeekLayout2 = this.d;
        InterfaceC741640SwJ interfaceC741640SwJ = vEEffectSeekLayout2.i;
        if (interfaceC741640SwJ != null) {
            ((C741630SwI) interfaceC741640SwJ).LIZ(vEEffectSeekLayout2.LJ(this.a, this.c), this.c, 3);
        }
    }

    public ViewOnTouchListenerC2182661ANp(VEEffectSeekLayout vEEffectSeekLayout, FrameLayout frameLayout) {
        this.d = vEEffectSeekLayout;
        this.a = frameLayout;
        this.b = (RelativeLayout.LayoutParams) frameLayout.getLayoutParams();
    }

    public final float LIZ(float f, int i) {
        int iLIZLLL = this.d.LIZLLL(i);
        VEEffectSeekLayout vEEffectSeekLayout = this.d;
        if (f < vEEffectSeekLayout.j) {
            return -vEEffectSeekLayout.e;
        }
        if (f > ((int) UIUtils.dip2Px(vEEffectSeekLayout.getContext(), this.d.g - 24)) - iLIZLLL) {
            float fDip2Px = UIUtils.dip2Px(this.d.getContext(), this.d.g);
            VEEffectSeekLayout vEEffectSeekLayout2 = this.d;
            return ((fDip2Px - (vEEffectSeekLayout2.j * 2)) - iLIZLLL) + vEEffectSeekLayout2.e;
        }
        VEEffectSeekLayout vEEffectSeekLayout3 = this.d;
        return (f - vEEffectSeekLayout3.j) + (vEEffectSeekLayout3.e * (((2.0f * r6) / ((UIUtils.dip2Px(vEEffectSeekLayout3.getContext(), this.d.g) - (this.d.j * 2)) - iLIZLLL)) - 1.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0010  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            int r1 = r8.getAction()
            r4 = 1
            if (r1 == 0) goto L26
            r5 = 2
            if (r1 == r4) goto L10
            if (r1 == r5) goto L57
            r0 = 3
            if (r1 == r0) goto L10
        Lf:
            return r4
        L10:
            com.ss.android.ugc.aweme.effect.VEEffectSeekLayout r3 = r6.d
            X.0SwJ r2 = r3.i
            if (r2 == 0) goto Lf
            android.widget.FrameLayout r1 = r6.a
            int r0 = r6.c
            int r1 = r3.LJ(r1, r0)
            int r0 = r6.c
            X.0SwI r2 = (X.C741630SwI) r2
            r2.LIZ(r1, r0, r5)
            return r4
        L26:
            float r1 = r8.getRawX()
            int r0 = r6.c
            float r0 = r6.LIZ(r1, r0)
            android.widget.RelativeLayout$LayoutParams r2 = r6.b
            int r1 = java.lang.Math.round(r0)
            r0 = 0
            r2.setMargins(r1, r0, r0, r0)
            android.widget.FrameLayout r1 = r6.a
            android.widget.RelativeLayout$LayoutParams r0 = r6.b
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r1, r0)
            com.ss.android.ugc.aweme.effect.VEEffectSeekLayout r3 = r6.d
            X.0SwJ r2 = r3.i
            if (r2 == 0) goto Lf
            android.widget.FrameLayout r1 = r6.a
            int r0 = r6.c
            int r1 = r3.LJ(r1, r0)
            int r0 = r6.c
            X.0SwI r2 = (X.C741630SwI) r2
            r2.LIZ(r1, r0, r4)
            return r4
        L57:
            float r0 = r8.getRawX()
            r6.LIZIZ(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC2182661ANp.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
