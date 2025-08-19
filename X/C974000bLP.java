package X;

import X.C709802j7;
import X.C974000bLP;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS118S1000000_23;
import kotlin.jvm.internal.ALambdaS136S0110000_23;
import kotlin.jvm.internal.ALambdaS199S1100000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@ABKey("player_lib_load_opt2")
/* renamed from: X.0bLP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974000bLP extends AbstractC435801g1 {
    public static final C974000bLP LIZ = new C974000bLP();
    public static final ConcurrentHashMap<String, C974010bLQ> LIZIZ = new ConcurrentHashMap<>();
    public static long LIZJ = -1;
    public static boolean LIZLLL;
    public static boolean LJ;

    @Override // X.AbstractC435801g1, com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final /* bridge */ /* synthetic */ String getDefValue() {
        return "";
    }

    @Override // X.AbstractC435801g1, com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String getDefValue() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "player_lib_load_opt2";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String abValue() {
        return ABManager.getInstance().getStringValue(true, "player_lib_load_opt2", 31744, "");
    }

    @JvmStatic
    public static final void LIZIZ(String str) {
        C974010bLQ c974010bLQPutIfAbsent;
        if (ThreadMethodProxy.currentThread().getId() == LIZJ || LIZLLL || str == null) {
            return;
        }
        ConcurrentHashMap<String, C974010bLQ> concurrentHashMap = LIZIZ;
        C974010bLQ c974010bLQ = concurrentHashMap.get(str);
        if (c974010bLQ == null && (c974010bLQPutIfAbsent = concurrentHashMap.putIfAbsent(str, (c974010bLQ = new C974010bLQ(str, Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))))) != null) {
            c974010bLQ = c974010bLQPutIfAbsent;
        }
        C974010bLQ c974010bLQ2 = c974010bLQ;
        if (c974010bLQ2.LIZJ == -1) {
            new ALambdaS854S0100000_23(c974010bLQ2, 426);
            c974010bLQ2.LIZJ = SystemClock.elapsedRealtime();
            c974010bLQ2.LJFF = c974010bLQ2.LIZ();
        }
    }

    @JvmStatic
    public static final void LIZ(String str, boolean z) {
        if (ThreadMethodProxy.currentThread().getId() == LIZJ || LIZLLL || str == null) {
            return;
        }
        C974010bLQ c974010bLQ = LIZIZ.get(str);
        if (c974010bLQ != null && c974010bLQ.LIZLLL == -1) {
            new ALambdaS136S0110000_23(c974010bLQ, z, 3);
            if (z) {
                c974010bLQ.LIZLLL = SystemClock.elapsedRealtime();
            } else {
                c974010bLQ.LIZJ = -1L;
            }
            c974010bLQ.LJ = z;
            c974010bLQ.LJFF = c974010bLQ.LIZ();
        }
        if (TextUtils.equals(str, "keva") && !LJ) {
            LJ = true;
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.player.ab.PlayerLibLoadOpt2$tryPreload$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C974000bLP c974000bLP = C974000bLP.LIZ;
                    c974000bLP.getClass();
                    final long updateVersionCode = AppContextManager.INSTANCE.getUpdateVersionCode();
                    final long j = PlayerLaunchOpt.LIZJ().getLong("key_last_launch_load_lib_version", -1L);
                    if (updateVersionCode == j) {
                        AFLambdaS321S0000000_23.get$arr$(776);
                    } else {
                        new Function0<String>() { // from class: com.ss.android.ugc.aweme.player.ab.PlayerLibLoadOpt2$init$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ String invoke() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("init: ");
                                sb.append(updateVersionCode);
                                sb.append(" != ");
                                sb.append(j);
                                sb.append(", clear store libs");
                                return StringBuilderCache.release(sb);
                            }
                        };
                        PlayerLaunchOpt.LIZJ().storeString("key_last_launch_load_lib", "");
                        PlayerLaunchOpt.LIZJ().storeLong("key_last_launch_load_lib_version", updateVersionCode);
                    }
                    C974000bLP.LIZJ = ThreadMethodProxy.currentThread().getId();
                    if (!C709802j7.LIZIZ()) {
                        AFLambdaS321S0000000_23.get$arr$(777);
                    } else if (c974000bLP.getValue().length() == 0) {
                        AFLambdaS321S0000000_23.get$arr$(778);
                    } else if (StringsKt__StringsJVMKt.startsWith$default(c974000bLP.getValue(), "preload_launch_all_lib", false, 2, null)) {
                        List<String> listSplitToListBy = c974000bLP.splitToListBy(c974000bLP.getValue(), ',');
                        String string = PlayerLaunchOpt.LIZJ().getString("key_last_launch_load_lib", null);
                        PlayerLaunchOpt.LIZJ().storeString("key_last_launch_load_lib", "");
                        new ALambdaS118S1000000_23(string, 4);
                        List<String> listSplitToListBy2 = c974000bLP.splitToListBy(string, ',');
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listSplitToListBy2) {
                            if (!listSplitToListBy.contains(obj)) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            try {
                                if (!C974000bLP.LIZIZ.containsKey(str2)) {
                                    new ALambdaS118S1000000_23(str2, 5);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str2);
                                    new ALambdaS118S1000000_23(str2, 6);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.ab.pla34", "trprelaslaulib1", "java/lang/Throwable", ProfileManager.VERSION);
                                new ALambdaS199S1100000_23(str2, th, 9);
                            }
                        }
                    } else {
                        AFLambdaS321S0000000_23.get$arr$(779);
                        for (String str3 : c974000bLP.splitToListBy(c974000bLP.getValue(), ',')) {
                            try {
                                if (TextUtils.equals(str3, "_LOAD_PLAYER_LIB_")) {
                                    ISimPlayerService.Companion.get().preloadPlayerLib();
                                } else if (!C974000bLP.LIZIZ.containsKey(str3)) {
                                    new ALambdaS118S1000000_23(str3, 2);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str3);
                                    new ALambdaS118S1000000_23(str3, 3);
                                }
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pl.ab.pla34", "trpreconlib1", "java/lang/Throwable", ProfileManager.VERSION);
                                new ALambdaS199S1100000_23(str3, th2, 8);
                            }
                        }
                    }
                    C974000bLP.LIZJ = -1L;
                }
            });
        }
    }
}
