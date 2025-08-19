package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19522011Jf {
    public static final C19522011Jf LIZ = new C19522011Jf();
    public static int LIZIZ = -1;

    public static int LIZ() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        String strLJFF = C0IJF.LJIIL().LJFF(applicationContext, "cj_host_release_build_version");
        String releaseBuild = appContextManager.getReleaseBuild();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBootType ");
        sb.append("cj_host_release_build_version");
        sb.append(", lastVersion=");
        sb.append(strLJFF);
        sb.append(", buildVersion=");
        sb.append(releaseBuild);
        CJHelper.LIZJ().i("CJAppInfoUtils", StringBuilderCache.release(sb));
        C0IJF c0ijfLJIIL = C0IJF.LJIIL();
        Intrinsics.checkNotNull(strLJFF);
        if (strLJFF.length() == 0) {
            c0ijfLJIIL.LJIIJJI(applicationContext, "cj_host_release_build_version", releaseBuild);
            return 3;
        }
        if (Intrinsics.areEqual(strLJFF, releaseBuild)) {
            return 1;
        }
        c0ijfLJIIL.LJIIJJI(applicationContext, "cj_host_release_build_version", releaseBuild);
        return 2;
    }
}
