package X;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0KtE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535890KtE {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJII(Uri uri) {
        if (TextUtils.isEmpty(uri.getScheme())) {
            uri = Uri.fromFile(new File(uri.toString()));
        }
        if (!TextUtils.isEmpty(uri.getScheme()) && !Intrinsics.areEqual("file", uri.getScheme())) {
            return uri.toString();
        }
        String path = uri.getPath();
        if (path == null) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return path;
    }

    public static void LIZIZ(InputStream inputStream, FileOutputStream fileOutputStream) throws Throwable {
        byte[] bArr = new byte[2048];
        while (true) {
            Throwable th = null;
            try {
                try {
                    int i = inputStream.read(bArr);
                    if (i <= 0) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(inputStream, null);
                        inputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.ut.rea2", "copfi", "java/lang/Throwable", ProfileManager.VERSION);
                    } catch (Throwable th3) {
                        th = th3;
                        th = null;
                    }
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        th = th4;
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                try {
                    CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.o.ut.rea2", "copfi", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Throwable th6) {
                    th = th6;
                }
                try {
                    throw th5;
                } catch (Throwable th7) {
                    th = th7;
                    th = th5;
                    CloseableKt.closeFinally(inputStream, th);
                    throw th;
                }
            }
        }
    }

    public static String LIZLLL(Context context, Uri uri) {
        Throwable th = null;
        if (uri != null) {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, new String[]{"_data"}, null, null, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_data"));
                        CloseableKt.closeFinally(new FileInputStream(string), null);
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                        return string;
                    }
                } finally {
                }
            }
            CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
        }
        return null;
    }

    public static String LJ(Context context, Uri uri) throws Throwable {
        String path;
        int iLastIndexOf$default;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        if (uri == null) {
            return null;
        }
        try {
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, new String[]{"_data"}, null, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.rea2", "gdcol4pat", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZLLL("RealPathFromUriUtils", e);
        }
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            try {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                    path = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_data"));
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                    if ((path != null && (path = uri.getPath()) == null) || (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, '/', 0, false, 6, (Object) null)) == -1) {
                        return null;
                    }
                    String strSubstring = path.substring(iLastIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    return strSubstring;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.ut.rea2", "gdcol4pat", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = null;
                }
            }
        }
        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
        path = null;
        if (path != null) {
        }
        String strSubstring2 = path.substring(iLastIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    public static String LJFF(Context context, Uri uri, String str) {
        String strLJ = LJ(context, uri);
        if (!TextUtils.isEmpty(strLJ)) {
            if (!FileHelper.LIZ(str)) {
                FileHelper.LIZJ(str, false);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            sb.append(strLJ);
            File file = new File(StringBuilderCache.release(sb));
            LIZ(context, uri, file, true);
            return file.getAbsolutePath();
        }
        return null;
    }

    public static String LJI(Context context, Uri uri, String localPath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        if (StringsKt__StringsJVMKt.equals(MiPushMessage.KEY_CONTENT, uri.getScheme(), true)) {
            try {
                String strConvertUriToPath = BdFileUtils.convertUriToPath(context, uri);
                if (strConvertUriToPath != null && FileHelper.LIZ(strConvertUriToPath)) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(strConvertUriToPath);
                        Throwable th = null;
                        try {
                            fileInputStream.close();
                            CloseableKt.closeFinally(fileInputStream, null);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("BdFileUtils convertUriToPath=");
                            sb.append(strConvertUriToPath);
                            C535900KtF.LJ("RealPathFromUriUtils", StringBuilderCache.release(sb));
                            return strConvertUriToPath;
                        } finally {
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.rea2", "gpat", "java/lang/Exception", ProfileManager.VERSION);
                        C535900KtF.LIZJ("RealPathFromUriUtils", "file exist but can't access", e);
                    }
                }
                String strLIZLLL = LIZLLL(context, uri);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getDataColumn path=");
                sb2.append(strLIZLLL);
                C535900KtF.LIZ("RealPathFromUriUtils", StringBuilderCache.release(sb2));
                return strLIZLLL;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.ut.rea2", "gpat", "java/lang/Exception", ProfileManager.VERSION);
                String strLJFF = LJFF(context, uri, localPath);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getFilePathFromURI path=");
                sb3.append(strLJFF);
                C535900KtF.LJ("RealPathFromUriUtils", StringBuilderCache.release(sb3));
                return strLJFF;
            }
        }
        return LJII(uri);
    }

    public static void LIZ(Context context, Uri uri, File file, boolean z) throws Throwable {
        InputStream fileInputStream;
        if (uri != null) {
            try {
                if (z) {
                    fileInputStream = context.getContentResolver().openInputStream(uri);
                    if (fileInputStream == null) {
                        return;
                    }
                } else {
                    fileInputStream = new FileInputStream(new File(uri.getPath()));
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                LIZIZ(fileInputStream, fileOutputStream);
                fileInputStream.close();
                fileOutputStream.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.rea2", "cop", "java/io/IOException", ProfileManager.VERSION);
                C535900KtF.LIZLLL("RealPathFromUriUtils", e);
            }
        }
    }

    public static String LIZJ(Uri uri, String str, Context context, boolean z) {
        String strLJ = LJ(context, uri);
        if (!TextUtils.isEmpty(strLJ)) {
            if (!FileHelper.LIZ(str)) {
                FileHelper.LIZJ(str, false);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            sb.append('_');
            sb.append(System.currentTimeMillis());
            sb.append('_');
            sb.append(strLJ);
            File file = new File(StringBuilderCache.release(sb));
            LIZ(context, uri, file, z);
            return file.getAbsolutePath();
        }
        return null;
    }
}
