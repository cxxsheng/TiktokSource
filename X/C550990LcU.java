package X;

import androidx.sqlite.db.SupportSQLiteProgram;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0LcU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550990LcU implements SupportSQLiteProgram {
    public final List<Object> a = new ArrayList();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void clearBindings() {
        ((ArrayList) this.a).clear();
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindNull(int i) {
        LIZ(i, null);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindBlob(int i, byte[] bArr) {
        LIZ(i, bArr);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindString(int i, String str) {
        LIZ(i, str);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindDouble(int i, double d) {
        LIZ(i, Double.valueOf(d));
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void bindLong(int i, long j) {
        LIZ(i, Long.valueOf(j));
    }

    public final void LIZ(int i, Object obj) {
        int i2 = i - 1;
        if (i2 >= ((ArrayList) this.a).size()) {
            for (int size = ((ArrayList) this.a).size(); size <= i2; size++) {
                ((ArrayList) this.a).add(null);
            }
        }
        ((ArrayList) this.a).set(i2, obj);
    }
}
