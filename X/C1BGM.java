package X;

import Y.ARunnableS382S0100000_46;
import Y.ARunnableS45S1200000_46;
import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1BGM, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BGM {
    public static final Rect LJJ = new Rect();
    public static final C2206211BGe LJJI = new C2206211BGe();
    public static final C2206211BGe LJJIFFI = new C2206211BGe();
    public final InterfaceC2206271BGk LIZ;
    public final InterfaceC2206261BGj LIZIZ;
    public final View LIZJ;
    public final long LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final long LJI;
    public final InterfaceC2206251BGi LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public boolean LJIILIIL;
    public ARunnableS45S1200000_46 LJIILJJIL;
    public ARunnableS382S0100000_46 LJIILL;
    public final List<View> LJIILLIIL;
    public Rect LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public String LJIJJ;
    public AbstractC1298010jm0 LJIJJLI;
    public int LJIL;

    public final void LJI() {
        int i;
        int i2;
        Iterator it = ((ArrayList) this.LJIILLIIL).iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view.getVisibility() == 0 && view.getAlpha() != 0.0f && view.getParent() != null && view.isShown() && LIZ(view)) {
                Pair pairLJ = LJ(view);
                Rect rect = (Rect) pairLJ.getFirst();
                if (((Boolean) pairLJ.getSecond()).booleanValue()) {
                    int i3 = rect.left;
                    Rect rect2 = LJJ;
                    int i4 = rect2.left;
                    if (i3 <= i4 && rect.right >= rect2.right) {
                        int i5 = rect.top;
                        int i6 = rect2.bottom;
                        if (i5 < i6 && rect.bottom >= i6) {
                            rect2.bottom = i5;
                        } else {
                            int i7 = rect2.top;
                            if (i5 <= i7 && (i2 = rect.bottom) > i7) {
                                rect2.top = i2;
                            }
                        }
                    } else if (rect.top <= rect2.top && rect.bottom >= rect2.bottom) {
                        int i8 = rect2.right;
                        if (i3 < i8 && rect.right >= i8) {
                            rect2.right = i3;
                        } else if (i3 <= i4 && (i = rect.right) > i4) {
                            rect2.left = i;
                        }
                    }
                }
            }
        }
    }

    public static boolean LIZ(View view) {
        while (view != null) {
            if (view.getAlpha() == 0.0f) {
                return false;
            }
            Object parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        return true;
    }

    public final void LJFF(AbstractC1298010jm0 targetReason) {
        Intrinsics.checkNotNullParameter(targetReason, "targetReason");
        if (!this.LJIIIZ) {
            List<InterfaceC2206161BFz> list = C1BFM.LIZ;
        } else {
            LIZIZ(0, "invisible");
        }
        LIZJ(false, targetReason);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJ(android.view.View r9) {
        /*
            r6 = 2131402510(0x7f0a9f0e, float:1.8425932E38)
            java.lang.Object r5 = r9.getTag(r6)
            boolean r1 = r5 instanceof kotlin.Triple
            r0 = 0
            if (r1 == 0) goto L66
            kotlin.Triple r5 = (kotlin.Triple) r5
        Le:
            long r7 = java.lang.System.currentTimeMillis()
            if (r5 == 0) goto L60
            java.lang.Object r0 = r5.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            long r1 = r0.longValue()
            r0 = 2
            long r3 = (long) r0
            long r1 = r1 + r3
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 > 0) goto L34
            java.lang.Object r0 = r5.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            long r1 = r0.longValue()
            long r1 = r1 - r3
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 >= 0) goto L53
        L34:
            java.lang.Object r2 = r5.getSecond()
            android.graphics.Rect r2 = (android.graphics.Rect) r2
            if (r2 == 0) goto L60
            r2.setEmpty()
        L3f:
            boolean r0 = r9.getGlobalVisibleRect(r2)
            kotlin.Triple r5 = new kotlin.Triple
            java.lang.Long r1 = java.lang.Long.valueOf(r7)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r5.<init>(r1, r2, r0)
            r9.setTag(r6, r5)
        L53:
            java.lang.Object r1 = r5.getSecond()
            java.lang.Object r0 = r5.getThird()
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        L60:
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            goto L3f
        L66:
            r5 = r0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BGM.LJ(android.view.View):kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(android.view.View r8) {
        /*
            android.view.ViewParent r7 = r8.getParent()
            boolean r0 = r7 instanceof android.view.ViewGroup
            if (r0 == 0) goto Le
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
        La:
            r6 = 0
            if (r7 != 0) goto L10
            return r6
        Le:
            r7 = 0
            goto La
        L10:
            kotlin.Pair r0 = LJ(r7)
            java.lang.Object r5 = r0.getFirst()
            android.graphics.Rect r5 = (android.graphics.Rect) r5
            java.lang.Object r0 = r0.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L27
            return r6
        L27:
            int r3 = r8.getLeft()
            int r0 = r7.getScrollX()
            int r3 = r3 - r0
            int r2 = r8.getTop()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r7)
            int r2 = r2 - r0
            android.graphics.Rect r4 = X.C1BGM.LJJ
            int r1 = r8.getWidth()
            int r0 = r8.getHeight()
            r4.set(r6, r6, r1, r0)
            r4.offset(r3, r2)
            boolean r0 = r7.getClipChildren()
            if (r0 == 0) goto Lab
            int r1 = r7.getWidth()
            int r0 = r7.getHeight()
            boolean r2 = r4.intersect(r6, r6, r1, r0)
            if (r2 == 0) goto L81
        L5d:
            boolean r0 = r7.getClipToPadding()
            if (r0 == 0) goto L81
            int r6 = r7.getPaddingLeft()
            int r3 = r7.getPaddingTop()
            int r2 = r7.getWidth()
            int r0 = r7.getPaddingRight()
            int r2 = r2 - r0
            int r1 = r7.getHeight()
            int r0 = r7.getPaddingBottom()
            int r1 = r1 - r0
            boolean r2 = r4.intersect(r6, r3, r2, r1)
        L81:
            android.graphics.Rect r0 = r7.getClipBounds()
            if (r2 == 0) goto L95
            if (r0 == 0) goto L95
            int r3 = r0.left
            int r2 = r0.top
            int r1 = r0.right
            int r0 = r0.bottom
            boolean r2 = r4.intersect(r3, r2, r1, r0)
        L95:
            int r1 = r5.left
            int r0 = r5.top
            r4.offset(r1, r0)
            if (r2 == 0) goto Laa
            int r3 = r5.left
            int r2 = r5.top
            int r1 = r5.right
            int r0 = r5.bottom
            boolean r2 = r4.intersect(r3, r2, r1, r0)
        Laa:
            return r2
        Lab:
            r2 = 1
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BGM.LIZLLL(android.view.View):boolean");
    }

    public final void LIZIZ(int i, String str) {
        if (this.LJIL == i) {
            return;
        }
        this.LJIL = i;
        this.LIZ.LIZ(i);
        InterfaceC2206251BGi interfaceC2206251BGi = this.LJII;
        if (interfaceC2206251BGi != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changePercent, source: ");
            sb.append(str);
            sb.append(", percent: ");
            sb.append(i);
            interfaceC2206251BGi.log(StringBuilderCache.release(sb));
        }
    }

    public final void LIZJ(boolean z, AbstractC1298010jm0 abstractC1298010jm0) {
        if (this.LJIILIIL == z) {
            return;
        }
        this.LJIILIIL = z;
        this.LJIJJLI = abstractC1298010jm0;
        if (!z) {
            TimonTransmit.android_view_View_removeCallbacks(this.LIZJ, this.LJIILJJIL);
            this.LJIILJJIL = null;
            TimonTransmit.android_view_View_removeCallbacks(this.LIZJ, this.LJIILL);
            this.LJIILL = null;
            this.LIZIZ.LIZ(false);
            return;
        }
        long j = this.LIZLLL;
        if (j <= 0) {
            TimonTransmit.android_view_View_removeCallbacks(this.LIZJ, this.LJIILL);
            this.LJIILL = null;
            this.LIZIZ.LIZ(true);
        } else {
            View view = this.LIZJ;
            ARunnableS382S0100000_46 aRunnableS382S0100000_46 = new ARunnableS382S0100000_46(this, 20);
            this.LJIILL = aRunnableS382S0100000_46;
            TimonTransmit.android_view_View_postDelayed(view, aRunnableS382S0100000_46, j);
        }
    }

    public C1BGM(SightBuilder builder, C1BGU percentListener, C1BGO listener) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(percentListener, "percentListener");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = percentListener;
        this.LIZIZ = listener;
        View view$sight_release = builder.getView$sight_release();
        this.LIZJ = view$sight_release;
        this.LIZLLL = builder.LJI;
        this.LJ = builder.LJII;
        this.LJFF = builder.LJIIIIZZ;
        this.LJI = builder.LJIIIZ;
        this.LJII = builder.LJIILJJIL;
        this.LJIIIIZZ = builder.LJIILL;
        this.LJIIIZ = builder.LJIJI;
        this.LJIIJ = builder.LJIJJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$sight_release, R.id.content);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
            this.LJIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        } else {
            this.LJIIJJI = view$sight_release.getResources().getDisplayMetrics().widthPixels;
            List<InterfaceC2206161BFz> list = C1BFM.LIZ;
            Context context = view$sight_release.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "view.context");
            Integer numValueOf = C1BFM.LJ;
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(C1BFM.LIZIZ(context));
                C1BFM.LJ = numValueOf;
            }
            this.LJIIL = numValueOf.intValue();
        }
        this.LJIILLIIL = new ArrayList();
        this.LJIJ = true;
        this.LJIJI = true;
        this.LJIJJ = "";
        this.LJIJJLI = C1303130juG.LIZ;
    }
}
