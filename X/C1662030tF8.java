package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.playerkit.model.MediaError;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tF8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662030tF8 extends ViewModel {
    public final C1657820t8L<String> a = new C1657820t8L<>();
    public final C1657820t8L<String> b = new C1657820t8L<>();
    public final C1657820t8L<String> c = new C1657820t8L<>();
    public final C1657820t8L<String> d = new C1657820t8L<>();
    public final C1657820t8L<String> e = new C1657820t8L<>();
    public final C1657820t8L<String> f = new C1657820t8L<>();
    public final C1657820t8L<Pair<String, MediaError>> g = new C1657820t8L<>();
    public final C1657820t8L<String> h = new C1657820t8L<>();
    public final C1657820t8L<Pair<String, Boolean>> i = new C1657820t8L<>();
    public final C1657820t8L<String> j;
    public final C1657820t8L<String> k;
    public final C1657820t8L<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final C1657820t8L<Integer> f3591m;
    public final C1657820t8L<Triple<Long, Boolean, Boolean>> n;
    public final C1657820t8L<Float> o;
    public Function0<Long> p;
    public int q;
    public boolean r;
    public int s;

    public C1662030tF8() {
        new C1657820t8L();
        this.j = new C1657820t8L<>();
        this.k = new C1657820t8L<>();
        this.l = new C1657820t8L<>();
        this.f3591m = new C1657820t8L<>();
        this.n = new C1657820t8L<>();
        this.o = new C1657820t8L<>();
    }

    public static void Zk1(C1662030tF8 c1662030tF8, Pair value) {
        c1662030tF8.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        c1662030tF8.i.LJI(value);
    }

    public final void Yk1(boolean z, boolean z2) {
        if (z2) {
            this.l.LJII(Boolean.valueOf(z));
        } else {
            this.l.LJI(Boolean.valueOf(z));
        }
    }

    public final void al1(boolean z, Triple value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (z) {
            this.n.LJII(value);
        } else {
            this.n.LJI(value);
        }
    }
}
