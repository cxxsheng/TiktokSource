package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.os.Build;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.custommade.CustomInstallActivity;
import com.bytedance.android.gamecp.business.download.custommade.CustomInstaller;
import com.bytedance.android.gamecp.business.download.custommade.bean.CustomInstallInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11eh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19594811eh implements InterfaceC19549611Tv {
    @Override // X.InterfaceC19549611Tv
    public final boolean LIZ(String pkgName) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        return false;
    }

    @Override // X.InterfaceC19549611Tv
    public final boolean LIZLLL(int i) {
        return false;
    }

    @Override // X.InterfaceC19549611Tv
    public final void LJFF(int i) {
    }

    @Override // X.InterfaceC19549611Tv
    public final boolean LJI() {
        return false;
    }

    @Override // X.InterfaceC19549611Tv
    public final void LJII(C19592811eN c19592811eN) {
    }

    public final void LJIIIIZZ(int i, Context context) {
        try {
            GameCPLogger.LIZ("CustomInstaller", "abandonSession sessionId:" + i);
            context.getPackageManager().getPackageInstaller().abandonSession(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.ol", "abases", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("CustomInstaller", "session abandon fail " + Log.getStackTraceString(th));
        }
    }

    @Override // X.InterfaceC19549611Tv
    public final boolean LIZIZ(Intent intent, C19545211Sd c19545211Sd) {
        boolean z;
        int i;
        Integer value;
        if (c19545211Sd.LJIILLIIL == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z && (value = C1921330zzM.LIZ.getValue()) != null && value.intValue() == 0) {
            GameCPLogger.LIZIZ("CustomInstaller", "from order");
            CustomInstaller.LIZLLL(-1001, c19545211Sd);
            return false;
        }
        if (C826900WPd.LIZLLL() != null && intent != null) {
            if (((Boolean) CustomInstaller.LJ.getValue()).booleanValue()) {
                CustomInstaller.LIZLLL(-1019, c19545211Sd);
                GameCPLogger.LIZIZ("CustomInstaller", "预装包通过插件下发，不支持该能力");
                return false;
            }
            C19594111ea c19594111ea = C19594111ea.LIZ;
            if (!(!C19548111Tg.LIZ(c19594111ea.getValue().LJIIJJI()))) {
                CustomInstaller.LIZLLL(-1006, c19545211Sd);
                GameCPLogger.LIZIZ("CustomInstaller", "设备不合法，不支持安装页面定制");
                return false;
            }
            Context contextLIZLLL = C826900WPd.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(contextLIZLLL, "getContext(...)");
            if (AhUtils.isUnknownSourceEnabled(contextLIZLLL) || !C19548111Tg.LIZ(c19594111ea.getValue().LJIIIZ())) {
                Context contextLIZLLL2 = C826900WPd.LIZLLL();
                Intrinsics.checkNotNullExpressionValue(contextLIZLLL2, "getContext(...)");
                if (AhUtils.isUnknownSourceEnabled(contextLIZLLL2) || C19548111Tg.LIZ(c19594111ea.getValue().LJIIJ())) {
                    return true;
                }
            }
            CustomInstaller.LIZLLL(-1007, c19545211Sd);
            GameCPLogger.LIZIZ("CustomInstaller", "设备不合法，不适配取消授权无回调场景");
            return false;
        }
        GameCPLogger.LIZIZ("CustomInstaller", "intent 为 null return");
        ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
        if (intent == null) {
            i = -1002;
        } else {
            i = -1004;
        }
        CustomInstaller.LIZLLL(i, c19545211Sd);
        return false;
    }

    public final void LJIIIZ(int i, Context context) {
        try {
            List<PackageInstaller.SessionInfo> mySessions = context.getPackageManager().getPackageInstaller().getMySessions();
            Intrinsics.checkNotNullExpressionValue(mySessions, "getMySessions(...)");
            GameCPLogger.LIZ("CustomInstaller", "doClearSession sessionId:" + i + " mySessions:" + mySessions.size() + " threadName:" + ThreadMethodProxy.currentThread().getName());
            if (mySessions.size() >= C19594111ea.LIZ.getValue().LJI()) {
                for (PackageInstaller.SessionInfo sessionInfo : mySessions) {
                    if (sessionInfo.getSessionId() != i) {
                        LJIIIIZZ(sessionInfo.getSessionId(), context);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.ol", "docleses", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("CustomInstaller", "clearSession fail " + Log.getStackTraceString(th));
        }
    }

    public final void LJIIJ(PackageInstaller.Session session, File file) throws IOException {
        FileInputStream fileInputStream;
        int i;
        byte[] bArr;
        OutputStream outputStreamOpenWrite = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                outputStreamOpenWrite = session.openWrite("base", 0L, file.length());
                if (Build.VERSION.SDK_INT < 28) {
                    i = 4096;
                } else {
                    i = 1048576;
                }
                bArr = new byte[i];
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        while (true) {
            int i2 = fileInputStream.read(bArr);
            if (i2 == -1) {
                break;
            }
            try {
                outputStreamOpenWrite.write(bArr, 0, i2);
            } catch (Throwable th3) {
                th = th3;
            }
            th = th3;
            try {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.ol", "wrfitses", "java/lang/Throwable", ProfileManager.VERSION);
                throw th;
            } catch (Throwable th4) {
                if (outputStreamOpenWrite != null) {
                    try {
                        outputStreamOpenWrite.close();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.cus.ol", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("outputStream close fail ");
                        sb.append(Log.getStackTraceString(e));
                        GameCPLogger.LIZIZ("CustomInstaller", StringBuilderCache.release(sb));
                    }
                }
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.do.cus.ol", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
                        GameCPLogger.e("CustomInstaller", "fileInputStream close fail", e2);
                    }
                }
                try {
                    GameCPLogger.LIZJ("CustomInstaller", "session abandon start");
                    session.abandon();
                    throw th4;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.g.bu.do.cus.ol", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
                    GameCPLogger.LIZIZ("CustomInstaller", "session abandon fail " + Log.getStackTraceString(e3));
                    throw th4;
                }
            }
        }
        outputStreamOpenWrite.flush();
        session.fsync(outputStreamOpenWrite);
        try {
            outputStreamOpenWrite.close();
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.g.bu.do.cus.ol", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("outputStream close fail ");
            sb2.append(Log.getStackTraceString(e4));
            GameCPLogger.LIZIZ("CustomInstaller", StringBuilderCache.release(sb2));
        }
        try {
            fileInputStream.close();
        } catch (Exception e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.g.bu.do.cus.ol", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.e("CustomInstaller", "fileInputStream close fail", e5);
        }
    }

    @Override // X.InterfaceC19549611Tv
    public final void LJ(final int i, final Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer value = C1921330zzM.LIZ.getValue();
        if (value != null && value.intValue() == 0) {
            GameCPLogger.LIZ("CustomInstaller", "clearSession 对照组 return");
            return;
        }
        Integer value2 = C192180100h.LIZ.getValue();
        if (value2 != null && value2.intValue() == 1 && C19594111ea.LIZ.getValue().LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().submit(new Runnable() { // from class: X.11em
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIIZ(i, context);
                }
            });
        } else {
            LJIIIZ(i, context);
        }
    }

    @Override // X.InterfaceC19549611Tv
    public final void LIZJ(AppCompatActivity context, CustomInstallInfo customInstallInfo, File downloadFile, InterfaceC19595411en interfaceC19595411en) {
        PackageInstaller.Session sessionOpenSession;
        int iCreateSession;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customInstallInfo, "customInstallInfo");
        Intrinsics.checkNotNullParameter(downloadFile, "downloadFile");
        try {
            PackageInstaller.SessionParams sessionParams = new PackageInstaller.SessionParams(1);
            PackageInstaller packageInstaller = context.getPackageManager().getPackageInstaller();
            Intrinsics.checkNotNullExpressionValue(packageInstaller, "getPackageInstaller(...)");
            iCreateSession = packageInstaller.createSession(sessionParams);
            sessionOpenSession = packageInstaller.openSession(iCreateSession);
            Intrinsics.checkNotNullExpressionValue(sessionOpenSession, "openSession(...)");
        } catch (Throwable th) {
            th = th;
            sessionOpenSession = null;
        }
        try {
            LJIIJ(sessionOpenSession, downloadFile);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syncResult=");
            sb.append(true);
            sb.append(" sessionId:");
            sb.append(iCreateSession);
            GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
            Intent intent = new Intent(context, (Class<?>) CustomInstallActivity.class);
            ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
            if (Build.VERSION.SDK_INT >= 31) {
                i = a.PARSE_IS_REMOVABLE_PREINSTALLED_APK;
            } else {
                i = 0;
            }
            sessionOpenSession.commit(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intent, i).getIntentSender());
            sessionOpenSession.close();
            if (interfaceC19595411en != null) {
                interfaceC19595411en.LIZIZ(iCreateSession, "", true);
            }
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.ol", "dosesins2", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.e("CustomInstaller", "fileInputStream close fail", th);
            if (sessionOpenSession != null) {
                try {
                    sessionOpenSession.abandon();
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.a.g.bu.do.cus.ol", "dosesins2", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sessionInstall abandon:");
                    sb2.append(th3.getMessage());
                    GameCPLogger.e("CustomInstaller", StringBuilderCache.release(sb2), th3);
                }
                try {
                    sessionOpenSession.close();
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.b.a.g.bu.do.cus.ol", "dosesins2", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("sessionInstall close:");
                    sb3.append(th4.getMessage());
                    GameCPLogger.e("CustomInstaller", StringBuilderCache.release(sb3), th4);
                }
            }
            if (interfaceC19595411en != null) {
                String stackTraceString = Log.getStackTraceString(th);
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                interfaceC19595411en.LIZIZ(0, stackTraceString, false);
            }
        }
    }
}
