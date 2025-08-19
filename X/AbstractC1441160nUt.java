package X;

import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nUt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1441160nUt {
    public final InterfaceC1441280nV5 LIZ;
    public long LIZIZ;
    public boolean LIZLLL;
    public Integer LJ;
    public boolean LIZJ = true;
    public boolean LJFF = true;
    public final List<C1441220nUz> LJI = new ArrayList();
    public CompositeDisposable LJII = new CompositeDisposable();

    public abstract void LIZIZ(int i, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV2, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV22);

    public AbstractC1441160nUt(C1441170nUu c1441170nUu) {
        this.LIZ = c1441170nUu;
    }

    public final void LIZJ(C945880ac3 c945880ac3) {
        if (!((ArrayList) this.LJI).isEmpty()) {
            c945880ac3.LIZ(this.LJI, this.LIZJ);
        } else if (!this.LIZLLL) {
            LIZIZ(0, c945880ac3, null);
        } else {
            c945880ac3.LIZ(null, this.LIZJ);
        }
    }

    public final void LIZ(int i, List<? extends C1441220nUz> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == 0) {
            ((ArrayList) this.LJI).clear();
        }
        ((ArrayList) this.LJI).addAll(data);
    }
}
