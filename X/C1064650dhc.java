package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dhc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064650dhc extends C1069070dok implements InterfaceC1064730dhk {
    public final int n;
    public final int o;
    public final boolean p;
    public final C1067900dmr q;
    public boolean r;
    public VisualMode s;

    public C1064650dhc() {
        this(0, null, 0, false, 63);
    }

    @Override // X.C1069070dok
    public final C1069070dok LIZJ(C1069070dok item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this;
    }

    @Override // X.InterfaceC1064730dhk
    public final void LJ(int i) {
        throw null;
    }

    @Override // X.InterfaceC1064730dhk
    public final void LJFF() {
        throw null;
    }

    @Override // X.InterfaceC1064730dhk
    public final void setPos(int i) {
        throw null;
    }

    @Override // X.InterfaceC1064730dhk
    public final void LIZ(VisualMode visualMode) {
        Intrinsics.checkNotNullParameter(visualMode, "<set-?>");
        this.s = visualMode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1064650dhc(int i, C1064990diA presenter, int i2, boolean z, int i3) {
        i = (i3 & 1) != 0 ? R.layout.__res_0x7f0d33e6 : i;
        presenter = (i3 & 2) != 0 ? new C1064990diA() : presenter;
        i2 = (i3 & 4) != 0 ? 0 : i2;
        z = (i3 & 16) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        super(i, presenter, 4);
        this.n = i2;
        this.o = 0;
        this.p = z;
        this.q = null;
        this.r = true;
        this.s = VisualMode.initial;
    }
}
