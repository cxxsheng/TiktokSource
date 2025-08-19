package X;

import Y.ARunnableS45S1200000_46;
import android.view.View;
import com.GlobalProxyLancet;
import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19805812Uj extends AbstractC2206101BFt {
    public final View LJFF;
    public C19806012Ul LJI;

    @Override // X.AbstractC2206101BFt
    public final void LJ() throws IllegalAccessException, IllegalArgumentException {
        View view;
        C19805912Uk c19805912Uk;
        C19806012Ul c19806012Ul = this.LJI;
        if (c19806012Ul == null) {
            return;
        }
        Object parent = this.LJFF.getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            Field field = C19805612Uh.LJII;
            View.AccessibilityDelegate accessibilityDelegateLIZ = C12KZ.LIZ(view);
            if (accessibilityDelegateLIZ instanceof C19805912Uk) {
                c19805912Uk = (C19805912Uk) accessibilityDelegateLIZ;
            } else {
                c19805912Uk = new C19805912Uk(accessibilityDelegateLIZ);
            }
            c19805912Uk.getClass();
            ((ArrayList) c19805912Uk.LIZIZ).remove(c19806012Ul);
            this.LJI = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19805812Uj(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJFF = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.12Ul, java.lang.Object] */
    @Override // X.AbstractC2206101BFt
    public final void LIZJ(final ARunnableS45S1200000_46 callback) throws IllegalAccessException, IllegalArgumentException {
        View view;
        C19805912Uk c19805912Uk;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object parent = this.LJFF.getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            Field field = C19805612Uh.LJII;
            View.AccessibilityDelegate accessibilityDelegateLIZ = C12KZ.LIZ(view);
            if (accessibilityDelegateLIZ instanceof C19805912Uk) {
                c19805912Uk = (C19805912Uk) accessibilityDelegateLIZ;
            } else {
                c19805912Uk = new C19805912Uk(accessibilityDelegateLIZ);
            }
            view.setAccessibilityDelegate(c19805912Uk);
            view.setAccessibilityLiveRegion(1);
            ?? r1 = new InterfaceC19806112Um() { // from class: X.12Ul
                public int LIZ;
                public int LIZIZ;
                public float LIZJ;
                public float LIZLLL;
                public int LJ;
                public int LJFF;

                {
                    this.LIZ = this.LJI.LJFF.getScrollX();
                    this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.LJI.LJFF);
                    this.LIZJ = this.LJI.LJFF.getTranslationX();
                    this.LIZLLL = this.LJI.LJFF.getTranslationY();
                    this.LJ = this.LJI.LJFF.getLeft();
                    this.LJFF = this.LJI.LJFF.getTop();
                }

                @Override // X.InterfaceC19806112Um
                public void onEvent(int i, int i2) {
                    if ((i2 & 1) == 1) {
                        if (this.LIZ != this.LJI.LJFF.getScrollX() || this.LIZIZ != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.LJI.LJFF) || this.LIZJ != this.LJI.LJFF.getTranslationX() || this.LIZLLL != this.LJI.LJFF.getTranslationY() || this.LJ != this.LJI.LJFF.getLeft() || this.LJFF != this.LJI.LJFF.getTop()) {
                            callback.run();
                            this.LIZ = this.LJI.LJFF.getScrollX();
                            this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.LJI.LJFF);
                            this.LIZJ = this.LJI.LJFF.getTranslationX();
                            this.LIZLLL = this.LJI.LJFF.getTranslationY();
                            this.LJ = this.LJI.LJFF.getLeft();
                            this.LJFF = this.LJI.LJFF.getTop();
                        }
                    }
                }
            };
            c19805912Uk.getClass();
            if (!((ArrayList) c19805912Uk.LIZIZ).contains(r1)) {
                ((ArrayList) c19805912Uk.LIZIZ).add(r1);
            }
            this.LJI = r1;
        }
    }
}
