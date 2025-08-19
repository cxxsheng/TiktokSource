package X;

import android.text.TextUtils;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.extend.DownloadCompletedListener;
import com.ss.android.socialbase.downloader.depend.IInstallAppHandler;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.11T2, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11T2 implements DownloadCompletedListener, IInstallAppHandler {
    public static final C11T2 LIZ = new C11T2();
    public static final Map<String, C19545211Sd> LIZIZ = new LinkedHashMap();
    public static final Map<String, JSONObject> LIZJ = new LinkedHashMap();
    public static final Map<String, C19545211Sd> LIZLLL = new LinkedHashMap();

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onInstalled(DownloadInfo downloadInfo, String str) {
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(C19545211Sd c19545211Sd) {
        String str;
        String str2;
        List listSplit$default;
        Object orNull;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markDownloadAction = ");
        if (c19545211Sd != null) {
            str = c19545211Sd.LJJJLL;
        } else {
            str = null;
        }
        sb.append(str);
        GameCPLogger.LIZ("InstallStatusChecker", StringBuilderCache.release(sb));
        if (c19545211Sd != null && (str2 = c19545211Sd.LJJJLL) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"?"}, false, 0, 6, (Object) null)) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0)) != null) {
            LIZLLL.put(orNull, c19545211Sd);
        }
    }

    public static JSONObject LIZ(String str) {
        boolean z;
        List listSplit$default;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            GameCPLogger.LIZIZ("InstallStatusChecker", "findDownloadInfoWidthFileName() filePath is Null or Empty, return null");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findDownloadInfoWidthFileName() filePath = ");
        sb.append(str);
        GameCPLogger.LIZIZ("InstallStatusChecker", StringBuilderCache.release(sb));
        if (!(!TextUtils.isEmpty(str)) || str == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null)) == null) {
            return null;
        }
        String str2 = (String) listSplit$default.get(listSplit$default.size() - 1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("findDownloadInfoWidthFileName() fileName = ");
        sb2.append(str2);
        GameCPLogger.LIZIZ("InstallStatusChecker", StringBuilderCache.release(sb2));
        return (JSONObject) ((LinkedHashMap) LIZJ).get(str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0286  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C11RP r20) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11T2.LIZJ(X.11RP):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0098, code lost:
    
        if (r3 == null) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0270 A[EXC_TOP_SPLITTER, PHI: r9 r10
      0x0270: PHI (r9v3 java.lang.String) = (r9v2 java.lang.String), (r9v12 java.lang.String) binds: [B:94:0x026b, B:96:0x026e] A[DONT_GENERATE, DONT_INLINE]
      0x0270: PHI (r10v4 java.lang.String) = (r10v3 java.lang.String), (r10v27 java.lang.String) binds: [B:94:0x026b, B:96:0x026e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x026d A[PHI: r10
      0x026d: PHI (r10v27 java.lang.String) = (r10v3 java.lang.String), (r10v28 java.lang.String) binds: [B:94:0x026b, B:92:0x0263] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.socialbase.downloader.depend.IInstallAppHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean installApp(final android.content.Intent r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1921
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11T2.installApp(android.content.Intent):boolean");
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFinished(DownloadInfo downloadInfo, String str) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        String url = downloadInfo.getUrl();
        String name = downloadInfo.getName();
        if (name == null) {
            name = "";
        }
        LIZLLL(url, name);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(String str, String name) {
        List listSplit$default;
        Object orNull;
        Object obj;
        Intrinsics.checkNotNullParameter(name, "name");
        if (str == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"?"}, false, 0, 6, (Object) null)) == null || (orNull = CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0)) == null || (obj = ((LinkedHashMap) LIZLLL).get(orNull)) == null) {
            return;
        }
        LIZIZ.put(name, obj);
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFailed(DownloadInfo downloadInfo, BaseException baseException, String str) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
    }
}
