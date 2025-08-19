package X;

import com.GlobalProxyLancet;
import com.ss.android.tecommonenvinitializer.MultiMediaEnv;
import com.ss.android.tecommonenvinitializer.MultiMediaEnvContext;
import com.ss.android.tecommonenvinitializer.diagnosis.LibraryLoader$loadLibrary$1;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vxY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766450vxY {
    @JvmStatic
    public static final synchronized void LIZ(List libs) {
        Intrinsics.checkNotNullParameter(libs, "libs");
        C1766490vxc c1766490vxc = MultiMediaEnv.LIZ;
        if (MultiMediaEnv.LJFF == MultiMediaEnvContext.HostBuildType.INTERNAL && C1766490vxc.LIZIZ().LIZ) {
            C1757360vit.LIZ.LIZIZ(libs, LibraryLoader$loadLibrary$1.INSTANCE);
        } else {
            Iterator it = libs.iterator();
            while (it.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary((String) it.next());
            }
        }
    }
}
