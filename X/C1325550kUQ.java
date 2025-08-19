package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.appdownload.impl.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kUQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325550kUQ {
    public static String LIZ;
    public static HashMap<String, String> LJII;
    public static final Map<String, Boolean> LIZIZ = new LinkedHashMap();
    public static final Map<String, Boolean> LIZJ = new LinkedHashMap();
    public static final Map<String, Boolean> LIZLLL = new LinkedHashMap();
    public static final Map<String, Boolean> LJ = new LinkedHashMap();
    public static final Map<String, Function0<Unit>> LJFF = new LinkedHashMap();
    public static final Map<String, Boolean> LJI = new LinkedHashMap();
    public static final C1325520kUN LJIIIIZZ = new C1325520kUN();

    public static void LIZ(Context context, String pkgName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        LIZ = pkgName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelDownload: ");
        sb.append(pkgName);
        CrashlyticsWrapper.log("VegaDownloadManager", StringBuilderCache.release(sb));
        Integer numLIZJ = C1325660kUb.LIZJ(context, pkgName);
        if (numLIZJ != null) {
            Downloader.getInstance(context).cancel(numLIZJ.intValue());
            C1325660kUb.LIZIZ(pkgName);
            LJI.put(pkgName, Boolean.FALSE);
        }
    }

    public static void LIZIZ(String str, String str2, String str3, String str4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startDownload, url: ");
        sb.append(str);
        sb.append(", name: ");
        sb.append(str2);
        sb.append(", pkgName: ");
        sb.append(str3);
        sb.append(", savePath: ");
        sb.append(str4);
        CrashlyticsWrapper.log("VegaDownloadManager", StringBuilderCache.release(sb));
        C1325660kUb.LJII(str, str3);
        AbstractC19578111c0 abstractC19578111c0With = AppDownloadServiceDelegate.LJIIL().with(str);
        C1325520kUN c1325520kUN = LJIIIIZZ;
        abstractC19578111c0With.LJJJJI = c1325520kUN;
        abstractC19578111c0With.LIZJ = str2;
        abstractC19578111c0With.LJIIZILJ = str3;
        abstractC19578111c0With.LJJJJL = false;
        abstractC19578111c0With.LJIILJJIL = true;
        abstractC19578111c0With.LJFF = str4;
        abstractC19578111c0With.LJIILL = "application/vnd.android.package-archive";
        abstractC19578111c0With.autoRemoveListener(true);
        abstractC19578111c0With.retryCount(3);
        abstractC19578111c0With.mainThreadListener(c1325520kUN);
        C1325660kUb.LIZ(abstractC19578111c0With, str3);
        abstractC19578111c0With.download();
        LJI.put(str3, Boolean.TRUE);
    }
}
