package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MoE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583750MoE {
    public static Set<String> LIZ;

    public static final long LIZIZ() {
        InterfaceC589760Mxv iHybridHostAppInfo;
        Long lLJ;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostAppInfo = iHybridHostServiceObtainECHostService.getIHybridHostAppInfo()) != null && (lLJ = iHybridHostAppInfo.LJ()) != null) {
            return lLJ.longValue();
        }
        return -1L;
    }

    public static final SharedPreferences LIZLLL(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), name, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public static final String LIZJ(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        if (str == null || str.length() == 0) {
            str = "default";
        }
        sb.append(str);
        sb.append("_douyin_skin");
        return LJ(context, StringBuilderCache.release(sb));
    }

    public static final String LJ(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences sharedPreferencesLIZLLL = LIZLLL(context, "ec_mall_cache_storage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_mall_cache_storage.");
        sb.append(key);
        return LJIIIIZZ(context, sharedPreferencesLIZLLL, key, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String LIZ(Context context, String originKeyCache) {
        boolean z;
        IHybridHostABService hostAB;
        Object value;
        Intrinsics.checkNotNullParameter(context, "context");
        if (originKeyCache != null && originKeyCache.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            originKeyCache = "homepage_cache";
        }
        if (Intrinsics.areEqual(originKeyCache, "homepage_cache")) {
            Integer num = 1;
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("front_page_mall_cache_strategy", num)) != 0) {
                num = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("front_page_mall_cache_strategy");
            sb.append(", Value: ");
            sb.append(num);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
            if (num.intValue() == 1) {
                Intrinsics.checkNotNullParameter(originKeyCache, "originKeyCache");
                String strLJ = LJ(context, originKeyCache);
                if (strLJ == null) {
                    String strLJ2 = LJ(context, "xtab");
                    if (strLJ2 == null) {
                        return "";
                    }
                    return strLJ2;
                }
                return strLJ;
            }
        }
        String strLJ3 = LJ(context, originKeyCache);
        if (strLJ3 == null) {
            return "";
        }
        return strLJ3;
    }

    public static final void LJI(Context context, String key, String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences.Editor editorPutString = LIZLLL(context, "ec_mall_lynx_cache").edit().putString(key, value);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append("_create_time");
        editorPutString.putLong(StringBuilderCache.release(sb), LIZIZ()).apply();
    }

    public static final void LJII(Context context, String key, String result) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(result, "result");
        SharedPreferences.Editor editorPutString = LIZLLL(context, "ec_mall_cache_storage").edit().putString(key, result);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append("_create_time");
        editorPutString.putLong(StringBuilderCache.release(sb), LIZIZ()).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJIIIIZZ(android.content.Context r21, android.content.SharedPreferences r22, java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C583750MoE.LJIIIIZZ(android.content.Context, android.content.SharedPreferences, java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01fd A[PHI: r2
      0x01fd: PHI (r2v6 java.lang.String) = (r2v2 java.lang.String), (r2v8 java.lang.String) binds: [B:85:0x01ee, B:88:0x01fb] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(android.content.Context r15, kotlin.Pair<java.lang.String, com.bytedance.android.shopping.api.mall.model.HomePageDTO> r16, java.lang.String r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C583750MoE.LJFF(android.content.Context, kotlin.Pair, java.lang.String, boolean):void");
    }
}
