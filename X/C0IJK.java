package X;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IJK, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJK {
    public static final String LIZ = Environment.DIRECTORY_DCIM;

    public static int LIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1124674538);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static Uri LIZJ(ContentResolver contentResolver, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        if (str2 != null) {
            contentValues.put("mime_type", str2);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis));
        contentValues.put("date_modified", Long.valueOf(jCurrentTimeMillis));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ);
        sb.append('/');
        sb.append("Camera");
        String strRelease = StringBuilderCache.release(sb);
        contentValues.put("_display_name", str);
        contentValues.put("relative_path", strRelease);
        contentValues.put("is_pending", (Integer) 1);
        Uri contentUri = MediaStore.Images.Media.getContentUri("external_primary");
        Intrinsics.checkExpressionValueIsNotNull(contentUri, "MediaStore.Images.Media.….VOLUME_EXTERNAL_PRIMARY)");
        if (contentResolver != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, contentUri, contentValues);
        }
        return null;
    }

    public static Uri LIZLLL(ContentResolver contentResolver, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        if (str2 != null) {
            contentValues.put("mime_type", str2);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis));
        contentValues.put("date_modified", Long.valueOf(jCurrentTimeMillis));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ);
        sb.append('/');
        sb.append("Camera");
        String strRelease = StringBuilderCache.release(sb);
        contentValues.put("_display_name", str);
        contentValues.put("relative_path", strRelease);
        contentValues.put("is_pending", (Integer) 1);
        Uri contentUri = MediaStore.Video.Media.getContentUri("external_primary");
        Intrinsics.checkExpressionValueIsNotNull(contentUri, "MediaStore.Video.Media.g….VOLUME_EXTERNAL_PRIMARY)");
        if (contentResolver != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, contentUri, contentValues);
        }
        return null;
    }

    public static Uri LJ(Context context, String str, byte[] bArr) {
        ContentResolver contentResolver;
        int i = Build.VERSION.SDK_INT;
        Uri uri = null;
        if (i < 29) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveToAlbum, android版本低于10， ");
            sb.append(i);
            C1160410gC4.LIZJ("MediaStoreUtils", StringBuilderCache.release(sb));
            return null;
        }
        if (context == null) {
            contentResolver = null;
        } else {
            try {
                contentResolver = context.getContentResolver();
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.MediaStoreUtils", "saveToAlbumUpAndroid10", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return uri;
            }
        }
        Uri uriLIZJ = LIZJ(contentResolver, str, "image/jpeg");
        if (uriLIZJ == null) {
            return null;
        }
        if (contentResolver != null) {
            try {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriLIZJ);
                if (outputStreamOpenOutputStream != null) {
                    outputStreamOpenOutputStream.write(bArr);
                    outputStreamOpenOutputStream.flush();
                    outputStreamOpenOutputStream.close();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("is_pending", (Integer) 0);
                    GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(contentResolver, uriLIZJ, contentValues, null, null);
                    return uriLIZJ;
                }
            } catch (Exception e2) {
                e = e2;
                uri = uriLIZJ;
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.MediaStoreUtils", "saveToAlbumUpAndroid10", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return uri;
            }
        }
        return uriLIZJ;
    }

    public static void LIZIZ(ContentResolver contentResolver, Uri uri, File file) {
        OutputStream outputStreamOpenOutputStream;
        FileInputStream fileInputStream;
        Throwable th;
        StringBuilder sb;
        int i;
        if (contentResolver != null && (outputStreamOpenOutputStream = contentResolver.openOutputStream(uri)) != null) {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    try {
                        do {
                            i = fileInputStream.read(bArr);
                            if (i != -1) {
                                outputStreamOpenOutputStream.write(bArr, 0, i);
                                outputStreamOpenOutputStream.flush();
                            }
                            break;
                        } while (i != -1);
                        break;
                        fileInputStream.close();
                    } catch (IOException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.MediaStoreUtils", "fileContentToUriOutPutStream", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        sb = new StringBuilder("finally exception: ");
                        sb.append(e.getMessage());
                        C1160410gC4.LIZIZ("MediaStoreUtils", sb.toString());
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("is_pending", (Integer) 0);
                        GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(contentResolver, uri, contentValues, null, null);
                    }
                } catch (Exception e2) {
                    e = e2;
                    try {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.MediaStoreUtils", "fileContentToUriOutPutStream", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C1160410gC4.LIZIZ("MediaStoreUtils", "exception: " + e.getMessage());
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e3) {
                                e = e3;
                                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.MediaStoreUtils", "fileContentToUriOutPutStream", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                sb = new StringBuilder("finally exception: ");
                                sb.append(e.getMessage());
                                C1160410gC4.LIZIZ("MediaStoreUtils", sb.toString());
                                ContentValues contentValues2 = new ContentValues();
                                contentValues2.put("is_pending", (Integer) 0);
                                GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(contentResolver, uri, contentValues2, null, null);
                            }
                        }
                        ContentValues contentValues22 = new ContentValues();
                        contentValues22.put("is_pending", (Integer) 0);
                        GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(contentResolver, uri, contentValues22, null, null);
                    } catch (Throwable th2) {
                        th = th2;
                        if (fileInputStream == null) {
                            throw th;
                        }
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (IOException e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.ug.sd.lu.im.ut.MediaStoreUtils", "fileContentToUriOutPutStream", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            C1160410gC4.LIZIZ("MediaStoreUtils", "finally exception: " + e4.getMessage());
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream.close();
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                fileInputStream = null;
            } catch (Throwable th4) {
                throw th4;
            }
            ContentValues contentValues222 = new ContentValues();
            contentValues222.put("is_pending", (Integer) 0);
            GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(contentResolver, uri, contentValues222, null, null);
        }
    }
}
