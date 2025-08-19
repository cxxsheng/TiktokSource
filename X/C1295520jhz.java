package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0jhz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295520jhz {
    public static final C1295520jhz LIZ = new C1295520jhz();

    public static Map LIZ(Map map) {
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                LIZ.getClass();
                linkedHashMap.put(key, LJ(entry));
            }
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static LinkedHashMap LIZIZ(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                C1295520jhz c1295520jhz = LIZ;
                Object value = entry.getValue();
                c1295520jhz.getClass();
                String strLJ = LJ(value);
                if (strLJ.length() > 0) {
                    linkedHashMap.put(entry.getKey(), strLJ);
                }
            }
        }
        return linkedHashMap;
    }

    public static String LJ(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof Map) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject((Map) obj));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(data).toString()");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        if (obj instanceof List) {
            String string = new JSONArray((Collection) obj).toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONArray(data).toString()");
            return string;
        }
        return obj.toString();
    }

    public static boolean LIZJ(final int i, final C08DI c08di, final Integer num, final String str, final Throwable th) {
        if (th == null && TextUtils.isEmpty(str)) {
            return false;
        }
        if ((str == null || str.length() <= 0) && (th == null || (str = th.getMessage()) == null)) {
            str = "";
        }
        ThreadUtils.LIZ().post(new Runnable() { // from class: X.08DD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C08DI c08di2 = c08di;
                Integer num2 = num;
                Throwable th2 = th;
                String str2 = str;
                int i2 = i;
                if (th2 == null) {
                    try {
                        th2 = new Throwable(str2);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.a.ann.se.n.XBridgeAPIRequestUtils$handleError$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th3));
                        return;
                    }
                }
                c08di2.LIZJ(i2, num2, th2);
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0141 A[Catch: all -> 0x0283, PHI: r1
      0x0141: PHI (r1v18 com.bytedance.retrofit2.Call<java.lang.String>) = (r1v33 com.bytedance.retrofit2.Call<java.lang.String>), (r1v38 com.bytedance.retrofit2.Call<java.lang.String>) binds: [B:26:0x013f, B:21:0x010e] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0283, blocks: (B:4:0x0097, B:13:0x00c8, B:27:0x0141, B:28:0x0148, B:30:0x014e, B:32:0x015c, B:34:0x0162, B:35:0x016a, B:36:0x016e, B:38:0x0178, B:39:0x017c, B:41:0x0182, B:44:0x0199, B:45:0x019f, B:14:0x00db, B:16:0x00e1, B:17:0x00f4, B:20:0x00fc, B:23:0x0112, B:25:0x012b), top: B:91:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0304  */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v56, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v66, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v19, types: [T, com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0ji2] */
    /* JADX WARN: Type inference failed for: r5v6, types: [T, com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v7, types: [T, com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v2, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.lang.String r23, java.util.LinkedHashMap r24, java.util.LinkedHashMap r25, java.util.Map r26, final X.C08DI r27, X.C1295570ji4 r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1295520jhz.LIZLLL(java.lang.String, java.util.LinkedHashMap, java.util.LinkedHashMap, java.util.Map, X.08DI, X.0ji4, boolean):void");
    }
}
