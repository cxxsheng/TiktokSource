package X;

import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.express.ExprRunner;
import com.bytedance.express.cache.CacheManager;
import com.bytedance.express.func.FunctionManager;
import com.bytedance.express.util.ThreadTimeUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.model.RuleModel;
import com.bytedance.ruler.utils.ALogWrapper;
import com.bytedance.ruler.utils.AppLogWrapper;
import com.bytedance.ruler.utils.AsyncExecutorKt;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C721202kx {
    public static C722602lB LIZIZ;
    public static ExprRunner LIZJ;
    public static int LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static InterfaceC715702k4 LJI;
    public static boolean LJII;
    public static final AppLogWrapper LJIIIIZZ;
    public static final ALogWrapper LJIIIZ;
    public static InterfaceC719002kb LJIIJ;
    public static final C721602l1 LJIIJJI;
    public static boolean LJIIL;
    public static boolean LJIILIIL;
    public static String LJIILJJIL;
    public static boolean LJIILL;
    public static boolean LJIILLIIL;
    public static boolean LJIIZILJ;
    public static boolean LJIJ;
    public static boolean LJIJI;
    public static boolean LJIJJ;
    public static final HashMap<String, C722002l5> LJIJJLI;
    public static boolean LJIL;
    public static int LJJ;
    public static long LJJI;
    public static long LJJIFFI;
    public static long LJJII;
    public static long LJJIII;
    public static final C721202kx LJJIIJ = new C721202kx();
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    @JvmStatic
    public static final boolean LJI() {
        return LIZ.get();
    }

    @JvmStatic
    public static final InterfaceC721902l4 LIZJ() {
        C722602lB c722602lB = LIZIZ;
        if (c722602lB != null) {
            return c722602lB.LIZIZ;
        }
        return null;
    }

    @JvmStatic
    public static final ExprRunner LIZIZ() {
        if (LIZJ == null) {
            int i = LIZLLL;
            FunctionManager functionManager = FunctionManager.LIZIZ;
            LIZJ = new ExprRunner(i, FunctionManager.LIZIZ);
        }
        ExprRunner exprRunner = LIZJ;
        if (exprRunner == null) {
            Intrinsics.throwNpe();
        }
        return exprRunner;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.02l1] */
    static {
        new JsonObject();
        LIZLLL = 100;
        LJIIIIZZ = new AppLogWrapper();
        LJIIIZ = new ALogWrapper();
        LJIIJJI = new InterfaceC721902l4() { // from class: X.02l1
            @Override // X.InterfaceC721902l4
            public final void d(String str, String str2) {
            }

            @Override // X.InterfaceC721902l4
            public final void e(String str, String str2, Throwable th) {
            }

            @Override // X.InterfaceC721902l4
            public final void i(String str, String str2) {
            }

            @Override // X.InterfaceC721902l4
            public final void v(String str, String str2) {
            }

            @Override // X.InterfaceC721902l4
            public final void w(String str, String str2, Throwable th) {
            }
        };
        LJIIL = true;
        LJIILIIL = true;
        LJIILLIIL = true;
        LJIJJLI = new HashMap<>();
    }

    @JvmStatic
    public static final void LJFF() {
        if (LJ && LJI == null) {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ruler.debug.DebugToolImpl").newInstance();
                if (objNewInstance != null) {
                    InterfaceC715702k4 interfaceC715702k4 = (InterfaceC715702k4) objNewInstance;
                    LJI = interfaceC715702k4;
                    interfaceC715702k4.init();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ruler.utils.IDebugTool");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.rul3.RulerSDK", "initDebugTool", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @JvmStatic
    public static final void LJII() throws JSONException {
        String str;
        InterfaceC721802l3 interfaceC721802l3;
        LJJIFFI = System.nanoTime();
        LJJIII = ThreadTimeUtil.currentThreadTimeMicro();
        if (LJIILLIIL) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cpu_time", LJJIII - LJJII);
            jSONObject.put("time", (LJJIFFI - LJJI) / 1000);
            JSONObject jSONObject2 = new JSONObject();
            if (LJIILL) {
                str = "use_il";
            } else {
                str = "ordinary";
            }
            jSONObject2.put("ab_tag", str);
            C722602lB c722602lB = LIZIZ;
            if (c722602lB != null && (interfaceC721802l3 = c722602lB.LJIIIIZZ) != null) {
                interfaceC721802l3.monitorEvent("ruler_init_time_cost", jSONObject2, null, jSONObject);
            }
        }
    }

    @JvmStatic
    public static final void LIZ(Func func) {
        ExprRunner exprRunnerLIZIZ = LIZIZ();
        if (exprRunnerLIZIZ != null) {
            exprRunnerLIZIZ.addFunction(func);
        }
    }

    @JvmStatic
    public static final C722002l5 LIZLLL(String str) {
        C722002l5 c722002l5 = LJIJJLI.get(str);
        if (c722002l5 == null) {
            return C722002l5.LJ;
        }
        return c722002l5;
    }

    @JvmStatic
    public static final void LJIIJJI(String str) {
        LJIILJJIL = str;
        ExprRunner exprRunnerLIZIZ = LIZIZ();
        if (exprRunnerLIZIZ != null) {
            exprRunnerLIZIZ.LIZLLL = str;
        }
    }

    public static void LJIIIIZZ(RuleModel ruleModel) {
        Boolean boolValueOf;
        String strLIZ = ruleModel.LIZ();
        if (strLIZ != null) {
            ExprRunner exprRunnerLIZIZ = LIZIZ();
            if (exprRunnerLIZIZ != null) {
                boolValueOf = Boolean.valueOf(exprRunnerLIZIZ.preExecute(strLIZ));
            } else {
                boolValueOf = null;
            }
            boolValueOf.booleanValue();
        }
    }

    public static List LJIIIZ(RuleModel ruleModel) {
        ExprRunner exprRunnerLIZIZ = LIZIZ();
        if (exprRunnerLIZIZ != null) {
            String strLIZ = ruleModel.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            return exprRunnerLIZIZ.LJ(strLIZ);
        }
        return null;
    }

    @JvmStatic
    public static final void LJIIJ(C025X<?> c025x) {
        HashMap<String, C025X<?>> map = C5727025a.LIZ;
        synchronized (map) {
            map.put(c025x.name(), c025x);
        }
    }

    @JvmStatic
    public static final void LJIILIIL(JsonObject jsonObject) {
        try {
            C722602lB c722602lB = LIZIZ;
            if (c722602lB != null) {
                c722602lB.LJIILIIL = jsonObject;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rul3.RulerSDK", "setSampleRate", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final synchronized void LJIILJJIL(int i) {
        if (LIZLLL != i) {
            LIZLLL = i;
            ExprRunner exprRunnerLIZIZ = LIZIZ();
            if (exprRunnerLIZIZ != null) {
                CacheManager cacheManager = exprRunnerLIZIZ.LIZ.LIZJ;
                if (i == 0) {
                    cacheManager.LIZ = null;
                } else {
                    LruCache<String, List<InterfaceC719102kc>> lruCache = cacheManager.LIZ;
                    if (lruCache == null) {
                        cacheManager.LIZ = new LruCache<>(i);
                    } else {
                        lruCache.resize(i);
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final synchronized void LJ(C722602lB c722602lB) {
        LIZIZ = c722602lB;
        LIZLLL = c722602lB.LJ;
        LJ = c722602lB.LJFF;
        LJFF = c722602lB.LJI;
        LJII = c722602lB.LJII;
        LJIIJ = c722602lB.LIZJ;
        AppLogWrapper appLogWrapper = LJIIIIZZ;
        appLogWrapper.LIZ = c722602lB.LIZLLL;
        appLogWrapper.LIZIZ = c722602lB.LJIIIZ;
        ALogWrapper aLogWrapper = LJIIIZ;
        aLogWrapper.getClass();
        aLogWrapper.LIZ = c722602lB.LJIILJJIL;
        LJIIJJI.getClass();
        LJIILL = c722602lB.LJIILL;
        LJIJ = c722602lB.LJIILLIIL;
        LJIJI = c722602lB.LJIIZILJ;
        LIZ.set(true);
        C718702kY c718702kY = ExprRunner.LJFF;
        InterfaceC720802kt interfaceC720802kt = new InterfaceC720802kt() { // from class: X.02kz
            @Override // X.InterfaceC720802kt
            public final void LIZJ(Function1<? super C720902ku, Unit> function1) {
                AppLogWrapper appLogWrapper2 = C721202kx.LJIIIIZZ;
                if (appLogWrapper2 != null) {
                    appLogWrapper2.LIZ("expr", function1);
                }
            }

            @Override // X.InterfaceC720802kt
            public final void LIZ(final Function0<Unit> function0) {
                if (Intrinsics.areEqual(AsyncExecutorKt.LIZIZ.get(), Boolean.TRUE)) {
                    AsyncExecutorKt.LIZ(new Function0<Unit>() { // from class: com.bytedance.ruler.utils.AsyncExecutorKt$runInBackground$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            function0.invoke();
                            return Unit.INSTANCE;
                        }
                    });
                } else {
                    TransmitHandler transmitHandler = C0HJB.LIZ;
                    C0HJB.LIZ(0L, new Function0<Unit>() { // from class: com.bytedance.ruler.utils.AsyncExecutorKt$runInBackground$2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            function0.invoke();
                            return Unit.INSTANCE;
                        }
                    });
                }
            }

            @Override // X.InterfaceC720802kt
            public final void LIZIZ(int i, Function1<? super C721002kv, Unit> function1) {
                ALogWrapper aLogWrapper2 = C721202kx.LJIIIZ;
                if (aLogWrapper2 != null) {
                    aLogWrapper2.LIZ(i, function1);
                }
            }
        };
        c718702kY.getClass();
        ExprRunner.LJ = interfaceC720802kt;
        LJFF();
    }

    @JvmStatic
    public static final void LJIIL(String str, InterfaceC715802k5 interfaceC715802k5) {
        C721502l0.LIZ = true;
        C721502l0.LIZJ.put(str, interfaceC715802k5);
        C721502l0.LIZIZ = interfaceC715802k5.getSignature();
        interfaceC715802k5.LIZ();
    }
}
