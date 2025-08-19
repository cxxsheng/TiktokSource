package X;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

/* renamed from: X.1Ij6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class C2395371Ij6 extends SQLiteOpenHelper {
    public final C20451914te[] a;
    public final SupportSQLiteOpenHelper.Callback b;
    public boolean c;

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final synchronized void close() {
        super.close();
        this.a[0] = null;
    }

    public final synchronized SupportSQLiteDatabase LIZ() {
        this.c = false;
        SQLiteDatabase readableDatabase = getReadableDatabase();
        if (this.c) {
            close();
            return LIZ();
        }
        return LIZIZ(readableDatabase);
    }

    public final synchronized SupportSQLiteDatabase LIZJ() {
        this.c = false;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (this.c) {
            close();
            return LIZJ();
        }
        return LIZIZ(writableDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.b.onConfigure(LIZIZ(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.b.onCreate(LIZIZ(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (!this.c) {
            this.b.onOpen(LIZIZ(sQLiteDatabase));
        }
    }

    public final C20451914te LIZIZ(SQLiteDatabase sQLiteDatabase) {
        C20451914te[] c20451914teArr = this.a;
        C20451914te c20451914te = c20451914teArr[0];
        if (c20451914te == null || c20451914te.a != sQLiteDatabase) {
            c20451914teArr[0] = new C20451914te(sQLiteDatabase);
        }
        return c20451914teArr[0];
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.c = true;
        this.b.onDowngrade(LIZIZ(sQLiteDatabase), i, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.c = true;
        this.b.onUpgrade(LIZIZ(sQLiteDatabase), i, i2);
    }

    public C2395371Ij6(Context context, String str, final C20451914te[] c20451914teArr, final SupportSQLiteOpenHelper.Callback callback) {
        super(context, str, null, callback.version, new DatabaseErrorHandler() { // from class: X.1Ij7
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                SupportSQLiteOpenHelper.Callback callback2 = callback;
                C20451914te[] c20451914teArr2 = c20451914teArr;
                C20451914te c20451914te = c20451914teArr2[0];
                if (c20451914te == null || c20451914te.a != sQLiteDatabase) {
                    c20451914teArr2[0] = new C20451914te(sQLiteDatabase);
                }
                callback2.onCorruption(c20451914teArr2[0]);
            }
        });
        this.b = callback;
        this.a = c20451914teArr;
    }
}
