package X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C81, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1C81 {
    public final SQLiteOpenHelper LIZ;
    public SQLiteDatabase LIZIZ;
    public Cursor LIZJ;

    public final void LIZ() {
        SQLiteDatabase writableDatabase = this.LIZ.getWritableDatabase();
        this.LIZIZ = writableDatabase;
        if (writableDatabase != null) {
            writableDatabase.beginTransaction();
        }
    }

    public final void LIZIZ() {
        SQLiteDatabase sQLiteDatabase = this.LIZIZ;
        Intrinsics.checkNotNull(sQLiteDatabase);
        sQLiteDatabase.setTransactionSuccessful();
        SQLiteDatabase sQLiteDatabase2 = this.LIZIZ;
        Intrinsics.checkNotNull(sQLiteDatabase2);
        sQLiteDatabase2.endTransaction();
        SQLiteDatabase sQLiteDatabase3 = this.LIZIZ;
        Intrinsics.checkNotNull(sQLiteDatabase3);
        sQLiteDatabase3.close();
    }

    public C1C81(SQLiteOpenHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.LIZ = helper;
    }
}
