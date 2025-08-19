package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.IMvpListInfo;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20912216lh extends C1627510sLS implements InterfaceC20905916kg, InterfaceC21046917Hs {
    public final /* synthetic */ PkDoubleDataContext b;
    public final /* synthetic */ PkDoubleDataContext c;

    @Override // X.InterfaceC20905916kg
    public final boolean L90() {
        return this.b.L90();
    }

    @Override // X.InterfaceC21046917Hs
    public final boolean LJJLI() {
        return this.c.LJJLI();
    }

    @Override // X.InterfaceC21046917Hs
    public final boolean LLLF() {
        return this.c.LLLF();
    }

    @Override // X.InterfaceC21046917Hs
    public final IBattleShellConfig getShellConfig() {
        return this.c.getShellConfig();
    }

    @Override // X.InterfaceC20905916kg
    public final int DE0() {
        return this.b.o;
    }

    @Override // X.InterfaceC20905916kg
    public final int Dm() {
        return this.b.G;
    }

    @Override // X.InterfaceC20905916kg
    public final LiveData<List<IMvpListInfo.IMvpExtra>> Ea1() {
        return this.b.I;
    }

    @Override // X.InterfaceC20905916kg
    public final LiveData<List<IMvpListInfo.IMvpExtra>> Ec1() {
        return this.b.H;
    }

    @Override // X.InterfaceC20905916kg
    public final C20965916uM IB() {
        return this.b.V;
    }

    @Override // X.InterfaceC20905916kg
    public final boolean LZ0() {
        return this.b.y;
    }

    @Override // X.InterfaceC20905916kg
    public final int P70() {
        return this.b.U;
    }

    @Override // X.InterfaceC20905916kg
    public final MutableLiveData<Boolean> Pj0() {
        return this.b.M;
    }

    @Override // X.InterfaceC20905916kg
    public final MutableLiveData R3() {
        return this.b.p;
    }

    @Override // X.InterfaceC20905916kg
    public final LiveData<String> UD0() {
        return this.b.q;
    }

    @Override // X.InterfaceC20905916kg
    public final PublishSubject<Boolean> XI0() {
        return this.b.P;
    }

    @Override // X.InterfaceC20905916kg
    public final boolean XJ() {
        return this.b.z;
    }

    @Override // X.InterfaceC20905916kg
    public final MutableLiveData<Boolean> Yp() {
        return this.b.L;
    }

    @Override // X.InterfaceC20905916kg
    public final MutableLiveData<Boolean> aI0() {
        return this.b.K;
    }

    @Override // X.InterfaceC20905916kg
    public final MutableLiveData<C959950ayk> bn0() {
        return this.b.N;
    }

    @Override // X.InterfaceC20905916kg
    public final String ee0() {
        return this.b.S;
    }

    @Override // X.InterfaceC20905916kg
    public final Integer fQ() {
        return this.b.D;
    }

    @Override // X.InterfaceC20905916kg
    public final String getConnectionType() {
        return this.b.C;
    }

    @Override // X.InterfaceC20905916kg
    public final String getEndReason() {
        return this.b.E;
    }

    @Override // X.InterfaceC20905916kg
    public final int getInviteType() {
        return this.b.n;
    }

    @Override // X.InterfaceC20905916kg
    public final long getLinkStartTime() {
        return this.b.A;
    }

    @Override // X.InterfaceC20905916kg
    public final boolean gi0() {
        return this.b.B;
    }

    @Override // X.InterfaceC20905916kg
    public final MutableLiveData<Integer> md0() {
        return this.b.f6080O;
    }

    @Override // X.InterfaceC20905916kg
    public final boolean pm() {
        return this.b.x;
    }

    @Override // X.InterfaceC20905916kg
    public final boolean rI0() {
        return this.b.T;
    }

    @Override // X.InterfaceC20905916kg
    public final String xO0() {
        return this.b.F;
    }

    public C20912216lh(PkDoubleDataContext doubleDataContext) {
        Intrinsics.checkNotNullParameter(doubleDataContext, "doubleDataContext");
        this.b = doubleDataContext;
        this.c = doubleDataContext;
    }

    @Override // X.InterfaceC20905916kg
    public final void vb(List list, boolean z) {
        PkDoubleDataContext pkDoubleDataContext = this.b;
        pkDoubleDataContext.v = z;
        pkDoubleDataContext.w = list;
    }
}
