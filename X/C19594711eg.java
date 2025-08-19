package X;

import Y.AUListenerS223S0100000_39;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.custommade.BeforeInstallGuide;
import com.bytedance.android.gamecp.business.download.custommade.CustomInstaller;
import com.bytedance.android.gamecp.business.download.custommade.NewCustomInstallActivity;
import com.bytedance.android.gamecp.business.download.custommade.bean.CustomInstallInfo;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.depend.IDownloadAppInstallHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11eg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19594711eg implements InterfaceC19549611Tv {
    public C19594911ei LIZIZ;
    public InterfaceC19595411en LIZJ;
    public ValueAnimator LIZLLL;
    public PackageInstaller.Session LJ;
    public final Map<Integer, Boolean> LIZ = new LinkedHashMap();
    public final Set<Integer> LJFF = new LinkedHashSet();
    public String LJI = "";

    @Override // X.InterfaceC19549611Tv
    public final boolean LJI() {
        return C19594111ea.LIZ.getValue().LJIJ();
    }

    @Override // X.InterfaceC19549611Tv
    public final void LJFF(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSessionCommitSuc  sessionId: ");
        sb.append(i);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        if (i <= 0) {
            return;
        }
        this.LJFF.add(Integer.valueOf(i));
    }

    @Override // X.InterfaceC19549611Tv
    public final void LJII(C19592811eN c19592811eN) {
        this.LIZJ = c19592811eN;
        if (CustomInstaller.LIZJ()) {
            C19594911ei c19594911ei = this.LIZIZ;
            if (c19594911ei == null) {
                c19594911ei = new C19594911ei();
            }
            this.LIZIZ = c19594911ei;
            c19594911ei.LIZIZ = this;
            c19594911ei.LIZJ = c19592811eN;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sysSessionCallback  ");
            sb.append(c19594911ei);
            GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
            Intrinsics.checkNotNull(c19594911ei, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.download.custommade.NewSessionInstaller.SysSessionCallback");
        }
    }

    @Override // X.InterfaceC19549611Tv
    public final boolean LIZ(String pkgName) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        boolean z = false;
        if (CustomInstaller.LIZJ() && C19594111ea.LIZ.getValue().LJFF()) {
            if (UtilsKt.LIZIZ(this.LJI) && UtilsKt.LIZIZ(pkgName) && !Intrinsics.areEqual(pkgName, this.LJI)) {
                z = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkIsSessionInstall pkgName ");
            sb.append(pkgName);
            sb.append(" isSessionInstallingPkg:");
            sb.append(this.LJI);
            GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        }
        return z;
    }

    @Override // X.InterfaceC19549611Tv
    public final boolean LIZLLL(int i) {
        boolean zBooleanValue;
        Context contextLIZLLL;
        PackageManager packageManager;
        PackageInstaller packageInstaller;
        PackageInstaller.SessionInfo sessionInfo;
        Object obj = ((LinkedHashMap) this.LIZ).get(Integer.valueOf(i));
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(obj, bool) && LJI() && (contextLIZLLL = C826900WPd.LIZLLL()) != null && (packageManager = contextLIZLLL.getPackageManager()) != null && (packageInstaller = packageManager.getPackageInstaller()) != null && (sessionInfo = packageInstaller.getSessionInfo(i)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isUserCancel getSessionInfo progress: ");
            sb.append(sessionInfo.getProgress());
            GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
            if (sessionInfo.getProgress() > 0.8f) {
                this.LIZ.put(Integer.valueOf(i), bool);
            }
        }
        Boolean bool2 = (Boolean) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(i));
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean z = !zBooleanValue;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isUserCancel sessionId:");
        sb2.append(i);
        sb2.append(" 是否用户取消：");
        sb2.append(z);
        sb2.append("  ");
        sb2.append(C1753206n1.LIZ(this.LIZ));
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb2));
        return z;
    }

    public final void LJIIIIZZ(int i, Context context) {
        try {
            GameCPLogger.LIZ("CustomInstaller", "abandonSession sessionId:" + i);
            context.getPackageManager().getPackageInstaller().abandonSession(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.new12", "abases", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("CustomInstaller", "session abandon fail " + Log.getStackTraceString(th));
        }
    }

    public final int LJIIIZ(PackageInstaller packageInstaller, PackageInstaller.SessionParams sessionParams) throws IOException {
        if (CustomInstaller.LIZJ()) {
            C19594911ei c19594911ei = this.LIZIZ;
            Intrinsics.checkNotNull(c19594911ei, "null cannot be cast to non-null type android.content.pm.PackageInstaller.SessionCallback");
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "NewSessionInstaller_createSession");
            packageInstaller.registerSessionCallback(c19594911ei, transmitHandler);
        }
        int iCreateSession = packageInstaller.createSession(sessionParams);
        if (CustomInstaller.LIZJ()) {
            C19594911ei c19594911ei2 = this.LIZIZ;
            if (c19594911ei2 != null) {
                c19594911ei2.LIZ = iCreateSession;
            }
            this.LIZ.put(Integer.valueOf(iCreateSession), Boolean.FALSE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new createSession: ");
        sb.append(iCreateSession);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        return iCreateSession;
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
            if (CustomInstaller.LIZJ()) {
                Context contextLIZLLL = C826900WPd.LIZLLL();
                Intrinsics.checkNotNullExpressionValue(contextLIZLLL, "getContext(...)");
                if (!AhUtils.isUnknownSourceEnabled(contextLIZLLL) && C19548111Tg.LIZ(c19594111ea.getValue().LJIIIIZZ())) {
                    CustomInstaller.LIZLLL(-1016, c19545211Sd);
                    GameCPLogger.LIZIZ("CustomInstaller", "设备不合法，不适配全机型兼容方案");
                    return false;
                }
            }
            if (!CustomInstaller.LIZJ() || (!C19548111Tg.LIZ(c19594111ea.getValue().LJIIL()))) {
                return true;
            }
            CustomInstaller.LIZLLL(-1017, c19545211Sd);
            GameCPLogger.LIZIZ("CustomInstaller", "设备不合法，不支持后台执行安装准备");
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

    public final void LJIIJ(int i, Context context) {
        try {
            List<PackageInstaller.SessionInfo> mySessions = context.getPackageManager().getPackageInstaller().getMySessions();
            Intrinsics.checkNotNullExpressionValue(mySessions, "getMySessions(...)");
            GameCPLogger.LIZ("CustomInstaller", "doClearSession sessionId:" + i + " mySessions:" + mySessions.size());
            if (mySessions.size() >= C19594111ea.LIZ.getValue().LJI()) {
                for (PackageInstaller.SessionInfo sessionInfo : mySessions) {
                    if (sessionInfo.getSessionId() != i) {
                        LJIIIIZZ(sessionInfo.getSessionId(), context);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.new12", "doclealses", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("CustomInstaller", "clearSession fail " + Log.getStackTraceString(th));
        }
    }

    public final void LJIILIIL(final int i, final Context context) {
        int i2;
        final FragmentActivity fragmentActivity;
        if (!C11TX.LIZ()) {
            GameCPLogger.LIZ("CustomInstaller", "sessionCommit onBackground return");
            if (context instanceof NewCustomInstallActivity) {
                C19549711Tw.LIZ.onSessionCommitInBgEvent(((NewCustomInstallActivity) context).q);
            }
            Activity topActivity = HostProxy.getHostService().getHostAppService().getTopActivity();
            if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    fragmentActivity.getLifecycle().addObserver(new C19593711eW(fragmentActivity.getLifecycle(), context, this, i));
                    return;
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "NewSessionInstaller_registerAppLifeCycle");
                transmitHandler.post(new Runnable() { // from class: X.11eZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        fragmentActivity.getLifecycle().addObserver(new C19593711eW(fragmentActivity.getLifecycle(), context, this, i));
                    }
                });
                return;
            }
            return;
        }
        Intent intent = new Intent(context, (Class<?>) NewCustomInstallActivity.class);
        ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
        if (Build.VERSION.SDK_INT >= 31) {
            i2 = a.PARSE_IS_REMOVABLE_PREINSTALLED_APK;
        } else {
            i2 = 0;
        }
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intent, i2);
        PackageInstaller.Session session = this.LJ;
        if (session != null) {
            session.commit(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity.getIntentSender());
        }
        PackageInstaller.Session session2 = this.LJ;
        if (session2 != null) {
            session2.close();
        }
        if (context instanceof NewCustomInstallActivity) {
            C19549711Tw c19549711Tw = C19549711Tw.LIZ;
            Map<String, String> map = ((NewCustomInstallActivity) context).q;
            map.put("is_foreground", ProfileManager.VERSION);
            c19549711Tw.onSessionCommitInBgEvent(map);
        }
    }

    public final void LJIILJJIL(PackageInstaller.Session session, File file) throws IOException {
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
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.new12", "wrfitses", "java/lang/Throwable", ProfileManager.VERSION);
                throw th;
            } catch (Throwable th4) {
                if (outputStreamOpenWrite != null) {
                    try {
                        outputStreamOpenWrite.close();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.cus.new12", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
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
                        CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.do.cus.new12", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
                        GameCPLogger.e("CustomInstaller", "fileInputStream close fail", e2);
                    }
                }
                try {
                    GameCPLogger.LIZJ("CustomInstaller", "session abandon start");
                    session.abandon();
                    throw th4;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.g.bu.do.cus.new12", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(e4, "c.b.a.g.bu.do.cus.new12", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("outputStream close fail ");
            sb2.append(Log.getStackTraceString(e4));
            GameCPLogger.LIZIZ("CustomInstaller", StringBuilderCache.release(sb2));
        }
        try {
            fileInputStream.close();
        } catch (Exception e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.g.bu.do.cus.new12", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.e("CustomInstaller", "fileInputStream close fail", e5);
        }
    }

    public final void LJIIJJI(int i, Context context, boolean z) {
        if (i > 0 && z) {
            C19594111ea c19594111ea = C19594111ea.LIZ;
            if (c19594111ea.getValue().LJIILLIIL()) {
                if (CustomInstaller.LIZJ()) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "NewSessionInstaller_cancelProgressAnimation");
                    transmitHandler.post(new Runnable() { // from class: X.0QMx
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Unit unit;
                            try {
                                ValueAnimator valueAnimator = this.a.LIZLLL;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Result.m1866constructorimpl(unit);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.NewSessionInstaller$cancelProgressAnimation$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    });
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doClearCurSession sessionId:");
                sb.append(i);
                sb.append(' ');
                GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
                if (!c19594111ea.getValue().LJIILL()) {
                    this.LJFF.remove(Integer.valueOf(i));
                }
                LJIIIIZZ(i, context);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doClearCurSession false, sessionId:");
        sb2.append(i);
        sb2.append(" isClearCurSession:");
        sb2.append(z);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC19549611Tv
    public final void LJ(final int i, final Context context, final boolean z) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJI = "";
        if (!CustomInstaller.LIZJ()) {
            GameCPLogger.LIZ("CustomInstaller", "unRegisterSessionCallback return");
        } else {
            try {
                StringBuilder sb = new StringBuilder("unRegisterSessionCallback: ");
                sb.append(i);
                sb.append(" callback.id:");
                C19594911ei c19594911ei = this.LIZIZ;
                if (c19594911ei != null) {
                    numValueOf = Integer.valueOf(c19594911ei.LIZ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", sysSessionCallback:");
                sb.append(this.LIZIZ);
                GameCPLogger.LIZ("CustomInstaller", sb.toString());
                C19594911ei c19594911ei2 = this.LIZIZ;
                if (c19594911ei2 != null && c19594911ei2.LIZ == i) {
                    GameCPLogger.LIZ("CustomInstaller", "unRegisterSessionCallback: " + i);
                    context.getPackageManager().getPackageInstaller().unregisterSessionCallback(c19594911ei2);
                }
                this.LIZIZ = null;
                this.LIZ.remove(Integer.valueOf(i));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.new12", "unregsescal1", "java/lang/Throwable", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("CustomInstaller", "unRegisterSessionCallback fail " + Log.getStackTraceString(th));
            }
        }
        this.LIZJ = null;
        if (C19594111ea.LIZ.getValue().LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().submit(new Runnable() { // from class: X.11ek
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIJJI(i, context, z);
                    this.a.LJIIJ(i, context);
                }
            });
        } else {
            LJIIJJI(i, context, z);
            LJIIJ(i, context);
        }
    }

    @Override // X.InterfaceC19549611Tv
    public final void LIZJ(AppCompatActivity context, final CustomInstallInfo customInstallInfo, File downloadFile, InterfaceC19595411en interfaceC19595411en) {
        int iLJIIIZ;
        PackageInstaller packageInstaller;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customInstallInfo, "customInstallInfo");
        Intrinsics.checkNotNullParameter(downloadFile, "downloadFile");
        try {
            this.LJI = customInstallInfo.getPkgName();
            if (CustomInstaller.LIZJ()) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "NewSessionInstaller_startProgressAnimation");
                transmitHandler.post(new Runnable() { // from class: X.11ej
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iIntValue;
                        Integer num;
                        C19594711eg c19594711eg = this.a;
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 950);
                        CustomInstallInfo customInstallInfo2 = customInstallInfo;
                        C19594711eg c19594711eg2 = this.a;
                        BeforeInstallGuide beforeInstallGuide = customInstallInfo2.getBeforeInstallGuide();
                        if (beforeInstallGuide != null && (num = beforeInstallGuide.stayDuration) != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 20;
                        }
                        valueAnimatorOfInt.setDuration(iIntValue * 1000);
                        valueAnimatorOfInt.addUpdateListener(new AUListenerS223S0100000_39(c19594711eg2, 6));
                        valueAnimatorOfInt.setInterpolator(new TimeInterpolator() { // from class: X.11el
                            @Override // android.animation.TimeInterpolator
                            public final float getInterpolation(float f) {
                                return ((float) Math.log10((100 * f) + 1)) / 2;
                            }
                        });
                        c19594711eg.LIZLLL = valueAnimatorOfInt;
                        ValueAnimator valueAnimator = this.a.LIZLLL;
                        if (valueAnimator != null) {
                            valueAnimator.start();
                        }
                    }
                });
            }
            PackageInstaller.SessionParams sessionParams = new PackageInstaller.SessionParams(1);
            packageInstaller = context.getPackageManager().getPackageInstaller();
            Intrinsics.checkNotNullExpressionValue(packageInstaller, "getPackageInstaller(...)");
            iLJIIIZ = LJIIIZ(packageInstaller, sessionParams);
        } catch (Throwable th) {
            th = th;
            iLJIIIZ = 0;
        }
        try {
            InterfaceC19595411en interfaceC19595411en2 = this.LIZJ;
            if (interfaceC19595411en2 != null) {
                interfaceC19595411en2.LIZLLL(iLJIIIZ);
            }
            PackageInstaller.Session sessionOpenSession = packageInstaller.openSession(iLJIIIZ);
            Intrinsics.checkNotNullExpressionValue(sessionOpenSession, "openSession(...)");
            this.LJ = sessionOpenSession;
            LJIILJJIL(sessionOpenSession, downloadFile);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("writeSessionResult:");
            sb.append(true);
            sb.append(" sessionId:");
            sb.append(iLJIIIZ);
            GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
            LJIILIIL(iLJIIIZ, context);
            LJIIL(context, iLJIIIZ, true, "");
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.new12", "dosesins2", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.e("CustomInstaller", "fileInputStream close fail", th);
            try {
                PackageInstaller.Session session = this.LJ;
                if (session != null) {
                    session.abandon();
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.a.g.bu.do.cus.new12", "dosesins2", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sessionInstall abandon:");
                sb2.append(th3.getMessage());
                GameCPLogger.e("CustomInstaller", StringBuilderCache.release(sb2), th3);
            }
            try {
                PackageInstaller.Session session2 = this.LJ;
                if (session2 != null) {
                    session2.close();
                }
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.b.a.g.bu.do.cus.new12", "dosesins2", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sessionInstall close:");
                sb3.append(th4.getMessage());
                GameCPLogger.e("CustomInstaller", StringBuilderCache.release(sb3), th4);
            }
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            LJIIL(context, iLJIIIZ, false, stackTraceString);
        }
    }

    public final void LJIIL(AppCompatActivity appCompatActivity, int i, boolean z, String str) {
        CustomInstallInfo customInstallInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sessionInstallCallback：");
        sb.append(this.LIZJ);
        sb.append(", isSuc");
        sb.append(z);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        InterfaceC19595411en interfaceC19595411en = this.LIZJ;
        if (interfaceC19595411en != null) {
            interfaceC19595411en.LIZIZ(i, str, z);
        }
        if (CustomInstaller.LIZJ() && CustomInstaller.LIZLLL != null && !z) {
            GameCPLogger.LIZ("CustomInstaller", "调起系统安装");
            C11T5 c11t5 = CustomInstaller.LIZLLL;
            if (c11t5 != null && (customInstallInfo = c11t5.LIZJ) != null) {
                String pkgName = customInstallInfo.getPkgName();
                if (pkgName == null) {
                    pkgName = "";
                }
                Intent intent = CustomInstaller.LIZ.get(pkgName);
                if (intent == null) {
                    GameCPLogger.LIZIZ("CustomInstaller", "doSystemInstall intent 为null return");
                    return;
                }
                try {
                    IDownloadAppInstallHandler appInstallHandler = AppDownloader.getInstance().getAppInstallHandler();
                    if (appInstallHandler != null) {
                        appInstallHandler.startActivity(appCompatActivity, intent);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(appCompatActivity, intent);
                    }
                    if (appCompatActivity instanceof NewCustomInstallActivity) {
                        C19549711Tw.LIZ.onBgInstallFailEvent(((NewCustomInstallActivity) appCompatActivity).q);
                    }
                    CustomInstaller.LIZLLL = null;
                    CustomInstaller.LIZ(appCompatActivity, i, true, customInstallInfo.getPkgName());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.new12", "dosysins2", "java/lang/Throwable", ProfileManager.VERSION);
                    GameCPLogger.e("CustomInstaller", "doSystemInstall exception", th);
                }
            }
        }
    }
}
