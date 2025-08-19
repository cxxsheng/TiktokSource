package X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: X.0JSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C496510JSk {
    public final SQLiteOpenHelper LIZ;
    public SQLiteDatabase LIZIZ;
    public Cursor LIZJ;

    public final void LIZ() {
        SQLiteDatabase writableDatabase = this.LIZ.getWritableDatabase();
        this.LIZIZ = writableDatabase;
        writableDatabase.beginTransaction();
    }

    public final void LIZIZ() {
        this.LIZIZ.setTransactionSuccessful();
        this.LIZIZ.endTransaction();
        this.LIZIZ.close();
    }

    public C496510JSk(SQLiteOpenHelper sQLiteOpenHelper) {
        this.LIZ = sQLiteOpenHelper;
    }
}
