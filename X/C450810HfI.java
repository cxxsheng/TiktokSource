package X;

import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.ka.FileUtils;
import com.bytedance.platform.ka.IKAInternalApi;
import com.bytedance.platform.ka.StrategyConfig;
import com.bytedance.platform.ka.UnDeadLog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Observable;
import java.util.Observer;

/* renamed from: X.0HfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C450810HfI implements IKAInternalApi {
    public final StrategyConfig a;
    public boolean b;

    /* JADX WARN: Type inference failed for: r0v26, types: [X.0HfP] */
    @Override // com.bytedance.platform.ka.IKAInternalApi
    public boolean start() throws ErrnoException {
        UnDeadLog.d("MainProcessImpl", "start");
        if (ToolUtils.LJJIFFI(this.a.getApplication())) {
            this.a.getApplication();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initAppStateListener,mInitEdAppStateListener:");
            sb.append(this.b);
            UnDeadLog.d("MainProcessImpl", StringBuilderCache.release(sb));
            if (!this.b) {
                this.b = true;
                final C450820HfJ c450820HfJLIZJ = C450820HfJ.LIZJ();
                StrategyConfig strategyConfig = this.a;
                c450820HfJLIZJ.getClass();
                UnDeadLog.d("AppStateCallback", "init");
                c450820HfJLIZJ.LIZJ = strategyConfig;
                int i = HandlerThreadC447530Ha0.b;
                TransmitHandler transmitHandler = new TransmitHandler(C447540Ha1.LIZ.getLooper());
                QmiHandler.setName2(transmitHandler, "AppStateCallback_init_mHandler");
                c450820HfJLIZJ.LIZ = transmitHandler;
                if (c450820HfJLIZJ.LIZJ.getTimerEnable()) {
                    strategyConfig.getApplication().getSystemService("activity");
                    c450820HfJLIZJ.LIZLLL();
                }
                c450820HfJLIZJ.LIZIZ = new Runnable() { // from class: X.0HfP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        UnDeadLog.d("AppStateCallback", "mRemoveAppTopFlagRunnable");
                        synchronized (c450820HfJLIZJ.LJ) {
                            if (!c450820HfJLIZJ.LIZLLL) {
                                FileUtils.removeFile(c450820HfJLIZJ.LIZJ.getAppTopFlag());
                                UnDeadLog.d("AppStateCallback", "Remove app top flag");
                            }
                        }
                    }
                };
                c450820HfJLIZJ.LJFF = true;
                c450820HfJLIZJ.LIZLLL = !C0HBG.LIZLLL();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init app foreground status,mAppForeground:");
                sb2.append(c450820HfJLIZJ.LIZLLL);
                UnDeadLog.d("AppStateCallback", StringBuilderCache.release(sb2));
                if (c450820HfJLIZJ.LIZLLL) {
                    c450820HfJLIZJ.LIZ();
                } else {
                    c450820HfJLIZJ.LIZIZ();
                }
                C0HBG.LIZ().addObserver(new Observer() { // from class: X.0HfR
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            final C450820HfJ c450820HfJLIZJ2 = C450820HfJ.LIZJ();
                            c450820HfJLIZJ2.LIZ.post(new Runnable() { // from class: X.0HfU
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c450820HfJLIZJ2.LIZIZ();
                                }
                            });
                        } else {
                            final C450820HfJ c450820HfJLIZJ3 = C450820HfJ.LIZJ();
                            c450820HfJLIZJ3.LIZ.post(new Runnable() { // from class: X.0HfT
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c450820HfJLIZJ3.LIZ();
                                }
                            });
                        }
                    }
                });
            }
            String mainProcessComm = this.a.getMainProcessComm();
            try {
                try {
                    Os.remove(mainProcessComm);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.pla.ka.MainProcessImpl", "initProcCommLink", "java/lang/Exception", ProfileManager.VERSION);
                }
                UnDeadLog.d("MainProcessImpl", "symlink /proc/" + Process.myPid() + "/comm to " + mainProcessComm);
                StringBuilder sb3 = new StringBuilder("/proc/");
                sb3.append(Process.myPid());
                sb3.append("/comm");
                Os.symlink(sb3.toString(), mainProcessComm);
                return true;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.pla.ka.MainProcessImpl", "initProcCommLink", "java/lang/Exception", ProfileManager.VERSION);
                UnDeadLog.e("MainProcessImpl", "Can not link /proc/" + Process.myPid() + "/comm to " + mainProcessComm, e2);
                return false;
            }
        }
        return false;
    }

    public C450810HfI(StrategyConfig strategyConfig) {
        this.a = strategyConfig;
    }
}
