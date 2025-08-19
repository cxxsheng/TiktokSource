package X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.arch.core.util.Function;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.List;
import java.util.Locale;

/* renamed from: X.0wYQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1789310wYQ implements SupportSQLiteDatabase {
    public final C1787610wVg a;

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final /* synthetic */ void execPerConnectionSQL(String str, Object[] objArr) {
        SupportSQLiteDatabase.CC.$default$execPerConnectionSQL(this, str, objArr);
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final /* synthetic */ boolean isExecPerConnectionSQLSupported() {
        return SupportSQLiteDatabase.CC.$default$isExecPerConnectionSQLSupported(this);
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void disableWriteAheadLogging() {
        throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final boolean enableWriteAheadLogging() {
        throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final List<Pair<String, String>> getAttachedDbs() {
        return (List) this.a.LIZIZ(new Function() { // from class: X.0wYn
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return ((SupportSQLiteDatabase) obj).getAttachedDbs();
            }
        });
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final String getPath() {
        return (String) this.a.LIZIZ(new Function() { // from class: X.0wYl
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return ((SupportSQLiteDatabase) obj).getPath();
            }
        });
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final boolean isOpen() {
        SupportSQLiteDatabase supportSQLiteDatabaseLIZJ = this.a.LIZJ();
        if (supportSQLiteDatabaseLIZJ == null) {
            return false;
        }
        return supportSQLiteDatabaseLIZJ.isOpen();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void beginTransaction() {
        try {
            this.a.LIZLLL().beginTransaction();
        } catch (Throwable th) {
            this.a.LIZ();
            throw th;
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void beginTransactionNonExclusive() {
        try {
            this.a.LIZLLL().beginTransactionNonExclusive();
        } catch (Throwable th) {
            this.a.LIZ();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C1787610wVg c1787610wVg = this.a;
        synchronized (c1787610wVg.LIZLLL) {
            c1787610wVg.LJIIIZ = true;
            SupportSQLiteDatabase supportSQLiteDatabase = c1787610wVg.LJIIIIZZ;
            if (supportSQLiteDatabase != null) {
                supportSQLiteDatabase.close();
            }
            c1787610wVg.LJIIIIZZ = null;
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final long getMaximumSize() {
        return ((Long) this.a.LIZIZ(new Function() { // from class: X.0wYV
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((SupportSQLiteDatabase) obj).getMaximumSize());
            }
        })).longValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final long getPageSize() {
        return ((Long) this.a.LIZIZ(new Function() { // from class: X.0wYY
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((SupportSQLiteDatabase) obj).getPageSize());
            }
        })).longValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final int getVersion() {
        return ((Integer) this.a.LIZIZ(new Function() { // from class: X.0wYP
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((SupportSQLiteDatabase) obj).getVersion());
            }
        })).intValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final boolean inTransaction() {
        if (this.a.LIZJ() == null) {
            return false;
        }
        return ((Boolean) this.a.LIZIZ(new Function() { // from class: X.0wYg
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(((SupportSQLiteDatabase) obj).inTransaction());
            }
        })).booleanValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final boolean isDatabaseIntegrityOk() {
        return ((Boolean) this.a.LIZIZ(new Function() { // from class: X.0wYZ
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(((SupportSQLiteDatabase) obj).isDatabaseIntegrityOk());
            }
        })).booleanValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final boolean isDbLockedByCurrentThread() {
        if (this.a.LIZJ() == null) {
            return false;
        }
        return ((Boolean) this.a.LIZIZ(new Function() { // from class: X.0wYd
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(((SupportSQLiteDatabase) obj).isDbLockedByCurrentThread());
            }
        })).booleanValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final boolean isReadOnly() {
        return ((Boolean) this.a.LIZIZ(new Function() { // from class: X.0wYe
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(((SupportSQLiteDatabase) obj).isReadOnly());
            }
        })).booleanValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final boolean isWriteAheadLoggingEnabled() {
        return ((Boolean) this.a.LIZIZ(new Function() { // from class: X.0wYU
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(((SupportSQLiteDatabase) obj).isWriteAheadLoggingEnabled());
            }
        })).booleanValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void setTransactionSuccessful() {
        SupportSQLiteDatabase supportSQLiteDatabaseLIZJ = this.a.LIZJ();
        if (supportSQLiteDatabaseLIZJ != null) {
            supportSQLiteDatabaseLIZJ.setTransactionSuccessful();
            return;
        }
        throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void endTransaction() {
        if (this.a.LIZJ() != null) {
            try {
                this.a.LIZJ().endTransaction();
                return;
            } finally {
                this.a.LIZ();
            }
        }
        throw new IllegalStateException("End transaction called but delegateDb is null");
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final boolean yieldIfContendedSafely() {
        return ((Boolean) this.a.LIZIZ(new C1789430wYc())).booleanValue();
    }

    public C1789310wYQ(C1787610wVg c1787610wVg) {
        this.a = c1787610wVg;
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final SupportSQLiteStatement compileStatement(String str) {
        return new C1785290wRw(str, this.a);
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void execSQL(final String str) {
        this.a.LIZIZ(new Function() { // from class: X.0wYh
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                ((SupportSQLiteDatabase) obj).execSQL(str);
                return null;
            }
        });
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void setForeignKeyConstraintsEnabled(final boolean z) {
        this.a.LIZIZ(new Function() { // from class: X.0wYk
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                ((SupportSQLiteDatabase) obj).setForeignKeyConstraintsEnabled(z);
                return null;
            }
        });
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void setLocale(final Locale locale) {
        this.a.LIZIZ(new Function() { // from class: X.0wYf
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                ((SupportSQLiteDatabase) obj).setLocale(locale);
                return null;
            }
        });
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void setMaxSqlCacheSize(final int i) {
        this.a.LIZIZ(new Function() { // from class: X.0wYm
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                ((SupportSQLiteDatabase) obj).setMaxSqlCacheSize(i);
                return null;
            }
        });
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void setPageSize(final long j) {
        this.a.LIZIZ(new Function() { // from class: X.0wYj
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                ((SupportSQLiteDatabase) obj).setPageSize(j);
                return null;
            }
        });
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void setVersion(final int i) {
        this.a.LIZIZ(new Function() { // from class: X.0wYi
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                ((SupportSQLiteDatabase) obj).setVersion(i);
                return null;
            }
        });
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void beginTransactionWithListener(SQLiteTransactionListener sQLiteTransactionListener) {
        try {
            this.a.LIZLLL().beginTransactionWithListener(sQLiteTransactionListener);
        } catch (Throwable th) {
            this.a.LIZ();
            throw th;
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener sQLiteTransactionListener) {
        try {
            this.a.LIZLLL().beginTransactionWithListenerNonExclusive(sQLiteTransactionListener);
        } catch (Throwable th) {
            this.a.LIZ();
            throw th;
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final boolean needUpgrade(final int i) {
        return ((Boolean) this.a.LIZIZ(new Function() { // from class: X.0wYa
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(((SupportSQLiteDatabase) obj).needUpgrade(i));
            }
        })).booleanValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final long setMaximumSize(final long j) {
        return ((Long) this.a.LIZIZ(new Function() { // from class: X.0wYX
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((SupportSQLiteDatabase) obj).setMaximumSize(j));
            }
        })).longValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final boolean yieldIfContendedSafely(long j) {
        return ((Boolean) this.a.LIZIZ(new C1789430wYc())).booleanValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final Cursor query(String str) {
        try {
            return new C1788890wXk(this.a.LIZLLL().query(str), this.a);
        } catch (Throwable th) {
            this.a.LIZ();
            throw th;
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final Cursor query(SupportSQLiteQuery supportSQLiteQuery) {
        try {
            return new C1788890wXk(this.a.LIZLLL().query(supportSQLiteQuery), this.a);
        } catch (Throwable th) {
            this.a.LIZ();
            throw th;
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void execSQL(final String str, final Object[] objArr) {
        this.a.LIZIZ(new Function() { // from class: X.0wYb
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                ((SupportSQLiteDatabase) obj).execSQL(str, objArr);
                return null;
            }
        });
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final Cursor query(SupportSQLiteQuery supportSQLiteQuery, CancellationSignal cancellationSignal) {
        try {
            return new C1788890wXk(this.a.LIZLLL().query(supportSQLiteQuery, cancellationSignal), this.a);
        } catch (Throwable th) {
            this.a.LIZ();
            throw th;
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final Cursor query(String str, Object[] objArr) {
        try {
            return new C1788890wXk(this.a.LIZLLL().query(str, objArr), this.a);
        } catch (Throwable th) {
            this.a.LIZ();
            throw th;
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final int delete(final String str, final String str2, final Object[] objArr) {
        return ((Integer) this.a.LIZIZ(new Function() { // from class: X.0wYS
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((SupportSQLiteDatabase) obj).delete(str, str2, objArr));
            }
        })).intValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final long insert(final String str, final int i, final ContentValues contentValues) {
        return ((Long) this.a.LIZIZ(new Function() { // from class: X.0wYT
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((SupportSQLiteDatabase) obj).insert(str, i, contentValues));
            }
        })).longValue();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final int update(final String str, final int i, final ContentValues contentValues, final String str2, final Object[] objArr) {
        return ((Integer) this.a.LIZIZ(new Function() { // from class: X.0wYR
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((SupportSQLiteDatabase) obj).update(str, i, contentValues, str2, objArr));
            }
        })).intValue();
    }
}
