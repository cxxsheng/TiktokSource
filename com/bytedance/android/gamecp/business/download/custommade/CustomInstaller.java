package com.bytedance.android.gamecp.business.download.custommade;

import X.C11T5;
import X.C19545211Sd;
import X.C19547411Sz;
import X.C407060Fqv;
import X.C455180HmL;
import X.InterfaceC19549611Tv;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.custommade.bean.InstallFailReason;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CustomInstaller {
    public static C11T5 LIZLLL;
    public static final ConcurrentHashMap<String, Intent> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Object> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, LinkedList<Integer>> LIZJ = new ConcurrentHashMap<>();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(42));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(43));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(3));

    public static InterfaceC19549611Tv LIZIZ() {
        return (InterfaceC19549611Tv) LJFF.getValue();
    }

    public static boolean LIZJ() {
        Integer value = C407060Fqv.LIZ.getValue();
        if (value != null && value.intValue() == 3) {
            return true;
        }
        return false;
    }

    public static void LIZLLL(int i, C19545211Sd c19545211Sd) {
        try {
            Map<String, String> mapLIZJ = C19547411Sz.LIZJ(c19545211Sd);
            mapLIZJ.putAll(C19547411Sz.LIZIZ(c19545211Sd));
            mapLIZJ.put("error_code", String.valueOf(i));
            if (C455180HmL.LIZIZ == null) {
                C455180HmL.LIZIZ("");
            }
            mapLIZJ.put("game_rom_ver", C455180HmL.LIZIZ);
            HostProxy.getHostService().getLogService().logV3("game_install_custom_check_error", mapLIZJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.cus.cus15", "oecusins2cher", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJ(InstallFailReason failReason, String str) {
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        if (!TextUtils.isEmpty(str)) {
            ConcurrentHashMap<String, LinkedList<Integer>> concurrentHashMap = LIZJ;
            Intrinsics.checkNotNull(str);
            LinkedList<Integer> linkedList = concurrentHashMap.get(str);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
                concurrentHashMap.put(str, linkedList);
            }
            linkedList.offer(Integer.valueOf(failReason.failureCode));
        }
    }

    public static void LIZ(Context context, int i, boolean z, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear sessionId");
        sb.append(i);
        sb.append(", isClearCurSession:");
        sb.append(z);
        sb.append(" pkgName:");
        sb.append(str);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        LIZIZ().LJII(null);
        if (!LIZJ() || LIZLLL == null) {
            if (str == null) {
                str = "";
            }
            LIZ.remove(str);
            LIZIZ().LJ(i, context, z);
        }
    }
}
