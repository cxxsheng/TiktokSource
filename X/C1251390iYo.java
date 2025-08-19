package X;

import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0iYo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251390iYo {
    public Map<String, ? extends List<C1522310pbm>> LIZ;
    public final LruCache<String, C1522330pbo> LIZIZ;

    public static String LIZ(String str) {
        String[] strArr;
        int length;
        if (str == null || (length = (strArr = (String[]) new Regex("[.]").split(str, 0).toArray(new String[0])).length) < 2) {
            return null;
        }
        if (length == 2) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strArr[length - 2]);
        sb.append('.');
        sb.append(strArr[length - 1]);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ(String str, String str2) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2).matcher(str).find();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.aut.ent1.per32", "ispat1mat", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public C1251390iYo(String namespace, int i, Map<String, ? extends List<C1522310pbm>> configMap) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        this.LIZ = MapsKt__MapsKt.emptyMap();
        this.LIZIZ = new LruCache<>(i <= 0 ? 32 : i);
        this.LIZ = configMap;
    }
}
