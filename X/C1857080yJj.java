package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1857080yJj implements InterfaceC2248001Crz {
    public final RipsSessionListAdapter LIZ;
    public final InterfaceC1843480xxn LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public boolean LJFF;

    @Override // X.InterfaceC2247991Cry
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC2247991Cry
    public final void LJI() {
    }

    @Override // X.InterfaceC2247991Cry
    public final RecyclerView.Adapter LJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2247991Cry
    public final InterfaceC1843480xxn LJIILIIL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2247991Cry
    public final List<Object> LIZJ() {
        return this.LIZ.mItems;
    }

    @Override // X.InterfaceC2247991Cry
    public final void LIZLLL() {
        Function0<Unit> function0 = this.LJ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC2247991Cry
    public final void LJFF() {
        this.LIZLLL.invoke();
    }

    @Override // X.InterfaceC2247991Cry
    public final boolean LJIIIIZZ(Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item instanceof InterfaceC1857730yKm;
    }

    @Override // X.InterfaceC2247991Cry
    public final void LIZIZ(boolean z) {
        this.LJFF = true;
        if (!z) {
            this.LIZJ.invoke();
        }
    }

    @Override // X.InterfaceC2247991Cry
    public final void LJII(boolean z) {
        Function0<Unit> function0;
        this.LJFF = true;
        if (!z && (function0 = this.LJ) != null) {
            function0.invoke();
        }
    }

    public C1857080yJj(RipsSessionListAdapter bizAdapter, InterfaceC1843480xxn recUserConfigProxy, Function0<Unit> showEmptyTask, Function0<Unit> onBizSuccessTask, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(bizAdapter, "bizAdapter");
        Intrinsics.checkNotNullParameter(recUserConfigProxy, "recUserConfigProxy");
        Intrinsics.checkNotNullParameter(showEmptyTask, "showEmptyTask");
        Intrinsics.checkNotNullParameter(onBizSuccessTask, "onBizSuccessTask");
        this.LIZ = bizAdapter;
        this.LIZIZ = recUserConfigProxy;
        this.LIZJ = showEmptyTask;
        this.LIZLLL = onBizSuccessTask;
        this.LJ = function0;
    }
}
