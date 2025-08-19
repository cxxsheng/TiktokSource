package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.benchmark.collection.service.ByteBenchProcessInterface;
import com.benchmark.collection.service.ByteBenchService;

/* renamed from: X.1Dip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2267801Dip {
    public static C2267801Dip LJII;
    public InterfaceC2267141Dhl LIZ;
    public Context LIZIZ;
    public ServiceConnectionC2267791Dio LIZJ;
    public InterfaceC2267821Dir LJ;
    public ByteBenchProcessInterface LJFF;
    public final BinderC2267781Din LIZLLL = new BinderC2267781Din(this);
    public volatile boolean LJI = false;

    public final void LIZ(int i, String str, String str2) {
        if (C2267911Dj0.LIZJ.LIZIZ.LJ) {
            InterfaceC2267141Dhl interfaceC2267141Dhl = this.LIZ;
            if (interfaceC2267141Dhl == null) {
                if (this.LIZJ == null) {
                    ServiceConnectionC2267791Dio serviceConnectionC2267791Dio = new ServiceConnectionC2267791Dio(this);
                    this.LIZJ = serviceConnectionC2267791Dio;
                    serviceConnectionC2267791Dio.b = i;
                    serviceConnectionC2267791Dio.a = str2;
                    serviceConnectionC2267791Dio.c = str;
                    try {
                        Intent intent = new Intent(this.LIZIZ, (Class<?>) ByteBenchService.class);
                        intent.putExtra("Loglevel", C2268001Dj9.LJIJI.LJIILL);
                        intent.setPackage(this.LIZIZ.getPackageName());
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.LIZIZ, intent, this.LIZJ, 1)) {
                            this.LJI = true;
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        C2267761Dil.LIZ(th);
                        return;
                    }
                }
                return;
            }
            interfaceC2267141Dhl.LJJJJ(i, str, str2, this.LIZLLL);
            return;
        }
        int iStartTest = this.LJFF.startTest(i, str2);
        if (iStartTest < 0) {
            this.LIZLLL.onError(101, iStartTest, "start failed");
        } else {
            this.LIZLLL.onInfo(101, "start");
        }
    }
}
