package X;

import O.O;
import android.os.Looper;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginDeclare;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.MiraPluginEventListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.plugin.PluginDeclareImpl;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderKeeper;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319231Fja implements InterfaceC459150Hsk, InterfaceC458960HsR, MiraPluginEventListener {
    @Override // com.bytedance.mira.MiraPluginEventListener
    public final void onPluginLoaded(final String str) {
        if (str == null) {
            return;
        }
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.1Fjb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IPluginDeclare iPluginDeclareLIZJ;
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPluginDeclare.class, false);
                if (serviceFromMap != null) {
                    iPluginDeclareLIZJ = (IPluginDeclare) serviceFromMap;
                } else {
                    iPluginDeclareLIZJ = PluginDeclareImpl.LIZJ();
                }
                iPluginDeclareLIZJ.LIZ(str);
            }
        });
        Map<String, List<Runnable>> map = PluginOrderKeeper.LIZ;
        PluginOrderKeeper.LIZJ.execute(new Runnable() { // from class: X.1FjZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2319721FkN.LJI(O.C("PluginOrderKeeper plugin ready now, try release ", str), true);
                boolean z = C2319491Fk0.LIZ;
                String packageName = str;
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                C2319331Fjk c2319331Fjk = C2319491Fk0.LIZIZ;
                if (c2319331Fjk != null) {
                    c2319331Fjk.LJ.remove(packageName);
                    if (c2319331Fjk.LJII && c2319331Fjk.LJ.isEmpty()) {
                        AndroidSchedulers.mainThread().scheduleDirect(new RunnableC2319261Fjd(c2319331Fjk));
                        C2319491Fk0.LIZIZ = null;
                    }
                }
                List<Runnable> list = (List) ((HashMap) PluginOrderKeeper.LIZIZ).get(str);
                if (list == null) {
                    return;
                }
                for (Runnable runnable : list) {
                    Map<String, List<Runnable>> map2 = PluginOrderKeeper.LIZ;
                    try {
                        runnable.run();
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.aut16.v2.con7.PluginOrderKeeper$onPluginLoaded$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                C2319721FkN.LJI(O.C("PluginOrderKeeper plugin ready now, released ", str), true);
                ((HashMap) PluginOrderKeeper.LIZIZ).remove(str);
            }
        });
    }

    @Override // X.InterfaceC458960HsR
    public final void LIZ(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        boolean zAreEqual = Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to load plugin: ");
        sb.append(packageName);
        sb.append(", isMainThread: ");
        sb.append(zAreEqual);
        sb.append(", stacktrace: ");
        sb.append(Log.getStackTraceString(new RuntimeException()));
        PluginLogger.LIZLLL("plugin/init", StringBuilderCache.release(sb));
        for (String str : C2213251Bd2.LIZJ(packageName)) {
            if (!Intrinsics.areEqual(str, packageName)) {
                C458010Hqu.LIZIZ().LJIIIIZZ(str);
            }
        }
    }

    @Override // com.bytedance.mira.MiraPluginEventListener
    public final void onPluginInstallResult(final String str, boolean z) {
        if (str != null && z) {
            Map<String, List<Runnable>> map = PluginOrderKeeper.LIZ;
            PluginOrderKeeper.LIZJ.execute(new Runnable() { // from class: X.01gx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<Runnable> list = (List) ((HashMap) PluginOrderKeeper.LIZ).get(str);
                    if (list == null) {
                        return;
                    }
                    for (Runnable runnable : list) {
                        Map<String, List<Runnable>> map2 = PluginOrderKeeper.LIZ;
                        try {
                            runnable.run();
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.aut16.v2.con7.PluginOrderKeeper$onPluginInstalled$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    ((HashMap) PluginOrderKeeper.LIZ).remove(str);
                }
            });
        }
    }

    @Override // X.InterfaceC459150Hsk
    public void onPluginEvent(int i, String packageName, int i2, long j, Throwable th, long j2) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (i == 31000) {
            C1281340jL7.LIZ(i2, j2, packageName);
            Keva keva = C459580HtR.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LOAD_TIMESTAMP_");
            sb.append(packageName);
            keva.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
            return;
        }
        if (i < 12000 || i == 12013 || i >= 20000) {
            return;
        }
        boolean z = C2319491Fk0.LIZ;
        C2319331Fjk c2319331Fjk = C2319491Fk0.LIZIZ;
        if (c2319331Fjk == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AutoPluginManagerV2 onPluginDownloadFailed ");
        sb2.append(packageName);
        C2319721FkN.LJI(StringBuilderCache.release(sb2), true);
        c2319331Fjk.LIZLLL = true;
    }
}
