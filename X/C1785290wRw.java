package X;

import androidx.arch.core.util.Function;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;

/* renamed from: X.0wRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1785290wRw implements SupportSQLiteStatement {
    public final String a;
    public final ArrayList<Object> b = new ArrayList<>();
    public final C1787610wVg c;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void clearBindings() {
        this.b.clear();
    }

    @Override // androidx.sqlite.db.SupportSQLiteStatement
    public final void execute() {
        LIZ(new Function() { // from class: X.0wS1
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                ((SupportSQLiteStatement) obj).execute();
                return null;
            }
        });
    }

    @Override // androidx.sqlite.db.SupportSQLiteStatement
    public final long executeInsert() {
        return ((Long) LIZ(new Function() { // from class: X.0wRx
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((SupportSQLiteStatement) obj).executeInsert());
            }
        })).longValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteStatement
    public final int executeUpdateDelete() {
        return ((Integer) LIZ(new Function() { // from class: X.0wRz
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((SupportSQLiteStatement) obj).executeUpdateDelete());
            }
        })).intValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteStatement
    public final long simpleQueryForLong() {
        return ((Long) LIZ(new Function() { // from class: X.0wRy
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((SupportSQLiteStatement) obj).simpleQueryForLong());
            }
        })).longValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteStatement
    public final String simpleQueryForString() {
        return (String) LIZ(new Function() { // from class: X.0wS0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return ((SupportSQLiteStatement) obj).simpleQueryForString();
            }
        });
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindNull(int i) {
        LIZIZ(i, null);
    }

    public final <T> T LIZ(final Function<SupportSQLiteStatement, T> function) {
        return (T) this.c.LIZIZ(new Function() { // from class: X.0wRv
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                C1785290wRw c1785290wRw = this.LIZ;
                Function function2 = function;
                SupportSQLiteStatement supportSQLiteStatementCompileStatement = ((SupportSQLiteDatabase) obj).compileStatement(c1785290wRw.a);
                int i = 0;
                while (i < c1785290wRw.b.size()) {
                    int i2 = i + 1;
                    Object obj2 = c1785290wRw.b.get(i);
                    if (obj2 == null) {
                        supportSQLiteStatementCompileStatement.bindNull(i2);
                    } else if (obj2 instanceof Long) {
                        supportSQLiteStatementCompileStatement.bindLong(i2, ((Long) obj2).longValue());
                    } else if (obj2 instanceof Double) {
                        supportSQLiteStatementCompileStatement.bindDouble(i2, ((Double) obj2).doubleValue());
                    } else if (obj2 instanceof String) {
                        supportSQLiteStatementCompileStatement.bindString(i2, (String) obj2);
                    } else if (obj2 instanceof byte[]) {
                        supportSQLiteStatementCompileStatement.bindBlob(i2, (byte[]) obj2);
                    }
                    i = i2;
                }
                return function2.apply(supportSQLiteStatementCompileStatement);
            }
        });
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindBlob(int i, byte[] bArr) {
        LIZIZ(i, bArr);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindString(int i, String str) {
        LIZIZ(i, str);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindDouble(int i, double d) {
        LIZIZ(i, Double.valueOf(d));
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindLong(int i, long j) {
        LIZIZ(i, Long.valueOf(j));
    }

    public C1785290wRw(String str, C1787610wVg c1787610wVg) {
        this.a = str;
        this.c = c1787610wVg;
    }

    public final void LIZIZ(int i, Object obj) {
        int i2 = i - 1;
        if (i2 >= this.b.size()) {
            for (int size = this.b.size(); size <= i2; size++) {
                this.b.add(null);
            }
        }
        this.b.set(i2, obj);
    }
}
