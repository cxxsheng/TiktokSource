package com.benchmark.db;

import X.C0H3P;
import X.C0H3R;
import X.C1787380wVJ;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BXDBHelper extends SQLiteOpenHelper {
    public static C0H3P parser = new C0H3P();
    public static BXDBHelper mhander = null;

    public static native ArrayList<String> nativeGetCreateTableQuery();

    public static native void nativeInit();

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public static void setHander(BXDBHelper bXDBHelper) {
        mhander = bXDBHelper;
    }

    public BXDBHelper(Context context) {
        super(context, "bytebench_db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        if (!C1787380wVJ.LIZJ) {
            return;
        }
        nativeInit();
        ArrayList<String> arrayListNativeGetCreateTableQuery = nativeGetCreateTableQuery();
        for (int i = 0; i < arrayListNativeGetCreateTableQuery.size(); i++) {
            sQLiteDatabase.execSQL(arrayListNativeGetCreateTableQuery.get(i));
        }
    }

    public static boolean delete(String str, String str2) {
        BXDBHelper bXDBHelper = mhander;
        if (bXDBHelper == null || bXDBHelper.getWritableDatabase().delete(str, str2, null) <= 0) {
            return false;
        }
        return true;
    }

    public static String queryData(String str, String str2) {
        BXDBHelper bXDBHelper = mhander;
        if (bXDBHelper == null) {
            return "";
        }
        Cursor cursorRawQuery = bXDBHelper.getWritableDatabase().rawQuery(str, null);
        JSONArray jSONArrayCursorToJsonArray = cursorToJsonArray(cursorRawQuery, str2);
        cursorRawQuery.close();
        return jSONArrayCursorToJsonArray.toString();
    }

    public static JSONArray cursorToJsonArray(Cursor cursor, String str) {
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray();
        if (cursor == null) {
            return jSONArray;
        }
        while (cursor.moveToNext()) {
            try {
                C0H3R c0h3r = (C0H3R) ((HashMap) parser.LIZ).get(str);
                if (c0h3r != null) {
                    jSONObject = c0h3r.LIZ(cursor);
                } else {
                    jSONObject = new JSONObject();
                }
                jSONArray.put(jSONObject);
            } finally {
                cursor.close();
            }
        }
        return jSONArray;
    }

    public static boolean insert(String str, String str2, String str3, boolean z) throws JSONException {
        int i;
        BXDBHelper bXDBHelper = mhander;
        if (bXDBHelper == null) {
            return false;
        }
        SQLiteDatabase writableDatabase = bXDBHelper.getWritableDatabase();
        try {
            JSONArray jSONArray = new JSONArray(str2);
            JSONArray jSONArray2 = new JSONArray(str3);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                ContentValues contentValues = new ContentValues();
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i2);
                for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                    String string = JSONArrayProtectorUtils.getString(jSONArray2, i3);
                    if (jSONObject.has(string)) {
                        Object obj = jSONObject.get(string);
                        if (obj instanceof String) {
                            contentValues.put(string, (String) obj);
                        } else if (obj instanceof Integer) {
                            contentValues.put(string, (Integer) obj);
                        } else if (obj instanceof Boolean) {
                            contentValues.put(string, (Boolean) obj);
                        }
                    }
                }
                if (z) {
                    i = 5;
                } else {
                    i = 4;
                }
                if (writableDatabase.insertWithOnConflict(str, null, contentValues, i) == -1) {
                    return false;
                }
            }
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }
}
