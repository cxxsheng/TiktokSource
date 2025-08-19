package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0kUb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325660kUb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearCurrentDownloadUrl ");
        sb.append(pkg);
        CrashlyticsWrapper.log("VideoCutDownloadKeeper", StringBuilderCache.release(sb));
        C1331430kdu.LJI("video_cut_download_url_repo", LJFF(pkg), "");
    }

    public static String LJ(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        String strLIZJ = C1331430kdu.LIZJ("video_cut_download_url_repo", LJFF(pkg));
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "get(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentDownloadUrl pkg:");
        sb.append(pkg);
        sb.append(" downloadUrl: ");
        sb.append(strLIZJ);
        CrashlyticsWrapper.log("VideoCutDownloadKeeper", StringBuilderCache.release(sb));
        return strLIZJ;
    }

    public static String LJFF(String str) {
        if (Intrinsics.areEqual(str, "com.lemon.lv")) {
            return "key_video_cut_download_url";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_");
        sb.append(StringsKt__StringsJVMKt.replace$default(str, ".", "_", false, 4, (Object) null));
        sb.append("_download_url");
        return StringBuilderCache.release(sb);
    }

    public static boolean LJI(String pkgName) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        if (!Intrinsics.areEqual(pkgName, "com.lemon.lv") && !Intrinsics.areEqual(pkgName, "com.bytedance.dreamina") && !Intrinsics.areEqual(pkgName, "com.xt.retouch")) {
            return false;
        }
        return true;
    }

    public static DownloadInfo LIZLLL(Context context, String pkg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Integer numLIZJ = LIZJ(context, pkg);
        if (numLIZJ != null) {
            return Downloader.getInstance(context).getDownloadInfo(numLIZJ.intValue());
        }
        return null;
    }

    public static Integer LIZJ(Context context, String pkg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        String strLJ = LJ(pkg);
        if (strLJ.length() > 0) {
            Downloader downloader = Downloader.getInstance(context);
            String strLIZ = C19579811cH.LIZ(context);
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getSavePath(...)");
            return Integer.valueOf(downloader.getDownloadId(strLJ, strLIZ));
        }
        return null;
    }

    public static void LJII(String url, String pkg) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCurrentDownloadUrl pkg:");
        sb.append(pkg);
        sb.append(" url: ");
        sb.append(url);
        CrashlyticsWrapper.log("VideoCutDownloadKeeper", StringBuilderCache.release(sb));
        C1331430kdu.LJI("video_cut_download_url_repo", LJFF(pkg), url);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask r2, java.lang.String r3) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "pkg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r1 = r3.hashCode()
            r0 = -1567553486(0xffffffffa2910832, float:-3.9311006E-18)
            if (r1 == r0) goto L3f
            r0 = 1756130951(0x68ac6e87, float:6.514287E24)
            if (r1 == r0) goto L34
            r0 = 1896796521(0x710ed169, float:7.072005E29)
            if (r1 != r0) goto L4a
            java.lang.String r0 = "com.bytedance.dreamina"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L4a
            java.lang.String r1 = "994422530"
        L27:
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L33
            java.lang.String r0 = "vega"
            r2.LJJIZ = r0
            r2.LJJJ = r1
        L33:
            return
        L34:
            java.lang.String r0 = "com.xt.retouch"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L4a
            java.lang.String r1 = "64067330"
            goto L27
        L3f:
            java.lang.String r0 = "com.lemon.lv"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L4a
            java.lang.String r1 = "1023913986"
            goto L27
        L4a:
            java.lang.String r1 = ""
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1325660kUb.LIZ(com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask, java.lang.String):void");
    }
}
