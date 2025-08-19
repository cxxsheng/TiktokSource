package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* renamed from: X.0K3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515460K3h implements InterfaceC688790QtG {
    public final Function4<Integer, Integer, Float, Long, Unit> LIZ;

    @Override // com.ss.android.vesdk.VECommonCallback
    public final void onCallback(int i, int i2, float f, String str) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C515460K3h(Function4<? super Integer, ? super Integer, ? super Float, ? super Long, Unit> function4) {
        this.LIZ = function4;
    }

    @Override // com.ss.android.vesdk.VECommonCallback
    public final void onCallBackForTrack(int i, int i2, float f, long j) {
        Function4<Integer, Integer, Float, Long, Unit> function4 = this.LIZ;
        if (function4 != null) {
            function4.invoke(Integer.valueOf(i), Integer.valueOf(i2), Float.valueOf(f), Long.valueOf(j));
        }
    }
}
