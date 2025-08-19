package com.bytedance.android.ec.core.imagex.transform;

import X.C1886380z4z;
import X.C326430CkA;
import X.C336010Czc;
import android.net.Uri;
import android.util.LruCache;
import com.bytedance.android.ec.core.imagex.ImageSettings;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class ImageUrlTransformer {
    public static final ImageUrlTransformer INSTANCE = new ImageUrlTransformer();
    public static final LruCache<String, List<String>> LIZ = new LruCache<>(512);
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final C336010Czc LIZJ;

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Czc] */
    static {
        ImageSettings.INSTANCE.getClass();
        final int iIntValue = ((Number) ImageSettings.LIZLLL.getValue()).intValue();
        LIZJ = new LruCache<String, List<? extends String>>(iIntValue) { // from class: X.0Czc
            @Override // android.util.LruCache
            public final int sizeOf(String str, List<? extends String> list) {
                int size;
                List<? extends String> list2 = list;
                if (list2 != null) {
                    size = list2.size();
                } else {
                    size = 1;
                }
                return RangesKt___RangesKt.coerceAtLeast(size, 1);
            }
        };
    }

    public static boolean LIZLLL(String origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (StringsKt__StringsKt.isBlank(origin)) {
            return false;
        }
        if ((!StringsKt__StringsJVMKt.startsWith(origin, "http://", true) && !StringsKt__StringsJVMKt.startsWith(origin, "https://", true)) || StringsKt__StringsKt.contains$default((CharSequence) origin, (CharSequence) "-sign", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) origin, (CharSequence) "-private", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) origin, (CharSequence) "disable_ecom_template=1", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public final String map2TransformedInCache(String origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (StringsKt__StringsKt.isBlank(origin)) {
            return origin;
        }
        String str = null;
        List<String> list = LIZ.get(LJ(origin, null, null));
        if (list == null || list.isEmpty()) {
            return origin;
        }
        String str2 = list.get(0);
        if (!StringsKt__StringsKt.isBlank(str2)) {
            str = str2;
        }
        String str3 = str;
        if (str3 != null) {
            return str3;
        }
        return origin;
    }

    public static List LIZIZ(List list, C1886380z4z c1886380z4z) {
        ImageSettings.INSTANCE.getClass();
        if (((Boolean) ImageSettings.LJI.getValue()).booleanValue() && !list.isEmpty() && c1886380z4z != null) {
            String str = (String) list.get(0);
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            INSTANCE.getClass();
            mutableList.set(0, LIZ(str, c1886380z4z));
            return mutableList;
        }
        return list;
    }

    public static String LIZ(String str, C1886380z4z c1886380z4z) {
        Object objCreateFailure;
        ImageSettings.INSTANCE.getClass();
        if (((Boolean) ImageSettings.LJI.getValue()).booleanValue() && c1886380z4z != null && StringsKt__StringsJVMKt.startsWith(str, "http", true) && StringsKt__StringsJVMKt.startsWith(str, "https", true)) {
            try {
                ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                Pair[] pairArr = new Pair[2];
                String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(c1886380z4z.LIZ);
                String str2 = "unknown";
                if (strTakeIfNotEmpty == null) {
                    strTakeIfNotEmpty = "unknown";
                }
                pairArr[0] = TuplesKt.to("ec_biz_tag", strTakeIfNotEmpty);
                String strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(c1886380z4z.LIZIZ);
                if (strTakeIfNotEmpty2 != null) {
                    str2 = strTakeIfNotEmpty2;
                }
                pairArr[1] = TuplesKt.to("ec_scene_tag", str2);
                objCreateFailure = eCUrlUtil.replaceOrAppendParameters(uri, MapsKt__MapsKt.mutableMapOf(pairArr)).toString();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.tra5.ImageUrlTransformer", "appendCallerContextInfoTo", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            String str3 = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str4 = (String) objCreateFailure;
            if (str4 != null) {
                if (!StringsKt__StringsKt.isBlank(str4)) {
                    str3 = str4;
                }
                if (str3 != null) {
                    return str3;
                }
            }
        }
        return str;
    }

    public static String LJ(String str, C326430CkA c326430CkA, String str2) {
        String strRelease;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (c326430CkA != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('_');
            sb2.append(c326430CkA.LIZ);
            sb2.append('x');
            sb2.append(c326430CkA.LIZIZ);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            String strRelease2 = "";
            sb3.append("");
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append('_');
                sb4.append(str2);
                strRelease2 = StringBuilderCache.release(sb4);
            }
            sb3.append(strRelease2);
            strRelease = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bf A[PHI: r4
      0x00bf: PHI (r4v1 java.util.List) = (r4v0 java.util.List), (r4v0 java.util.List), (r4v0 java.util.List), (r4v5 java.util.List), (r4v6 java.util.List) binds: [B:10:0x0045, B:12:0x004b, B:17:0x0068, B:23:0x0080, B:21:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJFF(java.lang.String r11, com.facebook.imagepipeline.common.ResizeOptions r12, X.C1886380z4z r13) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.transform.ImageUrlTransformer.LJFF(java.lang.String, com.facebook.imagepipeline.common.ResizeOptions, X.0z4z):java.util.List");
    }

    public static void LIZJ(String str, C326430CkA c326430CkA, String str2, List list) {
        LIZ.put(LJ(str, null, null), list);
        ImageSettings.INSTANCE.getClass();
        if (!((Boolean) ImageSettings.LIZJ.getValue()).booleanValue()) {
            return;
        }
        LIZJ.put(LJ(str, c326430CkA, str2), list);
    }
}
