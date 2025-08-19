package com.amap.api.mapcore2d;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* loaded from: classes41.dex */
public class dw extends SQLiteOpenHelper {
    public static boolean b = true;
    public static boolean c;
    public ds a;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.a.a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.a.a(sQLiteDatabase, i, i2);
    }

    public dw(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i, ds dsVar) {
        super(context, str, cursorFactory, i);
        this.a = dsVar;
    }
}
