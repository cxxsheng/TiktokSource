package X;

import X.C1250830iXu;
import X.C721202kx;
import X.C722202l7;
import X.C724102lQ;
import X.C724202lR;
import X.InterfaceC719002kb;
import X.InterfaceC724002lP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.strategy.StrategyCenter;
import com.bytedance.ruler.strategy.utils.EventCenter;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02l7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C722202l7 {
    public static final InterfaceC724002lP LIZIZ;
    public static final C722202l7 LIZJ = new C722202l7();
    public static final HashMap<String, C724202lR> LIZ = new HashMap<>();

    static {
        InterfaceC724002lP interfaceC724002lPLIZ;
        InterfaceC719002kb interfaceC719002kb = C721202kx.LJIIJ;
        if (interfaceC719002kb != null) {
            interfaceC724002lPLIZ = interfaceC719002kb.LIZ("source_rules_v416");
        } else {
            interfaceC724002lPLIZ = null;
        }
        LIZIZ = interfaceC724002lPLIZ;
    }

    public final C724202lR LIZ(String str) {
        HashMap<String, C724202lR> map = LIZ;
        C724202lR c724202lR = map.get(str);
        if (c724202lR == null) {
            c724202lR = new C724202lR(str);
            synchronized (this) {
                C724202lR c724202lR2 = map.get(str);
                if (c724202lR2 == null) {
                    map.put(str, c724202lR);
                } else {
                    c724202lR = c724202lR2;
                }
            }
        }
        return c724202lR;
    }

    public static void LIZIZ(final String str, String str2) {
        String string;
        final String strMd5Hex = DigestUtils.md5Hex(str2);
        InterfaceC724002lP interfaceC724002lP = LIZIZ;
        if (interfaceC724002lP != null) {
            string = interfaceC724002lP.getString(str);
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, strMd5Hex)) {
            EventCenter.LIZJ("com.bytedance.ruler.strategy.cache.StrategyCacheManager.sync", new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.cache.StrategyCacheManagerFactory$initCache$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    InterfaceC724002lP interfaceC724002lPLIZ;
                    Map<String, ?> all;
                    List<String> arrayList;
                    C724202lR c724202lRLIZ = C722202l7.LIZJ.LIZ(str);
                    InterfaceC719002kb interfaceC719002kb = C721202kx.LJIIJ;
                    if (interfaceC719002kb != null && (interfaceC724002lPLIZ = interfaceC719002kb.LIZ(c724202lRLIZ.LIZIZ)) != null && (all = interfaceC724002lPLIZ.getAll()) != null) {
                        for (Map.Entry<String, ?> entry : all.entrySet()) {
                            try {
                                Object value = entry.getValue();
                                if (value != null) {
                                    try {
                                        C724102lQ<String, List<String>> c724102lQ = c724202lRLIZ.LIZ;
                                        String key = entry.getKey();
                                        String string2 = value.toString();
                                        if (string2 == null || string2.length() <= 0 || (arrayList = StringsKt__StringsKt.split$default((CharSequence) string2, new String[]{", "}, false, 0, 6, (Object) null)) == null) {
                                            arrayList = new ArrayList<>();
                                        }
                                        Result.m1866constructorimpl(c724102lQ.put(key, arrayList));
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.rul3.str.ca.StrategyCacheManager", SyncSampleEntry.TYPE, "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                } else {
                                    value = null;
                                }
                                Result.m1866constructorimpl(value);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.rul3.str.ca.StrategyCacheManager", SyncSampleEntry.TYPE, "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            EventCenter.LIZJ("com.bytedance.ruler.strategy.cache.StrategyCacheManager.rebuild", new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.cache.StrategyCacheManagerFactory$initCache$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Map<String, ?> all;
                    InterfaceC724002lP interfaceC724002lPLIZ;
                    C722202l7 c722202l7 = C722202l7.LIZJ;
                    C724102lQ<String, List<String>> c724102lQ = c722202l7.LIZ(str).LIZ;
                    c724102lQ.LIZIZ = true;
                    c724102lQ.evictAll();
                    c724102lQ.LIZIZ = false;
                    C724202lR c724202lRLIZ = c722202l7.LIZ(str);
                    InterfaceC719002kb interfaceC719002kb = C721202kx.LJIIJ;
                    if (interfaceC719002kb != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c724202lRLIZ.LIZIZ);
                        sb.append("_data");
                        InterfaceC724002lP interfaceC724002lPLIZ2 = interfaceC719002kb.LIZ(StringBuilderCache.release(sb));
                        if (interfaceC724002lPLIZ2 != null && (all = interfaceC724002lPLIZ2.getAll()) != null) {
                            for (Map.Entry<String, ?> entry : all.entrySet()) {
                                try {
                                    Object value = entry.getValue();
                                    if (value != null) {
                                        try {
                                            Map mapLIZJ = C1250830iXu.LIZJ(String.valueOf(entry.getValue()));
                                            if (((HashMap) mapLIZJ).isEmpty()) {
                                                InterfaceC719002kb interfaceC719002kb2 = C721202kx.LJIIJ;
                                                if (interfaceC719002kb2 != null) {
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append(c724202lRLIZ.LIZIZ);
                                                    sb2.append("_data");
                                                    InterfaceC724002lP interfaceC724002lPLIZ3 = interfaceC719002kb2.LIZ(StringBuilderCache.release(sb2));
                                                    if (interfaceC724002lPLIZ3 != null) {
                                                        interfaceC724002lPLIZ3.remove(entry.getKey());
                                                    }
                                                }
                                                InterfaceC719002kb interfaceC719002kb3 = C721202kx.LJIIJ;
                                                if (interfaceC719002kb3 != null && (interfaceC724002lPLIZ = interfaceC719002kb3.LIZ(c724202lRLIZ.LIZIZ)) != null) {
                                                    interfaceC724002lPLIZ.remove(entry.getKey());
                                                    break;
                                                }
                                                break;
                                            }
                                            Result.m1866constructorimpl(StrategyCenter.LIZ(c724202lRLIZ.LIZIZ, true, mapLIZJ, MapsKt__MapsKt.emptyMap()));
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.rul3.str.ca.StrategyCacheManager", "rebuild", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } else {
                                        value = null;
                                    }
                                    Result.m1866constructorimpl(value);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.rul3.str.ca.StrategyCacheManager", "rebuild", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                                }
                            }
                        }
                    }
                    InterfaceC724002lP interfaceC724002lP2 = C722202l7.LIZIZ;
                    if (interfaceC724002lP2 != null) {
                        String str3 = str;
                        String rulesMd5 = strMd5Hex;
                        Intrinsics.checkExpressionValueIsNotNull(rulesMd5, "rulesMd5");
                        interfaceC724002lP2.putString(str3, rulesMd5);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
