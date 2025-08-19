package X;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.bytedance.android.shopping.store.repository.searchhistorydb.StoreSearchHistoryDatabase;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* renamed from: X.0wTI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1786130wTI implements InterfaceC612910NuA {
    public final RoomDatabase LIZ;
    public final C1786140wTJ LIZIZ;
    public final C1786170wTM LIZJ = new Object() { // from class: X.0wTM
    };
    public final C1786160wTL LIZLLL;
    public final C1786150wTK LJ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wTM] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wTJ] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wTL] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wTK] */
    public C1786130wTI(final StoreSearchHistoryDatabase storeSearchHistoryDatabase) {
        this.LIZ = storeSearchHistoryDatabase;
        this.LIZIZ = new EntityInsertionAdapter<C614440Nwd>(storeSearchHistoryDatabase) { // from class: X.0wTJ
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "INSERT OR ABORT INTO `store_search_history` (`id`,`user_id`,`store_id`,`key_word`,`time_stamp`) VALUES (nullif(?, 0),?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C614440Nwd c614440Nwd) {
                Long lValueOf;
                C614440Nwd c614440Nwd2 = c614440Nwd;
                supportSQLiteStatement.bindLong(1, c614440Nwd2.LIZ);
                String str = c614440Nwd2.LIZIZ;
                if (str == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, str);
                }
                String str2 = c614440Nwd2.LIZJ;
                if (str2 == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, str2);
                }
                String str3 = c614440Nwd2.LIZLLL;
                if (str3 == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, str3);
                }
                C1786170wTM c1786170wTM = this.LIZ.LIZJ;
                Date date = c614440Nwd2.LJ;
                c1786170wTM.getClass();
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
        this.LIZLLL = new EntityDeletionOrUpdateAdapter<C614440Nwd>(storeSearchHistoryDatabase) { // from class: X.0wTL
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM `store_search_history` WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C614440Nwd c614440Nwd) {
                supportSQLiteStatement.bindLong(1, c614440Nwd.LIZ);
            }
        };
        this.LJ = new EntityDeletionOrUpdateAdapter<C614440Nwd>(storeSearchHistoryDatabase) { // from class: X.0wTK
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "UPDATE OR ABORT `store_search_history` SET `id` = ?,`user_id` = ?,`store_id` = ?,`key_word` = ?,`time_stamp` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C614440Nwd c614440Nwd) {
                Long lValueOf;
                C614440Nwd c614440Nwd2 = c614440Nwd;
                supportSQLiteStatement.bindLong(1, c614440Nwd2.LIZ);
                String str = c614440Nwd2.LIZIZ;
                if (str == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, str);
                }
                String str2 = c614440Nwd2.LIZJ;
                if (str2 == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, str2);
                }
                String str3 = c614440Nwd2.LIZLLL;
                if (str3 == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, str3);
                }
                C1786170wTM c1786170wTM = this.LIZ.LIZJ;
                Date date = c614440Nwd2.LJ;
                c1786170wTM.getClass();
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
                supportSQLiteStatement.bindLong(6, c614440Nwd2.LIZ);
            }
        };
    }

    @Override // X.InterfaceC612910NuA
    public final int LIZIZ(C614440Nwd c614440Nwd) {
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            int iHandle = handle(c614440Nwd);
            this.LIZ.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.InterfaceC612910NuA
    public final int LIZJ(C614440Nwd c614440Nwd) {
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            int iHandle = handle(c614440Nwd);
            this.LIZ.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.InterfaceC612910NuA
    public final long LIZLLL(C614440Nwd c614440Nwd) {
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            long jInsertAndReturnId = insertAndReturnId(c614440Nwd);
            this.LIZ.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.LIZ.endTransaction();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC612910NuA
    public final List<C614440Nwd> LIZ(String str, String str2) {
        String string;
        String string2;
        String string3;
        Date date;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM store_search_history WHERE user_id = ? and store_id = ? order by time_stamp", 2);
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
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "store_id");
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
                arrayList.add(new C614440Nwd(j, string, string2, string3, date));
                str3 = null;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }
}
