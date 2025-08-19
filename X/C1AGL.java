package X;

import X.C1AGN;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AGL, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1AGL<Item, VH extends C1AGN<Item>> {
    public final int LIZ;
    public Function2<? super VH, ? super View, Unit> LIZIZ;
    public C784070UiY<VH> LIZJ;
    public C784070UiY<VH> LIZLLL;
    public C784070UiY<VH> LJ;
    public Function2<? super VH, ? super Throwable, Unit> LJFF;
    public Function1<? super VH, Unit> LJI;
    public Function1<? super VH, Unit> LJII;

    public abstract VH LJIIIZ(View view, C2180391AEw<Item, ?, ?> c2180391AEw);

    public C1AGL(int i) {
        this.LIZ = i;
    }

    public static void LIZLLL(C1AGL c1agl, int i) {
        c1agl.getClass();
        c1agl.LIZLLL = new C784070UiY<>(i, 1, null);
    }

    public static void LJ(C1AGL c1agl, int i) {
        c1agl.getClass();
        c1agl.LJ = new C784070UiY<>(i, 0, null);
    }

    /* renamed from: LJIIJ, reason: merged with bridge method [inline-methods] */
    public final VH LJIIIIZZ(ViewGroup parent, C2180391AEw<Item, ?, ?> manager) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(manager, "manager");
        View root = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), this.LIZ, parent, false);
        Intrinsics.checkNotNullExpressionValue(root, "root");
        VH vh = (VH) LJIIIZ(root, manager);
        C784040UiV c784040UiV = vh.c;
        C784070UiY<VH> c784070UiY = this.LIZJ;
        if (c784070UiY != null) {
            c784070UiY.LIZ(root, vh, c784040UiV);
        }
        C784070UiY<VH> c784070UiY2 = this.LIZLLL;
        if (c784070UiY2 != null) {
            c784070UiY2.LIZ(root, vh, c784040UiV);
        }
        C784070UiY<VH> c784070UiY3 = this.LJ;
        if (c784070UiY3 != null) {
            c784070UiY3.LIZ(root, vh, c784040UiV);
        }
        Function2<? super VH, ? super View, Unit> function2 = this.LIZIZ;
        if (function2 != null) {
            function2.invoke(vh, root);
        }
        return vh;
    }
}
