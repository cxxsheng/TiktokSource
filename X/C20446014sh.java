package X;

import android.content.ContentValues;
import android.database.Cursor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.tencent.wcdb.compat.SQLiteDatabase;

/* renamed from: X.14sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20446014sh implements InterfaceC20446414sl {
    public SQLiteDatabase LIZ = null;
    public String LIZIZ;

    @Override // X.InterfaceC20446414sl
    public final String getDatabaseName() {
        return this.LIZIZ;
    }

    public final void LIZIZ() {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.beginTransaction();
        }
    }

    @Override // X.InterfaceC20446414sl
    public final void endTransaction() {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.endTransaction();
        }
    }

    @Override // X.InterfaceC20446414sl
    public final void setTransactionSuccessful() {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.setTransactionSuccessful();
        }
    }

    @Override // X.InterfaceC20446414sl
    public final Integer getVersion() {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase != null) {
            return Integer.valueOf(sQLiteDatabase.getVersion());
        }
        return null;
    }

    @Override // X.InterfaceC20446414sl
    public final Boolean inTransaction() {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase != null) {
            return Boolean.valueOf(sQLiteDatabase.inTransaction());
        }
        return null;
    }

    @Override // X.InterfaceC20446414sl
    public final boolean isOpen() {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase != null) {
            return sQLiteDatabase.isOpen();
        }
        return false;
    }

    public final Long LIZLLL(ContentValues contentValues) {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase == null) {
            return null;
        }
        return Long.valueOf(sQLiteDatabase.insertOrThrow("SIMPLE_USER", null, contentValues));
    }

    @Override // X.InterfaceC20446414sl
    public final CursorImpl LIZ(String str) {
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase == null || (cursorRawQuery = sQLiteDatabase.rawQuery(str, null)) == null) {
            return null;
        }
        return new CursorImpl(cursorRawQuery);
    }

    @Override // X.InterfaceC20446414sl
    public final void execSQL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(str);
        IMLog.i("imdb", StringBuilderCache.release(sb));
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL(str);
        }
    }

    public final Long LJ(String str, ContentValues contentValues) {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase == null) {
            return null;
        }
        return Long.valueOf(sQLiteDatabase.replaceOrThrow(str, null, contentValues));
    }

    public final Integer LIZJ(String str, String str2, String[] strArr) {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase != null) {
            return Integer.valueOf(sQLiteDatabase.delete(str, str2, strArr));
        }
        return null;
    }

    public final Integer LJFF(String str, ContentValues contentValues, String str2, String[] strArr) {
        SQLiteDatabase sQLiteDatabase = this.LIZ;
        if (sQLiteDatabase != null) {
            return Integer.valueOf(sQLiteDatabase.update(str, contentValues, str2, strArr));
        }
        return null;
    }
}
