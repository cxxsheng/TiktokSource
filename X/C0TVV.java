package X;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TVV, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TVV extends SQLiteOpenHelper {
    public static C0TVV a;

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
        extraInfo.setHashTokenValue(793441604);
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

    /* JADX WARN: Can't wrap try/catch for region: R(3:(3:29|6|35)|4|25) */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0083, code lost:
    
        r6 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0084, code lost:
    
        r5 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList<com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadTask> LIZJ() throws java.lang.Throwable {
        /*
            r23 = this;
            java.lang.String r9 = "update_time"
            java.lang.String r8 = "audio_path"
            java.lang.String r7 = "aweme_draft_id"
            java.lang.String r6 = "vid"
            java.lang.String r5 = "aweme_id"
            java.lang.String r4 = "1"
            java.lang.String r3 = "qpen1tas"
            java.lang.String r2 = "c.s.a.u.aw.t.pol1.ori3"
            java.lang.String r1 = "getString(...)"
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r10 = r23.getReadableDatabase()     // Catch: java.lang.Exception -> L93
            java.lang.String r11 = "OriginalSound"
            java.lang.String[] r12 = new java.lang.String[]{r5, r6, r7, r8, r9}     // Catch: java.lang.Exception -> L93
            r13 = 0
            r14 = r13
            r15 = r13
            r16 = r13
            r17 = r13
            android.database.Cursor r13 = r10.query(r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Exception -> L93
        L2c:
            boolean r10 = r13.moveToNext()     // Catch: java.lang.Throwable -> L83
            if (r10 == 0) goto L7e
            com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadTask r16 = new com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadTask     // Catch: java.lang.Throwable -> L7b
            int r10 = LIZ(r13, r5)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r14 = r13.getString(r10)     // Catch: java.lang.Throwable -> L7b
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, r1)     // Catch: java.lang.Throwable -> L7b
            int r10 = LIZ(r13, r6)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r12 = r13.getString(r10)     // Catch: java.lang.Throwable -> L7b
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r1)     // Catch: java.lang.Throwable -> L7b
            int r10 = LIZ(r13, r7)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r11 = r13.getString(r10)     // Catch: java.lang.Throwable -> L7b
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r1)     // Catch: java.lang.Throwable -> L7b
            int r10 = LIZ(r13, r8)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r10 = r13.getString(r10)     // Catch: java.lang.Throwable -> L7b
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r1)     // Catch: java.lang.Throwable -> L7b
            int r15 = LIZ(r13, r9)     // Catch: java.lang.Throwable -> L7b
            long r21 = r13.getLong(r15)     // Catch: java.lang.Throwable -> L7b
            r20 = r10
            r19 = r11
            r18 = r12
            r17 = r14
            r16 = r16
            r16.<init>(r17, r18, r19, r20, r21)     // Catch: java.lang.Throwable -> L7b
            r10 = r16
            r0.add(r10)     // Catch: java.lang.Throwable -> L7b
            goto L2c
        L7b:
            r6 = move-exception
            r5 = 0
            goto L85
        L7e:
            r1 = 0
            kotlin.io.CloseableKt.closeFinally(r13, r1)     // Catch: java.lang.Exception -> L93
            return r0
        L83:
            r6 = move-exception
            r5 = 0
        L85:
            java.lang.String r1 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r2, r3, r1, r4)     // Catch: java.lang.Throwable -> L8d
            throw r6     // Catch: java.lang.Throwable -> L8b
        L8b:
            r1 = move-exception
            goto L8f
        L8d:
            r1 = move-exception
            r6 = r5
        L8f:
            kotlin.io.CloseableKt.closeFinally(r13, r6)     // Catch: java.lang.Exception -> L93
            throw r1     // Catch: java.lang.Exception -> L93
        L93:
            r5 = move-exception
            java.lang.String r1 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r2, r3, r1, r4)
            X.0LLb r3 = X.C545560LLb.LIZJ
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "queryPendingTasks fail "
            r2.append(r1)
            java.lang.String r1 = r5.getMessage()
            r2.append(r1)
            java.lang.String r1 = ": "
            r2.append(r1)
            java.lang.String r1 = android.util.Log.getStackTraceString(r5)
            r2.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.LJ(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TVV.LIZJ():java.util.ArrayList");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0TVV(Context context) {
        super(context, "OriginalSound", (SQLiteDatabase.CursorFactory) null, 2);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase db) throws SQLException {
        Intrinsics.checkNotNullParameter(db, "db");
        db.execSQL("CREATE TABLE IF NOT EXISTS `OriginalSound` (\n\t`aweme_id`\tTEXT NOT NULL PRIMARY KEY UNIQUE,\n\t`vid`\tTEXT NOT NULL,\n\t`aweme_draft_id`\tTEXT NOT NULL,\n\t`audio_path`\tTEXT NOT NULL,\n\t`audio_vid`\tTEXT,\n\t`update_time`\tLONG NOT NULL\n);");
    }

    public final void LIZLLL(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        getWritableDatabase().delete("OriginalSound", "aweme_id = ?", new String[]{awemeId});
    }

    public final void LIZIZ(OriginalSoundUploadTask originalSoundUploadTask) {
        Intrinsics.checkNotNullParameter(originalSoundUploadTask, "originalSoundUploadTask");
        ContentValues contentValues = new ContentValues();
        contentValues.put("aweme_id", originalSoundUploadTask.a);
        contentValues.put("vid", originalSoundUploadTask.b);
        contentValues.put("audio_path", originalSoundUploadTask.d);
        contentValues.put("audio_vid", originalSoundUploadTask.f);
        contentValues.put("update_time", Long.valueOf(originalSoundUploadTask.e));
        contentValues.put("aweme_draft_id", originalSoundUploadTask.c);
        getWritableDatabase().replace("OriginalSound", null, contentValues);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase db, int i, int i2) throws SQLException {
        Intrinsics.checkNotNullParameter(db, "db");
        if (i < 2) {
            db.execSQL("ALTER TABLE OriginalSound ADD COLUMN aweme_draft_id TEXT DEFAULT \"\" NOT NULL;");
        }
    }
}
