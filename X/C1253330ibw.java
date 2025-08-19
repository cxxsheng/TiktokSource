package X;

import com.ss.android.ugc.route_monitor.utils.Logger;

/* renamed from: X.0ibw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253330ibw extends AbstractC1253570icK {
    public static final C1253330ibw LJ = new C1253330ibw();

    @Override // X.AbstractC1253570icK
    public final String LIZLLL() {
        return "route_out_monitor_combine_biz_result";
    }

    @Override // X.AbstractC1253570icK
    public final String LJFF() {
        return "route_out_combine_biz_event_data.json";
    }

    @Override // X.AbstractC1253570icK
    public final String LJ() {
        return C1253460ic9.LIZLLL();
    }

    @Override // X.AbstractC1253570icK
    public final void LJIIJ(Throwable th) {
        Logger.LIZJ.i("CombineBizEventDataReporter", "saveDataToLocal() called");
        super.LJIIJ(th);
    }
}
