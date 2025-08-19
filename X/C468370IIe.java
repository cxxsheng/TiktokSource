package X;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoRequestBody;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;

/* renamed from: X.0IIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468370IIe extends SQLiteOpenHelper {
    public static final /* synthetic */ int a = 0;

    public static int LIZIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1562325312);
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

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x008d, code lost:
    
        if (r0 == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.AppInfoDto> LIZLLL() throws android.database.SQLException {
        /*
            r19 = this;
            java.lang.String r6 = "DELETE FROM app_info_list"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "1"
            java.lang.String r3 = "qald"
            java.lang.String r2 = "c.s.a.u.aw.bul.br.ad.upl1.upl4"
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            android.database.sqlite.SQLiteDatabase r11 = r19.getWritableDatabase()     // Catch: java.lang.Exception -> L79 java.lang.Throwable -> L9b
            java.lang.String r12 = "app_info_list"
            r13 = 0
            r10 = 0
            r14 = r13
            r15 = r13
            r16 = r13
            r17 = r13
            r18 = r13
            android.database.Cursor r9 = r11.query(r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Exception -> L79 java.lang.Throwable -> L9b
            r8 = 0
            boolean r0 = r9.moveToFirst()     // Catch: java.lang.Throwable -> L6a
            if (r0 == 0) goto L57
        L2b:
            java.lang.String r0 = "retry_times"
            int r0 = LIZIZ(r9, r0)     // Catch: java.lang.Throwable -> L6a
            int r11 = r9.getInt(r0)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r0 = "data"
            int r0 = LIZIZ(r9, r0)     // Catch: java.lang.Throwable -> L6a
            byte[] r0 = r9.getBlob(r0)     // Catch: java.lang.Throwable -> L6a
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoRequestBody r7 = LIZ(r0)     // Catch: java.lang.Throwable -> L6a
        L46:
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.AppInfoDto r0 = new com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.AppInfoDto     // Catch: java.lang.Throwable -> L6a
            r0.<init>(r11, r7)     // Catch: java.lang.Throwable -> L6a
            r1.add(r0)     // Catch: java.lang.Throwable -> L6a
            boolean r0 = r9.moveToNext()     // Catch: java.lang.Throwable -> L6a
            if (r0 != 0) goto L2b
            goto L57
        L55:
            r7 = r10
            goto L46
        L57:
            kotlin.io.CloseableKt.closeFinally(r9, r10)     // Catch: java.lang.Exception -> L79 java.lang.Throwable -> L9b
            android.database.sqlite.SQLiteDatabase r0 = r19.getWritableDatabase()     // Catch: java.lang.Exception -> L93
            if (r0 == 0) goto L63
            r0.execSQL(r6)     // Catch: java.lang.Exception -> L93
        L63:
            android.database.sqlite.SQLiteDatabase r0 = r19.getWritableDatabase()     // Catch: java.lang.Exception -> L93
            if (r0 == 0) goto L9a
            goto L8f
        L6a:
            r7 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> L74
            throw r7     // Catch: java.lang.Throwable -> L71
        L71:
            r0 = move-exception
            r8 = r7
            goto L75
        L74:
            r0 = move-exception
        L75:
            kotlin.io.CloseableKt.closeFinally(r9, r8)     // Catch: java.lang.Exception -> L79 java.lang.Throwable -> L9b
            throw r0     // Catch: java.lang.Exception -> L79 java.lang.Throwable -> L9b
        L79:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)     // Catch: java.lang.Throwable -> L9b
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L9b
            android.database.sqlite.SQLiteDatabase r0 = r19.getWritableDatabase()     // Catch: java.lang.Exception -> L93
            if (r0 == 0) goto L89
            r0.execSQL(r6)     // Catch: java.lang.Exception -> L93
        L89:
            android.database.sqlite.SQLiteDatabase r0 = r19.getWritableDatabase()     // Catch: java.lang.Exception -> L93
            if (r0 == 0) goto L9a
        L8f:
            r0.close()     // Catch: java.lang.Exception -> L93
            return r1
        L93:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L9a:
            return r1
        L9b:
            r1 = move-exception
            android.database.sqlite.SQLiteDatabase r0 = r19.getWritableDatabase()     // Catch: java.lang.Exception -> Laf
            if (r0 == 0) goto La5
            r0.execSQL(r6)     // Catch: java.lang.Exception -> Laf
        La5:
            android.database.sqlite.SQLiteDatabase r0 = r19.getWritableDatabase()     // Catch: java.lang.Exception -> Laf
            if (r0 == 0) goto Lb6
            r0.close()     // Catch: java.lang.Exception -> Laf
            throw r1
        Laf:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        Lb6:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468370IIe.LIZLLL():java.util.List");
    }

    public C468370IIe(Context context) {
        super(context, "UploadThirdAppInfoDatabaseHelper.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE app_info_list (data BLOB, retry_times INTEGER)");
        }
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0043: MOVE (r7 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:17104963), block:B:27:0x0043 */
    public static UploadThirdAppInfoRequestBody LIZ(byte[] bArr) throws Throwable {
        ObjectInputStream objectInputStream;
        ByteArrayInputStream byteArrayInputStream;
        ObjectInputStream objectInputStream2;
        ObjectInputStream objectInputStream3 = null;
        UploadThirdAppInfoRequestBody uploadThirdAppInfoRequestBody = null;
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArr);
            } catch (Throwable th) {
                th = th;
                objectInputStream3 = objectInputStream2;
            }
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    Object object = objectInputStream.readObject();
                    if (object instanceof UploadThirdAppInfoRequestBody) {
                        uploadThirdAppInfoRequestBody = (UploadThirdAppInfoRequestBody) object;
                    }
                    byteArrayInputStream.close();
                    objectInputStream.close();
                    return uploadThirdAppInfoRequestBody;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.ad.upl1.upl4", "blo1td", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    if (byteArrayInputStream != null) {
                        byteArrayInputStream.close();
                    }
                    if (objectInputStream != null) {
                        objectInputStream.close();
                    }
                    return null;
                }
            } catch (Exception e2) {
                e = e2;
                objectInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (byteArrayInputStream != null) {
                    byteArrayInputStream.close();
                }
                if (objectInputStream3 != null) {
                    objectInputStream3.close();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            objectInputStream = null;
            byteArrayInputStream = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] LIZJ(com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoRequestBody r8) throws java.lang.Throwable {
        /*
            r7 = 0
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L42
            r6.<init>()     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L42
            java.io.ObjectOutputStream r5 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            r5.writeObject(r8)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            r5.flush()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            byte[] r0 = r6.toByteArray()     // Catch: java.lang.Exception -> L1c java.lang.Throwable -> L3f
            r5.close()
            r6.close()
            return r0
        L1c:
            r4 = move-exception
            goto L26
        L1e:
            r0 = move-exception
            goto L44
        L20:
            r4 = move-exception
            r5 = r7
            goto L26
        L23:
            r4 = move-exception
            r6 = r7
            r5 = r7
        L26:
            java.lang.String r3 = "c.s.a.u.aw.bul.br.ad.upl1.upl4"
            java.lang.String r2 = "dtblo1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L3f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L3f
            if (r5 == 0) goto L39
            r5.close()
        L39:
            if (r6 == 0) goto L3e
            r6.close()
        L3e:
            return r7
        L3f:
            r0 = move-exception
            r7 = r5
            goto L44
        L42:
            r0 = move-exception
            r6 = r7
        L44:
            if (r7 == 0) goto L49
            r7.close()
        L49:
            if (r6 == 0) goto L4e
            r6.close()
        L4e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468370IIe.LIZJ(com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoRequestBody):byte[]");
    }
}
