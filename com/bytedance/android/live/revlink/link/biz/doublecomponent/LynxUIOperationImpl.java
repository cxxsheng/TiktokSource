package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.AbstractC20930516oe;
import X.C0QFA;
import X.C1641050shI;
import X.C170D;
import X.C17AR;
import X.C17MI;
import X.C20467714wC;
import X.C20900316jm;
import X.C20924616nh;
import X.C20977616wF;
import X.C21034117Cu;
import X.C21223317um;
import X.InterfaceC20523115Cg;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20912116lg;
import X.InterfaceC20966216uP;
import android.graphics.RectF;
import androidx.lifecycle.LiveData;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LynxUIOperationImpl implements InterfaceC20966216uP, InterfaceC20523115Cg {
    public final InterfaceC20901616jz a;
    public final String b;
    public final NextLiveData<C0QFA> c;
    public C17MI d;
    public final String e;
    public boolean f;
    public final CompositeDisposable g;
    public boolean h;

    @Override // X.InterfaceC20966216uP
    public final void LIZ(String lynxUrl) {
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
    }

    @Override // X.InterfaceC20966216uP
    public final void LJI() {
    }

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
    }

    @Override // X.InterfaceC20966216uP
    public final NextLiveData LIZJ() {
        return this.c;
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20966216uP
    public final boolean LJFF() {
        return !this.f;
    }

    @Override // X.InterfaceC20966216uP
    public final void LJ() {
        LJIIIIZZ();
        C21223317um.LIZJ(4, "DoubleNativeComponent", "notifyLynxLoadSuccess", null);
    }

    @Override // X.InterfaceC20966216uP
    public final void LJII() {
        C21223317um.LIZJ(4, "DoubleNativeComponent", "setHasFixSize", null);
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.f = false;
        this.g.clear();
        removeAll();
    }

    @Override // X.InterfaceC20966216uP
    public final void removeAll() {
        C21223317um.LIZJ(4, "DoubleNativeComponent", "removeAll", null);
        this.a.n0().LIZLLL(this.d, this.e);
        this.d = null;
    }

    @Override // X.InterfaceC20966216uP
    public final void LIZLLL() {
        C20467714wC c20467714wC = C20467714wC.LIZ;
        c20467714wC.getClass();
        C20924616nh.LJIILJJIL(C20900316jm.LJJIIJZLJL(this), "link_pk_hybrid_lynx_load_failed", (String) C20467714wC.LIZJ.getValue(c20467714wC, C20467714wC.LIZIZ[0]), "context is null", 0, 0, 24);
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        LiveData<AbstractC20930516oe> liveDataN61;
        Disposable disposableLIZLLL;
        DisposableKt.bind(C17AR.LJII(this.a.W1(), new LynxUIOperationImpl$attach$1(this)), this.g);
        DisposableKt.bind(this.a.f(new LynxUIOperationImpl$attach$2(this)), this.g);
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL != null && (liveDataN61 = interfaceC20912116lgLJJL.n61()) != null && (disposableLIZLLL = C17AR.LIZLLL(liveDataN61, new LynxUIOperationImpl$attach$3(this))) != null) {
            DisposableKt.bind(disposableLIZLLL, this.g);
        }
        this.f = true;
    }

    public final void LJIIIIZZ() {
        C17MI c17mi;
        int i;
        int i2;
        int i3;
        C170D c170d;
        C20977616wF value = this.a.W1().getValue();
        if (value == null || (c17mi = this.d) == null) {
            return;
        }
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
        int i4 = 0;
        if (interfaceC20912116lgLJJL != null && interfaceC20912116lgLJJL.LLLF()) {
            i = -C1641050shI.LIZIZ(48);
            i4 = -1;
        } else {
            i = 0;
        }
        boolean zLIZIZ = C21034117Cu.LIZIZ();
        if (zLIZIZ) {
            i2 = 36;
        } else {
            i2 = 150;
        }
        int iLIZIZ = C1641050shI.LIZIZ(i2);
        if (zLIZIZ) {
            i3 = 4;
        } else {
            i3 = 78;
        }
        int iLIZIZ2 = C1641050shI.LIZIZ(i3);
        if (!PadConfigUtils.LIZ()) {
            int iWidth = (int) value.LIZIZ.width();
            int iLIZIZ3 = C1641050shI.LIZIZ(45);
            RectF rectF = value.LIZIZ;
            c170d = new C170D(iWidth, iLIZIZ3, (int) rectF.left, ((int) rectF.bottom) + i, i4);
        } else {
            int iWidth2 = ((int) value.LIZIZ.width()) - (iLIZIZ2 * 2);
            int iLIZIZ4 = C1641050shI.LIZIZ(45);
            RectF rectF2 = value.LIZIZ;
            c170d = new C170D(iWidth2, iLIZIZ4, ((int) rectF2.left) + iLIZIZ2, ((int) rectF2.top) + iLIZIZ, i4);
        }
        this.a.n0().LIZIZ(c170d, c17mi, this.e);
    }

    public LynxUIOperationImpl(InterfaceC20901616jz context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = "LynxUIOperationImpl";
        this.c = new NextLiveData<>();
        this.e = "pkLynxInfo";
        this.g = new CompositeDisposable();
    }

    @Override // X.InterfaceC20966216uP
    public final void updateVisibility(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateVisibility: ");
        sb.append(z);
        C21223317um.LIZJ(4, "DoubleNativeComponent", StringBuilderCache.release(sb), null);
        this.a.n0().LIZ(this.d, z);
    }
}
