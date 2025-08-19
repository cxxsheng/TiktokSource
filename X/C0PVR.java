package X;

import Y.AObjectS153S0100000_15;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PVR, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PVR implements C0PXP {
    public final KtvContext a;
    public final C0PY2 b;
    public final MutableLiveData<C0PVF> c;
    public final MutableLiveData d;

    public C0PVR() {
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        this.a = ktvContextLJI;
        this.b = ktvContextLJI.f;
        MutableLiveData<C0PVF> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(new C0PVF(C0PWC.LIZIZ.LIZ, LiveNtpUtil.currentTimeMillis(), 0L));
        this.c = mutableLiveData;
        this.d = mutableLiveData;
        mutableLiveData.observeForever(new AObjectS153S0100000_15(this, 217));
    }

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return result.LIZIZ instanceof C0PV8;
    }

    @Override // X.C0PXP
    public final void ad(C650240PVr result) {
        C0PV8 c0pv8;
        C0PVF c0pvfLJIIJ;
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        if ((abstractC650230PVq instanceof C0PV8) && (c0pv8 = (C0PV8) abstractC650230PVq) != null && (c0pvfLJIIJ = c0pv8.LJIIJ()) != null && (!c0pvfLJIIJ.equals(this.c.getValue()))) {
            this.c.setValue(c0pvfLJIIJ);
        }
    }

    public final void LIZ(C0PVZ newState) {
        C0PVF c0pvf;
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (newState instanceof C0PWA) {
            c0pvf = new C0PVF(newState.LIZ, C0PWP.LJFF(KtvContext.L1), ((C0PWA) newState).LIZLLL.LIZ);
        } else if (newState instanceof C0PWB) {
            c0pvf = new C0PVF(newState.LIZ, C0PWP.LJFF(KtvContext.L1), ((C0PWB) newState).LIZJ.LIZ);
        } else {
            c0pvf = new C0PVF(newState.LIZ, C0PWP.LJFF(KtvContext.L1), 0L);
        }
        this.c.setValue(c0pvf);
    }
}
