package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0exQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1112890exQ {
    public static C1112880exP LIZ(int i) {
        HashMap<Integer, C1112880exP> map = C1112880exP.LIZIZ;
        C1112880exP c1112880exP = map.get(Integer.valueOf(i));
        if (c1112880exP == null) {
            C1112880exP c1112880exP2 = new C1112880exP();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ec_widget_install_info_");
            sb.append(i);
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
            Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
            c1112880exP2.LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
            map.put(Integer.valueOf(i), c1112880exP2);
            return c1112880exP2;
        }
        return c1112880exP;
    }
}
