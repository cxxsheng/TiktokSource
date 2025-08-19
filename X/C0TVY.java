package X;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModelExtKt;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0TVY, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TVY extends SQLiteOpenHelper {
    public static C0TVY a;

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
        extraInfo.setHashTokenValue(455606113);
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

    public final List<C0TVZ> LIZLLL() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = getReadableDatabase().query("frames_table", new String[]{"aweme_id", "video_id", "zip_uri", "zip_path", "extract_model", "update_time", "creation_id"}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            arrayList.add(new C0TVZ(cursorQuery.getString(LIZIZ(cursorQuery, "aweme_id")), cursorQuery.getString(LIZIZ(cursorQuery, "video_id")), cursorQuery.getString(LIZIZ(cursorQuery, "zip_uri")), cursorQuery.getString(LIZIZ(cursorQuery, "zip_path")), ExtractFramesModelExtKt.LIZ(cursorQuery.getString(LIZIZ(cursorQuery, "extract_model"))), cursorQuery.getLong(LIZIZ(cursorQuery, "update_time")), cursorQuery.getString(LIZIZ(cursorQuery, "creation_id"))));
        }
        cursorQuery.close();
        return arrayList;
    }

    public C0TVY(Context context) {
        super(context, "frames_table", (SQLiteDatabase.CursorFactory) null, 2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `frames_table` (\n\t`aweme_id`\tTEXT NOT NULL PRIMARY KEY UNIQUE,\n\t`video_id`\tTEXT NOT NULL,\n\t`zip_uri`\tTEXT NOT NULL,\n\t`zip_path`\tTEXT NOT NULL,\n\t`extract_model`\tTEXT NOT NULL,\n\t`update_time`\tLONG NOT NULL,\n\t`creation_id`\tTEXT NOT NULL\n);");
    }

    public static C0TVY LIZJ(Context context) {
        if (a == null) {
            synchronized (C0TVY.class) {
                if (a == null) {
                    a = new C0TVY(context.getApplicationContext());
                }
            }
        }
        return a;
    }

    public final void LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getWritableDatabase().delete("frames_table", "aweme_id = ?", new String[]{str});
    }

    public final void LIZ(C0TVZ c0tvz) {
        if (c0tvz.LJ == null) {
            LJ(c0tvz.LIZ);
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("aweme_id", c0tvz.LIZ);
        contentValues.put("video_id", c0tvz.LIZIZ);
        contentValues.put("zip_uri", c0tvz.LIZJ);
        contentValues.put("zip_path", c0tvz.LIZLLL);
        contentValues.put("extract_model", c0tvz.LJ.toString());
        contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("creation_id", c0tvz.LJI);
        getWritableDatabase().replace("frames_table", null, contentValues);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (i < 2 && i != i2) {
            sQLiteDatabase.execSQL("ALTER TABLE frames_table ADD COLUMN creation_id TEXT");
        }
    }
}
