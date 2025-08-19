package X;

import android.os.Handler;
import android.os.Message;
import android.os.MessageQueue;
import android.util.Printer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.HFreqLooperOpt5AB;
import com.ss.android.ugc.aweme.experiment.MainThreadLooperPrinterExperiment;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.legoImp.service.BootMessageScheduler;
import com.ss.android.ugc.aweme.legoImp.service.MainLooperOptService;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.nimbleworker.helper.ReflectHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.lang.reflect.Field;
import java.util.HashMap;

/* renamed from: X.0j11, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1268880j11 implements InterfaceC1286250jT2, Printer {
    public boolean LIZ;
    public final /* synthetic */ MainLooperOptService LIZIZ;

    public C1268880j11(MainLooperOptService mainLooperOptService) {
        this.LIZIZ = mainLooperOptService;
    }

    @Override // X.InterfaceC1286250jT2
    public final void LIZIZ(String str) throws NoSuchFieldException, SecurityException {
        LIZJ(str, true, false);
    }

    @Override // android.util.Printer
    public final void println(String str) throws NoSuchFieldException, SecurityException {
        LIZJ(str, false, false);
    }

    @Override // X.InterfaceC1286250jT2
    public final void LIZ(String str, Message message) throws NoSuchFieldException, SecurityException {
        LIZJ(str, true, true);
    }

    public final void LIZJ(String str, boolean z, boolean z2) throws NoSuchFieldException, SecurityException {
        Printer printer;
        this.LIZIZ.LJIIJ(4096);
        if (!z && (printer = MainLooperOptService.C) != null && printer != this.LIZIZ.B) {
            printer.println(str);
        }
        boolean z3 = true;
        if (this.LIZIZ.h && !Lego.INSTANCE.isBootFinish()) {
            Boolean bool = Boolean.TRUE;
            MainLooperOptService mainLooperOptService = this.LIZIZ;
            if (bool.equals(((HashMap) mainLooperOptService.f).get(mainLooperOptService.e))) {
                return;
            }
            switch (C1268910j14.LIZ[this.LIZIZ.e.ordinal()]) {
                case 1:
                    this.LIZIZ.LJIIJ(8);
                    if (!this.LIZ) {
                        this.LIZIZ.LJIIJ(2);
                        MainLooperOptService mainLooperOptService2 = this.LIZIZ;
                        boolean zLJI = mainLooperOptService2.LJI(mainLooperOptService2.a, mainLooperOptService2.d, mainLooperOptService2.j);
                        this.LIZ = zLJI;
                        if (zLJI) {
                            this.LIZIZ.LJIIJ(4);
                            MainLooperOptService mainLooperOptService3 = this.LIZIZ;
                            mainLooperOptService3.LJII(mainLooperOptService3.d);
                        }
                    }
                    MainLooperOptService mainLooperOptService4 = this.LIZIZ;
                    if (mainLooperOptService4.LJI(mainLooperOptService4.a, mainLooperOptService4.d, mainLooperOptService4.i)) {
                        this.LIZIZ.LJIIJ(16);
                        MainLooperOptService mainLooperOptService5 = this.LIZIZ;
                        mainLooperOptService5.LJII(mainLooperOptService5.d);
                        ((HashMap) this.LIZIZ.f).put(BootMessageScheduler.WatchState.WATCH_ACTIVITY, bool);
                        break;
                    }
                    break;
                case 2:
                    this.LIZIZ.LJIIJ(32);
                    MainLooperOptService mainLooperOptService6 = this.LIZIZ;
                    if (mainLooperOptService6.LJI(mainLooperOptService6.b, mainLooperOptService6.d, 0)) {
                        this.LIZIZ.LJIIJ(64);
                        MainLooperOptService mainLooperOptService7 = this.LIZIZ;
                        mainLooperOptService7.LJII(mainLooperOptService7.d);
                        ((HashMap) this.LIZIZ.f).put(BootMessageScheduler.WatchState.WATCH_ON_MEASURE, bool);
                        break;
                    }
                    break;
                case 3:
                    this.LIZIZ.LJIIJ(128);
                    MainLooperOptService mainLooperOptService8 = this.LIZIZ;
                    Handler handler = mainLooperOptService8.c;
                    if (handler == null) {
                        mainLooperOptService8.LJIIJ(512);
                        ((HashMap) this.LIZIZ.f).put(BootMessageScheduler.WatchState.WATCH_WINDOW_FOCUS_CHANGE, bool);
                        break;
                    } else if (mainLooperOptService8.LJI(handler, mainLooperOptService8.d, 6)) {
                        this.LIZIZ.LJIIJ(256);
                        MainLooperOptService mainLooperOptService9 = this.LIZIZ;
                        mainLooperOptService9.LJII(mainLooperOptService9.d);
                        ((HashMap) this.LIZIZ.f).put(BootMessageScheduler.WatchState.WATCH_WINDOW_FOCUS_CHANGE, bool);
                        break;
                    }
                    break;
                case 4:
                    this.LIZIZ.LJIIJ(1024);
                    MainLooperOptService mainLooperOptService10 = this.LIZIZ;
                    if (mainLooperOptService10.LJI(mainLooperOptService10.b, mainLooperOptService10.d, 0)) {
                        this.LIZIZ.LJIIJ(2048);
                        MainLooperOptService mainLooperOptService11 = this.LIZIZ;
                        mainLooperOptService11.LJII(mainLooperOptService11.d);
                        ((HashMap) this.LIZIZ.f).put(BootMessageScheduler.WatchState.WATCH_ON_DRAW, bool);
                        BootMessageScheduler.LIZJ();
                        break;
                    }
                    break;
                case 5:
                    this.LIZIZ.LJIIJ(32768);
                    MainLooperOptService mainLooperOptService12 = this.LIZIZ;
                    Handler handler2 = mainLooperOptService12.a;
                    MessageQueue messageQueue = mainLooperOptService12.d;
                    try {
                        Field declaredField = mainLooperOptService12.z;
                        if (declaredField == null) {
                            declaredField = mainLooperOptService12.r.getDeclaredField("mMessages");
                            declaredField.setAccessible(true);
                            if (C346801Gd.LIZ()) {
                                mainLooperOptService12.z = declaredField;
                            }
                        }
                        Message messageLJFF = (Message) declaredField.get(messageQueue);
                        if (messageLJFF != null) {
                            if (messageLJFF.what != 159 || messageLJFF.getTarget() != handler2) {
                                do {
                                    if (messageLJFF.what == 159 && messageLJFF.getTarget() == handler2) {
                                        Message messageObtain = Message.obtain(messageLJFF);
                                        QmiHandler.removeMessages2(handler2, messageLJFF.what, messageLJFF.obj);
                                        AsyncStackHandler.sendMessageAtFrontOfQueue(handler2, messageObtain);
                                        Object instanceField = ReflectHelper.getInstanceField(messageObtain.obj.getClass(), "mLifecycleStateRequest", messageObtain.obj);
                                        if (instanceField != null) {
                                            if (instanceField.getClass().getName().contains("PauseActivityItem")) {
                                                mainLooperOptService12.k = true;
                                            } else if (mainLooperOptService12.k && instanceField.getClass().getName().contains("ResumeActivityItem")) {
                                                mainLooperOptService12.l = true;
                                            }
                                        }
                                        this.LIZIZ.LJIIJ(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                                        MainLooperOptService mainLooperOptService13 = this.LIZIZ;
                                        mainLooperOptService13.LJII(mainLooperOptService13.d);
                                        MainLooperOptService mainLooperOptService14 = this.LIZIZ;
                                        if (mainLooperOptService14.l) {
                                            ((HashMap) mainLooperOptService14.f).put(BootMessageScheduler.WatchState.WATCH_DEEPLINK_ACTIVITY, Boolean.TRUE);
                                            break;
                                        }
                                    } else {
                                        messageLJFF = mainLooperOptService12.LJFF(messageLJFF);
                                    }
                                } while (messageLJFF != null);
                            } else {
                                break;
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.mai2", "movacmetfro", "java/lang/Exception", ProfileManager.VERSION);
                        e.getMessage();
                        BootMessageScheduler.LIZJ();
                        return;
                    }
                    break;
                case 6:
                    this.LIZIZ.LJIIJ(131072);
                    MainLooperOptService mainLooperOptService15 = this.LIZIZ;
                    if (mainLooperOptService15.LJI(mainLooperOptService15.b, mainLooperOptService15.d, 0)) {
                        this.LIZIZ.LJIIJ(262144);
                        MainLooperOptService mainLooperOptService16 = this.LIZIZ;
                        mainLooperOptService16.LJII(mainLooperOptService16.d);
                        ((HashMap) this.LIZIZ.f).put(BootMessageScheduler.WatchState.WATCH_TRY_PLAY, bool);
                        break;
                    }
                    break;
            }
            return;
        }
        if (!PlayerSettingCenter.isEnableLogOpt().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Boot Finish: ");
            sb.append(z);
            StringBuilderCache.release(sb);
            BootMessageScheduler.LIZJ();
        }
        MainLooperOptService mainLooperOptService17 = this.LIZIZ;
        if (!mainLooperOptService17.A) {
            mainLooperOptService17.A = true;
            if (z) {
                C1285860jSP.LJ(mainLooperOptService17.B);
                if (HFreqLooperOpt5AB.LIZ()) {
                    C1285850jSO.LIZJ();
                }
            } else {
                if (mainLooperOptService17.LIZ() == this.LIZIZ.B && MainLooperOptService.C != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(MainLooperOptService.C);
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
                C1285860jSP.LJ(this.LIZIZ.B);
                if (HFreqLooperOpt5AB.LIZ()) {
                    C1285850jSO.LIZJ();
                }
            }
        }
        MainLooperOptService mainLooperOptService18 = this.LIZIZ;
        mainLooperOptService18.h = false;
        mainLooperOptService18.a = null;
        mainLooperOptService18.b = null;
        mainLooperOptService18.c = null;
        mainLooperOptService18.d = null;
        mainLooperOptService18.g = null;
    }
}
