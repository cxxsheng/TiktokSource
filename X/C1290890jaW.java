package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.local_test.services.homepage.IHomepageDebugService;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jaW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290890jaW {
    public static final HashSet<String> LIZ = new HashSet<>();

    public static String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pizza_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZ(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        long j = C1290860jaT.LJI().getLong(C1290860jaT.LJ(domain), -1L);
        if (j != C1290860jaT.LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("localBuildTime ");
            sb.append(j);
            sb.append(" != buildTime ");
            sb.append(C1290860jaT.LIZLLL());
            StringBuilderCache.release(sb);
            return false;
        }
        return C1290860jaT.LJI().contains(C1290860jaT.LJFF(domain));
    }

    public static C1790350wa6 LIZJ(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        String strLIZIZ = LIZIZ(domain);
        Keva kevaLJI = C1290860jaT.LJI();
        long j = kevaLJI.getLong(C1290860jaT.LJ(strLIZIZ), -1L);
        Object objLIZJ = null;
        if (j != C1290860jaT.LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("localBuildTime ");
            sb.append(j);
            sb.append(" != buildTime ");
            sb.append(C1290860jaT.LIZLLL());
            StringBuilderCache.release(sb);
        } else {
            byte[] bytes = kevaLJI.getBytes(C1290860jaT.LJFF(strLIZIZ), null);
            if (bytes != null) {
                if (C1290860jaT.LJI == null) {
                    synchronized (C1290860jaT.class) {
                        if (C1290860jaT.LJI == null) {
                            C1290860jaT.LJI = new Gson();
                        }
                    }
                }
                objLIZJ = C1290860jaT.LIZJ(C1290860jaT.LJI, bytes);
            }
        }
        return (C1790350wa6) objLIZJ;
    }

    public static void LIZLLL(String domain, String str, String hash, boolean z) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(hash, "hash");
        if (!TextUtils.isEmpty(str)) {
            HashSet<String> hashSet = LIZ;
            synchronized (hashSet) {
                if (z) {
                    hashSet.add(domain);
                } else if (!hashSet.contains(domain)) {
                }
                C1290880jaV.LIZ(C1790350wa6.class, LIZIZ(domain), str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("存储超速Gson数据 hash = ");
                sb.append(hash);
                String text = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(text, "text");
                IHomepageDebugService homepageDebugService = ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getHomepageDebugService();
                if (homepageDebugService != null) {
                    if (homepageDebugService.isPizzaMigrateDataToastSwitch()) {
                    }
                }
            }
        }
    }
}
