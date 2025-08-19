package X;

import android.app.ActivityManager;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.interfaze.IDeviceKeyListener;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.ka.FileUtils;
import com.bytedance.platform.ka.StrategyConfig;
import com.bytedance.platform.ka.UnDeadLog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HfJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450820HfJ implements IDeviceKeyListener {
    public static volatile C450820HfJ LJI;
    public TransmitHandler LIZ;
    public RunnableC450880HfP LIZIZ;
    public StrategyConfig LIZJ;
    public volatile boolean LIZLLL;
    public final Object LJ = new Object();
    public boolean LJFF;

    public static C450820HfJ LIZJ() {
        if (LJI == null) {
            synchronized (C450820HfJ.class) {
                if (LJI == null) {
                    LJI = new C450820HfJ();
                }
            }
        }
        return LJI;
    }

    public final void LIZ() {
        synchronized (this.LJ) {
            this.LIZLLL = true;
            FileUtils.createNewFile(this.LIZJ.getAppTopFlag());
            UnDeadLog.d("AppStateCallback", "on app foreground");
        }
    }

    public final void LIZLLL() {
        try {
            this.LIZ.postDelayed(new Runnable() { // from class: X.0HIX
                public CallbackRunnable _d_p;

                public static int LIZ(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
                    if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo)) {
                        return runningAppProcessInfo.importance;
                    }
                    Object[] objArr = new Object[0];
                    if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo, objArr)) {
                        return runningAppProcessInfo.importance;
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "I");
                    extraInfo.setHashTokenValue(140337460);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, "int", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                    }
                    int i = runningAppProcessInfo.importance;
                    heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, Integer.valueOf(i), extraInfo, true);
                    return i;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ToolUtils.LJIILLIIL()) {
                            if (TextUtils.equals(runningAppProcessInfo.processName, this.a.LIZJ.getProcName()) && (LIZ(runningAppProcessInfo) == 100 || LIZ(runningAppProcessInfo) == 200 || LIZ(runningAppProcessInfo) == 125)) {
                                this.a.LIZ();
                                UnDeadLog.d("AppStateCallback", "app importance is foreground，createTopFile");
                                break;
                            }
                        }
                        this.a.LIZLLL();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pla.ka.AppStateCallback$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }, this.LIZJ.getTimerTimeStamp());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pla.ka.AppStateCallback", "startTimerForeground", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ() {
        synchronized (this.LJ) {
            this.LIZLLL = false;
            TransmitHandler transmitHandler = this.LIZ;
            if (QmiHandler.hasCallbacks2(transmitHandler, this.LIZIZ)) {
                QmiHandler.removeCallbacks2(transmitHandler, this.LIZIZ);
            }
            transmitHandler.postDelayed(this.LIZIZ, this.LIZJ.getBackgroundProtectInterval());
            UnDeadLog.d("AppStateCallback", "on app background");
        }
    }

    @Override // com.bytedance.common.push.interfaze.IDeviceKeyListener
    public final void onMultiTask() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMultiTask,mInitEd :");
        sb.append(this.LJFF);
        UnDeadLog.d("AppStateCallback", StringBuilderCache.release(sb));
        System.currentTimeMillis();
        if (this.LJFF) {
            this.LIZLLL = false;
            this.LIZ.post(this.LIZIZ);
        }
    }
}
