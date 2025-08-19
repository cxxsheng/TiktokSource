package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.librarian.Librarian;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560530qbQ {
    public static final C1560530qbQ LIZ = new C1560530qbQ();

    public static void LIZ(String str) {
        Context context;
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        GeckoGlobalConfig globalConfig = geckoGlobalManagerInst.getGlobalConfig();
        if (globalConfig != null && (context = globalConfig.getContext()) != null) {
            Librarian.LJFF(str, true, context);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
        }
    }
}
