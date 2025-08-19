package X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* renamed from: X.19iV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21656819iV implements InterfaceC21657719ie {
    public final SQLiteDatabase LIZ;

    public final void LIZ() {
        this.LIZ.beginTransaction();
    }

    public final void LIZJ() {
        this.LIZ.endTransaction();
    }

    public final boolean LJFF() {
        return this.LIZ.isOpen();
    }

    public final void LJII() {
        this.LIZ.setTransactionSuccessful();
    }

    public C21656819iV(SQLiteDatabase sQLiteDatabase) {
        this.LIZ = sQLiteDatabase;
    }

    public final void LIZLLL(String str) throws SQLException {
        this.LIZ.execSQL(str);
    }

    public final long LJ(String str, ContentValues contentValues) {
        return this.LIZ.insert(str, null, contentValues);
    }

    public final int LIZIZ(String str, String str2, String[] strArr) {
        return this.LIZ.delete(str, str2, strArr);
    }

    public final Cursor LJI(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4) {
        return this.LIZ.query(str, strArr, str2, strArr2, null, null, str3, str4);
    }
}
