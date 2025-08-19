package X;

import android.os.Handler;
import android.os.Message;
import android.util.Printer;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.HFreqLooperOpt5AB;
import com.ss.android.ugc.aweme.experiment.MainThreadLooperPrinterExperiment;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.legoImp.service.BootMessageScheduler;
import com.ss.android.ugc.aweme.legoImp.service.BootMessageService;

/* renamed from: X.0j12, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1268890j12 implements InterfaceC1286250jT2, Printer {
    public boolean LIZ;
    public final /* synthetic */ BootMessageService LIZIZ;

    public C1268890j12(BootMessageService bootMessageService) {
        this.LIZIZ = bootMessageService;
    }

    @Override // X.InterfaceC1286250jT2
    public final void LIZIZ(String str) throws NoSuchFieldException, SecurityException {
        LIZJ(str, true, false);
    }

    @Override // android.util.Printer
    public final void println(String str) throws NoSuchFieldException, SecurityException {
        LIZJ(str, false, this.LIZ);
        this.LIZ = !this.LIZ;
    }

    @Override // X.InterfaceC1286250jT2
    public final void LIZ(String str, Message message) throws NoSuchFieldException, SecurityException {
        LIZJ(str, true, true);
    }

    public final void LIZJ(String str, boolean z, boolean z2) throws NoSuchFieldException, SecurityException {
        Printer printer;
        BootMessageService bootMessageService = this.LIZIZ;
        if (bootMessageService.r) {
            return;
        }
        bootMessageService.LJIILIIL(4096);
        if (!z && (printer = BootMessageService.w) != null && printer != this.LIZIZ.s) {
            printer.println(str);
        }
        boolean z3 = true;
        if (this.LIZIZ.p && !Lego.INSTANCE.isBootFinish()) {
            if (z2) {
                BootMessageService bootMessageService2 = this.LIZIZ;
                boolean[] zArr = bootMessageService2.n;
                int i = bootMessageService2.o;
                if (!zArr[i]) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i == 5) {
                                        bootMessageService2.LJIILIIL(131072);
                                        BootMessageService bootMessageService3 = this.LIZIZ;
                                        if (bootMessageService3.LJIIIZ(true, bootMessageService3.h, bootMessageService3.e, 0)) {
                                            this.LIZIZ.LJIILIIL(262144);
                                            BootMessageService bootMessageService4 = this.LIZIZ;
                                            bootMessageService4.LJIIJ(bootMessageService4.e);
                                            this.LIZIZ.n[5] = true;
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                bootMessageService2.LJIILIIL(1024);
                                BootMessageService bootMessageService5 = this.LIZIZ;
                                if (!bootMessageService5.LJIIIZ(true, bootMessageService5.h, bootMessageService5.e, 0)) {
                                    return;
                                }
                                this.LIZIZ.LJIILIIL(2048);
                                BootMessageService bootMessageService6 = this.LIZIZ;
                                bootMessageService6.LJIIJ(bootMessageService6.e);
                                this.LIZIZ.n[4] = true;
                                return;
                            }
                            bootMessageService2.LJIILIIL(128);
                            BootMessageService bootMessageService7 = this.LIZIZ;
                            Handler handler = bootMessageService7.i;
                            if (handler == null) {
                                bootMessageService7.LJIILIIL(512);
                                this.LIZIZ.n[3] = true;
                                return;
                            } else {
                                if (!bootMessageService7.LJIIIZ(false, handler, bootMessageService7.e, 6)) {
                                    return;
                                }
                                this.LIZIZ.LJIILIIL(256);
                                BootMessageService bootMessageService8 = this.LIZIZ;
                                bootMessageService8.LJIIJ(bootMessageService8.e);
                                this.LIZIZ.n[3] = true;
                                return;
                            }
                        }
                        bootMessageService2.LJIILIIL(32);
                        BootMessageService bootMessageService9 = this.LIZIZ;
                        if (!bootMessageService9.LJIIIZ(true, bootMessageService9.h, bootMessageService9.e, 0)) {
                            return;
                        }
                        this.LIZIZ.LJIILIIL(64);
                        BootMessageService bootMessageService10 = this.LIZIZ;
                        bootMessageService10.LJIIJ(bootMessageService10.e);
                        this.LIZIZ.n[2] = true;
                        return;
                    }
                    bootMessageService2.LJIILIIL(32768);
                    BootMessageService bootMessageService11 = this.LIZIZ;
                    if (!bootMessageService11.LJIIIZ(false, bootMessageService11.f, bootMessageService11.e, 159)) {
                        return;
                    }
                    this.LIZIZ.LJIILIIL(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                    BootMessageService bootMessageService12 = this.LIZIZ;
                    bootMessageService12.LJIIJ(bootMessageService12.e);
                    BootMessageService bootMessageService13 = this.LIZIZ;
                    if (!bootMessageService13.b) {
                        return;
                    }
                    bootMessageService13.n[1] = true;
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Boot Finish: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        BootMessageScheduler.LIZJ();
        BootMessageService bootMessageService14 = this.LIZIZ;
        if (!bootMessageService14.r) {
            bootMessageService14.r = true;
            if (z) {
                C1285860jSP.LJ(bootMessageService14.s);
                if (HFreqLooperOpt5AB.LIZ()) {
                    C1285850jSO.LIZJ();
                }
            } else {
                if (bootMessageService14.LJI() == this.LIZIZ.s) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(BootMessageService.w);
                }
                z3 = false;
            }
        } else {
            z3 = false;
        }
        if (((Boolean) MainThreadLooperPrinterExperiment.LJ.getValue()).booleanValue() && !C393401Yb.LIZ()) {
            if (!z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(null);
            } else if (!z3) {
                C1285860jSP.LJ(this.LIZIZ.s);
                if (HFreqLooperOpt5AB.LIZ()) {
                    C1285850jSO.LIZJ();
                }
            }
        }
        this.LIZIZ.LJIIJJI();
    }
}
