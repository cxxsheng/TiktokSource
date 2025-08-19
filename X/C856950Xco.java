package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaBuilder;
import com.bytedance.oscar.logger.LLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856950Xco {
    public static Keva LIZ;
    public static boolean LIZIZ;

    public static void LIZ(Context context) {
        if (!LIZIZ) {
            KevaBuilder.getInstance().setContext(context);
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("oscar", 1);
            Intrinsics.checkExpressionValueIsNotNull(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "Keva.getRepo(mKevaRepo, …tants.MODE_MULTI_PROCESS)");
            LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
            LIZIZ = true;
            LLog.LIZIZ("StoreManager", "StoreManager init success!", new Object[0]);
        }
    }
}
