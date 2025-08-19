package X;

import Y.ARunnableS371S0100000_35;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.0wS2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785350wS2 implements SupportSQLiteStatement {
    public final SupportSQLiteStatement a;
    public final RoomDatabase.QueryCallback b;
    public final String c;
    public final List<Object> d = new ArrayList();
    public final Executor e;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void clearBindings() {
        ((ArrayList) this.d).clear();
        this.a.clearBindings();
    }

    @Override // androidx.sqlite.db.SupportSQLiteStatement
    public final void execute() {
        this.e.execute(new ARunnableS371S0100000_35(this, 1));
        this.a.execute();
    }

    @Override // androidx.sqlite.db.SupportSQLiteStatement
    public final long executeInsert() {
        this.e.execute(new ARunnableS371S0100000_35(this, 2));
        return this.a.executeInsert();
    }

    @Override // androidx.sqlite.db.SupportSQLiteStatement
    public final int executeUpdateDelete() {
        this.e.execute(new ARunnableS371S0100000_35(this, 0));
        return this.a.executeUpdateDelete();
    }

    @Override // androidx.sqlite.db.SupportSQLiteStatement
    public final long simpleQueryForLong() {
        this.e.execute(new ARunnableS371S0100000_35(this, 4));
        return this.a.simpleQueryForLong();
    }

    @Override // androidx.sqlite.db.SupportSQLiteStatement
    public final String simpleQueryForString() {
        this.e.execute(new ARunnableS371S0100000_35(this, 3));
        return this.a.simpleQueryForString();
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindNull(int i) {
        LIZ(i, ((ArrayList) this.d).toArray());
        this.a.bindNull(i);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindBlob(int i, byte[] bArr) {
        LIZ(i, bArr);
        this.a.bindBlob(i, bArr);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindDouble(int i, double d) {
        LIZ(i, Double.valueOf(d));
        this.a.bindDouble(i, d);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindLong(int i, long j) {
        LIZ(i, Long.valueOf(j));
        this.a.bindLong(i, j);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindString(int i, String str) {
        LIZ(i, str);
        this.a.bindString(i, str);
    }

    public final void LIZ(int i, Object obj) {
        int i2 = i - 1;
        if (i2 >= ((ArrayList) this.d).size()) {
            for (int size = ((ArrayList) this.d).size(); size <= i2; size++) {
                ((ArrayList) this.d).add(null);
            }
        }
        ((ArrayList) this.d).set(i2, obj);
    }

    public C1785350wS2(SupportSQLiteStatement supportSQLiteStatement, RoomDatabase.QueryCallback queryCallback, String str, Executor executor) {
        this.a = supportSQLiteStatement;
        this.b = queryCallback;
        this.c = str;
        this.e = executor;
    }
}
