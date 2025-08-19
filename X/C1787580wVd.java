package X;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.IOException;

/* renamed from: X.0wVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787580wVd implements SupportSQLiteOpenHelper, InterfaceC1787570wVc {
    public final SupportSQLiteOpenHelper a;
    public final C1789310wYQ b;
    public final C1787610wVg c;

    @Override // X.InterfaceC1787570wVc
    public final SupportSQLiteOpenHelper getDelegate() {
        return this.a;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            this.b.close();
        } catch (IOException e) {
            throw e;
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final String getDatabaseName() {
        return this.a.getDatabaseName();
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final SupportSQLiteDatabase getReadableDatabase() {
        C1787610wVg c1787610wVg = this.b.a;
        c1787610wVg.getClass();
        try {
            c1787610wVg.LIZLLL();
            c1787610wVg.LIZ();
            return this.b;
        } catch (Throwable th) {
            c1787610wVg.LIZ();
            throw th;
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final SupportSQLiteDatabase getWritableDatabase() {
        C1787610wVg c1787610wVg = this.b.a;
        c1787610wVg.getClass();
        try {
            c1787610wVg.LIZLLL();
            c1787610wVg.LIZ();
            return this.b;
        } catch (Throwable th) {
            c1787610wVg.LIZ();
            throw th;
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final void setWriteAheadLoggingEnabled(boolean z) {
        this.a.setWriteAheadLoggingEnabled(z);
    }

    public C1787580wVd(SupportSQLiteOpenHelper supportSQLiteOpenHelper, C1787610wVg c1787610wVg) {
        this.a = supportSQLiteOpenHelper;
        this.c = c1787610wVg;
        if (c1787610wVg.LIZ == null) {
            c1787610wVg.LIZ = supportSQLiteOpenHelper;
        }
        this.b = new C1789310wYQ(c1787610wVg);
    }
}
