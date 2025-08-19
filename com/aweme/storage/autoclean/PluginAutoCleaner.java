package com.aweme.storage.autoclean;

import X.C0WG0;
import X.C21320018Ot;
import com.aweme.storage.experiments.PluginAutoCleanConfig;
import com.aweme.storage.experiments.PluginAutoCleanExp;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class PluginAutoCleaner {
    public static final PluginAutoCleaner LIZ = new PluginAutoCleaner();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static List<String> LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Map<String, List<String>> LJI;
    public static final Map<String, C0WG0> LJII;
    public static volatile boolean LJIIIIZZ;
    public static volatile boolean LJIIIZ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS342S0000000_44.get$arr$(6));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS342S0000000_44.get$arr$(3));
        LIZLLL = new ArrayList();
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(4));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(5));
        LJI = new LinkedHashMap();
        LJII = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void LIZIZ() {
        Object obj;
        Boolean boolValueOf;
        boolean z;
        boolean z2;
        if (!PluginAutoCleanExp.LIZIZ()) {
            return;
        }
        C21320018Ot.LIZ("初始化过期插件======================================");
        Map<String, ?> all = ((Keva) LIZIZ.getValue()).getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<String> allPluginPackageNames = ((IPluginService) LJ.getValue()).getAllPluginPackageNames();
        boolean z3 = true;
        if (allPluginPackageNames != null && !allPluginPackageNames.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : allPluginPackageNames) {
                String str = (String) obj2;
                Map<String, List<String>> map = LJI;
                com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService iPluginService = (com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService) LJFF.getValue();
                Intrinsics.checkNotNull(str);
                List<String> listLJI = iPluginService.LJI(str);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : listLJI) {
                    if (!Intrinsics.areEqual(str, (String) obj3)) {
                        arrayList2.add(obj3);
                    }
                }
                map.put(str, arrayList2);
                Object obj4 = all.get(str);
                if (!(obj4 instanceof Long)) {
                    Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                    String strLIZ = LIZ(lValueOf.longValue());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("首次初始化插件，上次的触发时间: ");
                    sb.append(strLIZ);
                    C21320018Ot.LIZ(StringBuilderCache.release(sb));
                    ((Keva) LIZIZ.getValue()).storeLong(str, jCurrentTimeMillis);
                    obj = lValueOf;
                } else {
                    String strLIZ2 = LIZ(((Number) obj4).longValue());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("插件");
                    sb2.append(str);
                    sb2.append("上次的触发时间: ");
                    sb2.append(strLIZ2);
                    C21320018Ot.LIZ(StringBuilderCache.release(sb2));
                    obj = obj4;
                }
                PluginAutoCleanConfig pluginAutoCleanConfigLIZ = PluginAutoCleanExp.LIZ();
                boolean zIsInternalPlugin = ((IPluginService) LJ.getValue()).isInternalPlugin(str);
                if (zIsInternalPlugin) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("内置插件：");
                    sb3.append(str);
                    sb3.append(" 不做清理");
                    C21320018Ot.LIZ(StringBuilderCache.release(sb3));
                }
                ArrayList<String> cleanWhiteList = pluginAutoCleanConfigLIZ.getCleanWhiteList();
                if (cleanWhiteList != null) {
                    boolValueOf = Boolean.valueOf(cleanWhiteList.contains(str));
                } else {
                    boolValueOf = null;
                }
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(boolValueOf, bool)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("白名单插件：");
                    sb4.append(str);
                    sb4.append(" 不做清理");
                    C21320018Ot.LIZ(StringBuilderCache.release(sb4));
                }
                long jLongValue = jCurrentTimeMillis - ((Number) obj).longValue();
                if (jLongValue > pluginAutoCleanConfigLIZ.getExpireTime() * 86400000) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zLIZJ = LIZJ(str);
                if (!zIsInternalPlugin && !Intrinsics.areEqual(boolValueOf, bool) && z && !zLIZJ) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((Keva) LIZJ.getValue()).storeBoolean(str, z2);
                Map<String, C0WG0> map2 = LJII;
                final String strLIZ3 = LIZ(((Number) obj).longValue());
                final String strLIZ4 = LIZ(jCurrentTimeMillis);
                map2.put(str, new Object(strLIZ3, strLIZ4) { // from class: X.0WG0

                    @SerializedName("last_trigger_time")
                    public final String LIZ;

                    @SerializedName("cur_sys_time")
                    public final String LIZIZ;

                    public final Object[] LIZ() {
                        return new Object[]{this.LIZ, this.LIZIZ};
                    }

                    public final boolean equals(Object obj5) {
                        if (this == obj5) {
                            return true;
                        }
                        if (obj5 instanceof C0WG0) {
                            return CheckNpe.checkEqual(((C0WG0) obj5).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("PluginExtraInfo:%s,%s", LIZ());
                    }

                    {
                        Intrinsics.checkNotNullParameter(strLIZ3, "lastTriggerTime");
                        Intrinsics.checkNotNullParameter(strLIZ4, "curSysTime");
                        this.LIZ = strLIZ3;
                        this.LIZIZ = strLIZ4;
                    }
                });
                if (z2) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("过期插件：");
                    sb5.append(str);
                    sb5.append(" 距离上次触发时间间隔：");
                    sb5.append((jLongValue * 1.0f) / 86400000);
                    sb5.append(" 天");
                    C21320018Ot.LIZ(StringBuilderCache.release(sb5));
                    arrayList.add(obj2);
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("正常插件：");
                    sb6.append(str);
                    sb6.append(" 距离上次触发时间间隔：");
                    sb6.append((jLongValue * 1.0f) / 86400000);
                    sb6.append(" 天");
                    C21320018Ot.LIZ(StringBuilderCache.release(sb6));
                }
                z3 = true;
            }
            LIZLLL = arrayList;
            LJIIIZ = z3;
        }
    }

    public static String LIZ(long j) {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static boolean LIZJ(String str) {
        boolean z = false;
        if (!PluginAutoCleanExp.LIZ().getEnableDepPluginProtect()) {
            return false;
        }
        for (Map.Entry entry : ((LinkedHashMap) LJI).entrySet()) {
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (!((ArrayList) LIZLLL).contains(str2) && list.contains(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("正常插件 ");
                sb.append(str2);
                sb.append(" 依赖的插件：");
                sb.append(str);
                sb.append(" 清理保护");
                C21320018Ot.LIZ(StringBuilderCache.release(sb));
                z = true;
            }
        }
        return z;
    }
}
