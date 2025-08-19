package X;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.ss.android.ugc.aweme.search.common.db.ECSearchHistoryDatabase;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* renamed from: X.0wTN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1786180wTN implements C0OBL {
    public final RoomDatabase LIZ;
    public final C1786190wTO LIZIZ;
    public final C1786230wTS LIZJ = new Object() { // from class: X.0wTS
    };
    public final C1786210wTQ LIZLLL;
    public final C1786200wTP LJ;
    public final C1786220wTR LJFF;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wTS] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wTO] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wTQ] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wTP] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wTR] */
    public C1786180wTN(final ECSearchHistoryDatabase eCSearchHistoryDatabase) {
        this.LIZ = eCSearchHistoryDatabase;
        this.LIZIZ = new EntityInsertionAdapter<C0OBI>(eCSearchHistoryDatabase) { // from class: X.0wTO
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "INSERT OR ABORT INTO `search_history` (`id`,`user_id`,`source_id`,`key_word`,`time_stamp`) VALUES (nullif(?, 0),?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C0OBI c0obi) {
                Long lValueOf;
                C0OBI c0obi2 = c0obi;
                supportSQLiteStatement.bindLong(1, c0obi2.LIZ);
                String str = c0obi2.LIZIZ;
                if (str == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, str);
                }
                String str2 = c0obi2.LIZJ;
                if (str2 == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, str2);
                }
                String str3 = c0obi2.LIZLLL;
                if (str3 == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, str3);
                }
                C1786230wTS c1786230wTS = this.LIZ.LIZJ;
                Date date = c0obi2.LJ;
                c1786230wTS.getClass();
                if (date != null) {
                    lValueOf = Long.valueOf(date.getTime());
                } else {
                    lValueOf = null;
                }
                if (lValueOf == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindLong(5, lValueOf.longValue());
                }
            }
        };
        this.LIZLLL = new EntityDeletionOrUpdateAdapter<C0OBI>(eCSearchHistoryDatabase) { // from class: X.0wTQ
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM `search_history` WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C0OBI c0obi) {
                supportSQLiteStatement.bindLong(1, c0obi.LIZ);
            }
        };
        this.LJ = new EntityDeletionOrUpdateAdapter<C0OBI>(eCSearchHistoryDatabase) { // from class: X.0wTP
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "UPDATE OR ABORT `search_history` SET `id` = ?,`user_id` = ?,`source_id` = ?,`key_word` = ?,`time_stamp` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C0OBI c0obi) {
                Long lValueOf;
                C0OBI c0obi2 = c0obi;
                supportSQLiteStatement.bindLong(1, c0obi2.LIZ);
                String str = c0obi2.LIZIZ;
                if (str == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, str);
                }
                String str2 = c0obi2.LIZJ;
                if (str2 == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, str2);
                }
                String str3 = c0obi2.LIZLLL;
                if (str3 == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, str3);
                }
                C1786230wTS c1786230wTS = this.LIZ.LIZJ;
                Date date = c0obi2.LJ;
                c1786230wTS.getClass();
                if (date != null) {
                    lValueOf = Long.valueOf(date.getTime());
                } else {
                    lValueOf = null;
                }
                if (lValueOf == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindLong(5, lValueOf.longValue());
                }
                supportSQLiteStatement.bindLong(6, c0obi2.LIZ);
            }
        };
        this.LJFF = new SharedSQLiteStatement(eCSearchHistoryDatabase) { // from class: X.0wTR
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM search_history WHERE user_id = ? and source_id = ?";
            }
        };
    }

    @Override // X.C0OBL
    public final long LIZJ(C0OBI c0obi) {
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            long jInsertAndReturnId = insertAndReturnId(c0obi);
            this.LIZ.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.C0OBL
    public final int LIZLLL(C0OBI c0obi) {
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            int iHandle = handle(c0obi);
            this.LIZ.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.C0OBL
    public final int LJ(C0OBI c0obi) {
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            int iHandle = handle(c0obi);
            this.LIZ.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.C0OBL
    public final int LIZIZ(String str, String str2) {
        this.LIZ.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, str);
        }
        if (str2 == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, str2);
        }
        this.LIZ.beginTransaction();
        try {
            int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
            this.LIZ.setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            this.LIZ.endTransaction();
            release(supportSQLiteStatementAcquire);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0OBL
    public final List<C0OBI> LIZ(String str, String str2) {
        String string;
        String string2;
        String string3;
        Date date;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM search_history WHERE user_id = ? and source_id = ? order by time_stamp", 2);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        if (str2 == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, str2);
        }
        this.LIZ.assertNotSuspendingTransaction();
        String str3 = null;
        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "user_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "source_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "key_word");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_stamp");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                long j = cursorQuery.getLong(columnIndexOrThrow);
                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                    string = str3;
                } else {
                    string = cursorQuery.getString(columnIndexOrThrow2);
                }
                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                    string2 = str3;
                } else {
                    string2 = cursorQuery.getString(columnIndexOrThrow3);
                }
                if (cursorQuery.isNull(columnIndexOrThrow4)) {
                    string3 = str3;
                } else {
                    string3 = cursorQuery.getString(columnIndexOrThrow4);
                }
                Long lValueOf = str3;
                if (!cursorQuery.isNull(columnIndexOrThrow5)) {
                    lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow5));
                }
                getClass();
                if (lValueOf == 0) {
                    date = null;
                } else {
                    date = new Date(lValueOf.longValue());
                }
                arrayList.add(new C0OBI(j, string, string2, string3, date));
                str3 = null;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }
}
