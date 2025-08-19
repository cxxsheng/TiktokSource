package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;

/* renamed from: X.18hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21398418hv {
    public final Fragment LIZ;
    public final Fragment LIZIZ;
    public QPlayVM LIZJ;
    public Aweme LIZLLL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 254));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 253));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 255));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(324));

    public final ArrayList<C21393118h4> LIZ() {
        return (ArrayList) this.LJII.getValue();
    }

    public final void LIZIZ() {
        QPlayVM qPlayVM = this.LIZJ;
        if (qPlayVM == null) {
            return;
        }
        qPlayVM.h.removeObserver((Observer) this.LJ.getValue());
        qPlayVM.f10002m.removeObserver((Observer) this.LJFF.getValue());
        qPlayVM.c.removeObserver((Observer) this.LJI.getValue());
    }

    public C21398418hv(Fragment fragment, C1025120cfr c1025120cfr) {
        this.LIZ = fragment;
        this.LIZIZ = c1025120cfr;
    }
}
