package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.playerkit.model.MediaError;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: X.0tGA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662670tGA extends ViewModel {
    public final C1657820t8L<Unit> a = new C1657820t8L<>();
    public final C1657820t8L<C1663950tIE> b = new C1657820t8L<>();
    public final C1657820t8L<C1663860tI5> c = new C1657820t8L<>();
    public final C1657820t8L<C1663910tIA> d = new C1657820t8L<>();
    public final C1657820t8L<Unit> e = new C1657820t8L<>();
    public final C1657820t8L<Unit> f = new C1657820t8L<>();
    public final C1657820t8L<Unit> g = new C1657820t8L<>();
    public final C1657820t8L<MediaError> h = new C1657820t8L<>();
    public final C1657820t8L<Unit> i = new C1657820t8L<>();
    public final C1657820t8L<Unit> j = new C1657820t8L<>();
    public final C1657820t8L<Boolean> k = new C1657820t8L<>();
    public final C1657820t8L<Integer> l = new C1657820t8L<>();

    /* renamed from: m, reason: collision with root package name */
    public final C1657820t8L<Unit> f3594m = new C1657820t8L<>();
    public Lambda n;
    public WeakReference<InterfaceC20091213cZ> o;

    public static void al1(C1662670tGA c1662670tGA, MediaError mediaError) {
        c1662670tGA.h.LJI(mediaError);
    }

    public static void Yk1(C1662670tGA c1662670tGA, boolean z) {
        c1662670tGA.k.LJI(Boolean.valueOf(z));
    }

    public static void Zk1(C1662670tGA c1662670tGA, int i) {
        c1662670tGA.l.LJI(Integer.valueOf(i));
    }

    public static void bl1(C1662670tGA c1662670tGA, Unit value) {
        c1662670tGA.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        c1662670tGA.f3594m.LJI(value);
    }

    public static void cl1(C1662670tGA c1662670tGA, Unit value) {
        c1662670tGA.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        c1662670tGA.e.LJI(value);
    }
}
