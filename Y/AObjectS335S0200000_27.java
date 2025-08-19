package Y;

import X.C1231970i3U;
import X.C1277920jFb;
import X.C1277930jFc;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.FindCatchBlockOpt;
import com.bytedance.sysoptimizer.proxyinstance.ProxyInstance;
import com.bytedance.ug.sdk.luckydog.api.model.DeepLinkType;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.DeepLinkImpl;
import com.ss.android.ugc.aweme.crash.ahook.proxy.ProxyHandler;
import com.ss.android.ugc.aweme.crash.proxyinstance.TryProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.task.PreloadInstanceTask;
import com.ss.android.ugc.aweme.legoImp.task.PreloadInstanceTask.FeedFamiliarFragmentPreload;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public class AObjectS335S0200000_27 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$0(AObjectS335S0200000_27 aObjectS335S0200000_27) {
        return DeepLinkImpl.lambda$handleLuckyDeepLink$8((Uri) aObjectS335S0200000_27.l0, (DeepLinkType) aObjectS335S0200000_27.l1);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static final Object invoke$2(AObjectS335S0200000_27 aObjectS335S0200000_27) {
        C1231970i3U c1231970i3U = (C1231970i3U) aObjectS335S0200000_27.l0;
        Aweme aweme = (Aweme) aObjectS335S0200000_27.l1;
        if (c1231970i3U.LLLLIIIILLL() && aweme != null && !C1231970i3U.LLLL(aweme)) {
            c1231970i3U.LLLZIL(aweme);
            return null;
        }
        c1231970i3U.LLLZIIL(false);
        return null;
    }

    public static final Object invoke$1(AObjectS335S0200000_27 aObjectS335S0200000_27) {
        C1231970i3U c1231970i3U = (C1231970i3U) aObjectS335S0200000_27.l0;
        Aweme aweme = (Aweme) aObjectS335S0200000_27.l1;
        if (c1231970i3U.LLLLIIIILLL() && aweme != null && !C1231970i3U.LLLL(aweme)) {
            c1231970i3U.LLLZIL(aweme);
        } else {
            c1231970i3U.LLLZIIL(false);
        }
        return 0;
    }

    public static final Object invoke$5(AObjectS335S0200000_27 aObjectS335S0200000_27) {
        PreloadInstanceTask preloadInstanceTask = (PreloadInstanceTask) aObjectS335S0200000_27.l0;
        Context context = (Context) aObjectS335S0200000_27.l1;
        preloadInstanceTask.getClass();
        PreloadInstanceTask.FeedFamiliarFragmentPreload feedFamiliarFragmentPreload = preloadInstanceTask.new FeedFamiliarFragmentPreload();
        if (feedFamiliarFragmentPreload.getScheduleType() == ScheduleType.IMMEDIATELY) {
            AwemePaasTargetUtilsKt.call(new AObjectS195S0200000_27(feedFamiliarFragmentPreload, context, 6));
        } else {
            Lego.INSTANCE.commit(feedFamiliarFragmentPreload);
        }
        return 0;
    }

    public static final Object invoke$3(AObjectS335S0200000_27 aObjectS335S0200000_27) {
        List<TryProxy.ProxyMethod> list;
        C1277920jFb c1277920jFb = (C1277920jFb) aObjectS335S0200000_27.l0;
        Context context = (Context) aObjectS335S0200000_27.l1;
        try {
            ProxyInstance.updateCallback(new ProxyInstance.ICallback() { // from class: X.02ei
                @Override // com.bytedance.sysoptimizer.proxyinstance.ProxyInstance.ICallback
                public final int d(String str, String str2) {
                    ALog.d(str, str2);
                    PrintStream printStream = System.out;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(str2);
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.proxyinstance.ProxyInstance.ICallback
                public final int e(String str, String str2) {
                    ALog.e(str, str2);
                    PrintStream printStream = System.out;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(str2);
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.proxyinstance.ProxyInstance.ICallback
                public final int e(String str, String str2, Throwable th) {
                    ALog.e(str, str2, th);
                    PrintStream printStream = System.out;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(str2);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(Log.getStackTraceString(th));
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }
            });
            if (c1277920jFb.LJII) {
                try {
                    ProxyInstance.add("com.android.internal.policy.PhoneWindow", "com.bytedance.sysoptimizer.javahook.ProxyPhoneWindowV2");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trpro3phowi", "java/lang/Throwable", ProfileManager.VERSION);
                    ProxyInstance.getCallback().e("SysOptimizerTask", "tryProxyPhoneWindow() called", th);
                }
            }
            if (c1277920jFb.LJIIIIZZ) {
                try {
                    ProxyInstance.add("com.android.internal.policy.DecorView", "com.bytedance.sysoptimizer.javahook.ProxyDecorViewV2");
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.sys", "trpro3dec2v", "java/lang/Throwable", ProfileManager.VERSION);
                    ProxyInstance.getCallback().e("SysOptimizerTask", "tryProxyPhoneWindow() called", th2);
                }
            }
            if (c1277920jFb.LJIIJ) {
                boolean z = c1277920jFb.LJIIJJI;
                boolean z2 = c1277920jFb.LJIIL;
                List<String> list2 = c1277920jFb.LJIILIIL;
                List<String> list3 = c1277920jFb.LJIILJJIL;
                List<String> list4 = c1277920jFb.LJIILL;
                try {
                    ProxyInstance.add("android.os.Handler", "com.ss.android.ugc.aweme.crash.ahook.proxy.ProxyHandler");
                    ProxyHandler.init(z, z2, list2, list3, list4);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.le.ta.sys", "trpro3han", "java/lang/Throwable", ProfileManager.VERSION);
                    ProxyInstance.getCallback().e("SysOptimizerTask", "tryProxyHandler() called", th3);
                }
            }
            if (c1277920jFb.LJIILLIIL && (list = c1277920jFb.LJIIZILJ) != null) {
                Iterator<TryProxy.ProxyMethod> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        TryProxy.LIZ(context, it.next());
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.cr.pro43.try1", "a", "java/lang/Throwable", ProfileManager.VERSION);
                        ProxyInstance.getCallback().e("TryProxy", "add ", th4);
                    }
                }
                return null;
            }
            return null;
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.le.ta.sys", "lambda$tryProxyInstance$30", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("SysOptimizerTask", th5);
            System.out.println(Log.getStackTraceString(th5));
            return null;
        }
    }

    public static final Object invoke$4(AObjectS335S0200000_27 aObjectS335S0200000_27) {
        File[] fileArrListFiles;
        final String strLIZIZ;
        Context context = (Context) aObjectS335S0200000_27.l0;
        C1277930jFc c1277930jFc = (C1277930jFc) aObjectS335S0200000_27.l1;
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "find_catch_block_opt");
        file.mkdirs();
        String absolutePath = file.getAbsolutePath();
        FindCatchBlockOpt.start(context, c1277930jFc.LJFF, c1277930jFc.LJI, c1277930jFc.LJII, c1277930jFc.LJIIIIZZ, new FindCatchBlockOpt.ICallback() { // from class: X.0jFx
            @Override // com.bytedance.sysoptimizer.FindCatchBlockOpt.ICallback
            public final int d(String str, String str2) {
                ALog.d(str, str2);
                return 0;
            }

            @Override // com.bytedance.sysoptimizer.FindCatchBlockOpt.ICallback
            public final int e(String str, String str2) {
                ALog.e(str, str2);
                return 0;
            }

            @Override // com.bytedance.sysoptimizer.FindCatchBlockOpt.ICallback
            public final int e(String str, String str2, Throwable th) {
                ALog.e(str, str2, th);
                return 0;
            }
        }, absolutePath);
        if (c1277930jFc.LIZLLL) {
            FindCatchBlockOpt.Tester.start(context, true, 8000);
        }
        if (c1277930jFc.LJ && (fileArrListFiles = new File(absolutePath).listFiles(new FilenameFilter() { // from class: X.0jFz
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                return str.startsWith("dump_find_catch_block_");
            }
        })) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2 != null && file2.isFile()) {
                    try {
                        strLIZIZ = FileUtils.LIZIZ(file2);
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.cr.uti.FileUtils", "tryReadFile", "java/io/IOException", ProfileManager.VERSION);
                        strLIZIZ = null;
                    }
                    try {
                        Ensure.ensureNotReachHereWithLogType("LOG_TYPE_FindCatchBlock", new Throwable(strLIZIZ) { // from class: com.ss.android.ugc.aweme.legoImp.task.SysOptimizerTask.1FindCatchBlockThrowable
                            public C1FindCatchBlockThrowable(final String strLIZIZ2) {
                                super(strLIZIZ2);
                            }
                        }, "FindCatchBlock");
                        FileUtils.deleteFile(file2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "rfincat1bl", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
        return null;
    }

    public AObjectS335S0200000_27(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
