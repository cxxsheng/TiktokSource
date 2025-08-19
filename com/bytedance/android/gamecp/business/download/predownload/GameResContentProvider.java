package com.bytedance.android.gamecp.business.download.predownload;

import X.C11PK;
import X.C11PP;
import X.C19535911Oo;
import X.C19536211Or;
import X.C19536311Os;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.order.preres.GResourceDownloadFinishInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class GameResContentProvider extends ContentProvider {
    public static final C11PP Companion = new Object() { // from class: X.11PP
    };
    public static final String[] GET_FILE_COLUMNS = {"fileName", "md5", "fileLength", "state", "currentLength", "fileUri"};

    public String com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider__getType$___twin___(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Uri com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public int com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    private final Cursor createSingleSupportResCursor() {
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"support"}, 1);
        matrixCursor.addRow(new Integer[]{1});
        return matrixCursor;
    }

    private final void tryRemoveResByFileName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intrinsics.checkNotNull(str);
        C19535911Oo.LIZJ(CollectionsKt__CollectionsKt.mutableListOf(str), true);
    }

    private final GResourceDownloadFinishInfo getDownloadedFileByFileName(String str) {
        if (str != null && str.length() != 0) {
            if (C11PK.LIZ()) {
                return C19535911Oo.LIZ(C19536211Or.LJIIJ().LJIIIIZZ(str));
            }
            GameCenterBase.LJIIIIZZ().getClass();
            return C19536311Os.LJIIIIZZ().LJI(str);
        }
        return null;
    }

    private final GResourceDownloadFinishInfo getDownloadedFileByMd5(String str) {
        if (str != null && str.length() != 0) {
            if (C11PK.LIZ()) {
                return C19535911Oo.LIZ(C19536211Or.LJIIJ().LJII(str));
            }
            GameCenterBase.LJIIIIZZ().getClass();
            return C19536311Os.LJIIIIZZ().LJFF(str);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0229 A[PHI: r16
      0x0229: PHI (r16v2 java.lang.String) = (r16v0 java.lang.String), (r16v3 java.lang.String) binds: [B:121:0x0227, B:119:0x0223] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.database.Cursor getDownloadedFile(android.net.Uri r24) {
        /*
            Method dump skipped, instructions count: 773
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.predownload.GameResContentProvider.getDownloadedFile(android.net.Uri):android.database.Cursor");
    }

    public static String com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(GameResContentProvider gameResContentProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, gameResContentProvider.getClass().getCanonicalName());
        return gameResContentProvider.com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider__getType$___twin___(uri);
    }

    public static Uri com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(GameResContentProvider gameResContentProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, gameResContentProvider.getClass().getCanonicalName());
        return gameResContentProvider.com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider__insert$___twin___(uri, contentValues);
    }

    public int com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        String queryParameter;
        List<String> queryParameters;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            queryParameter = uri.getQueryParameter("finished");
            queryParameters = uri.getQueryParameters("file");
            GameCPLogger.LIZ("GameResCP", "delete uri:" + uri + " isReadFinished:" + queryParameter + " deleteFiles:" + queryParameters + " callingPackage:" + getCallingPackage());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.pre82.gam83", "com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider__delete$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.e("GameResCP", "delete exception:", th);
        }
        if (Intrinsics.areEqual(queryParameter, "true")) {
            GameCPLogger.LIZ("GameResCP", "移除当前游戏下载的资源" + getCallingPackage());
            C19535911Oo.LIZIZ(getCallingPackage());
            return 1;
        }
        if (queryParameters != null && !queryParameters.isEmpty()) {
            Iterator<T> it = queryParameters.iterator();
            while (it.hasNext()) {
                GameCPLogger.LIZ("GameResCP", "delete fileName: " + ((String) it.next()));
            }
            C19535911Oo.LIZJ(queryParameters, false);
            return 1;
        }
        return 0;
    }

    public static int com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(GameResContentProvider gameResContentProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, gameResContentProvider.getClass().getCanonicalName());
        return gameResContentProvider.com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(GameResContentProvider gameResContentProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, gameResContentProvider.getClass().getCanonicalName());
        return gameResContentProvider.com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    private final MatrixCursor buildFileCursor(String str, String str2, long j, long j2, String str3) {
        MatrixCursor matrixCursor = new MatrixCursor(GET_FILE_COLUMNS);
        matrixCursor.addRow(new Object[]{str, str2, Long.valueOf(j), 2, Long.valueOf(j2), str3});
        return matrixCursor;
    }

    public Cursor com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        String string;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.pre82.gam83", "com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider__query$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.e("GameResCP", "query exception:", th);
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "com.ss.android.ugc.aweme/res_task", false, 2, (Object) null)) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("query");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query ");
        sb.append(uri);
        sb.append(" methodName:");
        sb.append(queryParameter);
        sb.append(" ThreadName:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        GameCPLogger.LIZ("GameResCP", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(queryParameter, "support")) {
            return createSingleSupportResCursor();
        }
        if (Intrinsics.areEqual(queryParameter, "list")) {
            return getDownloadedFile(uri);
        }
        return null;
    }

    public static Cursor com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(GameResContentProvider gameResContentProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, gameResContentProvider.getClass().getCanonicalName());
        return gameResContentProvider.com_bytedance_android_gamecp_business_download_predownload_GameResContentProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
