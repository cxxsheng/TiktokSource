package X;

import android.database.Cursor;
import androidx.collection.RenamedLongSparseArray;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.0wZK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1789870wZK extends AbstractC1789980wZV {
    public final RoomDatabase LIZ;
    public final C1790030wZa LIZIZ;
    public final C1789920wZP LIZJ;
    public final C1789930wZQ LIZLLL;
    public final C1789940wZR LJ;
    public final C1789950wZS LJFF;
    public final C1789960wZT LJI;
    public final C1789970wZU LJII;

    @Override // X.AbstractC1789980wZV
    public final int LJIJJLI() {
        int i = 0;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT count(*) FROM pz_journals", 0);
        this.LIZ.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst()) {
                i = cursorQuery.getInt(0);
            }
            return i;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // X.InterfaceC1789800wZD
    public final long LIZLLL(InterfaceC348701Gw interfaceC348701Gw) {
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            long jInsertAndReturnId = insertAndReturnId(interfaceC348701Gw);
            this.LIZ.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.AbstractC1789980wZV
    public final void LJIIJ(int i) {
        this.LIZ.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        supportSQLiteStatementAcquire.bindLong(1, i);
        this.LIZ.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.LIZ.setTransactionSuccessful();
        } finally {
            this.LIZ.endTransaction();
            release(supportSQLiteStatementAcquire);
        }
    }

    @Override // X.AbstractC1789980wZV
    public final void LJIIL(long j) {
        this.LIZ.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        supportSQLiteStatementAcquire.bindLong(1, j);
        this.LIZ.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.LIZ.setTransactionSuccessful();
        } finally {
            this.LIZ.endTransaction();
            release(supportSQLiteStatementAcquire);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wZa] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wZP] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wZQ] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0wZR] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0wZS] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0wZT] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0wZU] */
    public C1789870wZK(final RoomDatabase roomDatabase) {
        this.LIZ = roomDatabase;
        this.LIZIZ = new EntityInsertionAdapter<C1790010wZY>(roomDatabase) { // from class: X.0wZa
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "INSERT OR ABORT INTO `pz_journals` (`id`,`component_id`,`component_type`,`uid`,`domain`,`time_of_show`,`time_of_hide`,`time_of_consume`) VALUES (?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1790010wZY c1790010wZY) {
                C1790010wZY c1790010wZY2 = c1790010wZY;
                Long l = c1790010wZY2.LIZ;
                if (l == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindLong(1, l.longValue());
                }
                String str = c1790010wZY2.LIZIZ;
                if (str == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, str);
                }
                String str2 = c1790010wZY2.LIZJ;
                if (str2 == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, str2);
                }
                String str3 = c1790010wZY2.LIZLLL;
                if (str3 == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, str3);
                }
                String str4 = c1790010wZY2.LJ;
                if (str4 == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, str4);
                }
                supportSQLiteStatement.bindLong(6, c1790010wZY2.LJFF);
                supportSQLiteStatement.bindLong(7, c1790010wZY2.LJI);
                supportSQLiteStatement.bindLong(8, c1790010wZY2.LJII);
            }
        };
        new EntityDeletionOrUpdateAdapter<C1790010wZY>(roomDatabase) { // from class: X.0wZL
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM `pz_journals` WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1790010wZY c1790010wZY) {
                Long l = c1790010wZY.LIZ;
                if (l == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindLong(1, l.longValue());
                }
            }
        };
        new EntityDeletionOrUpdateAdapter<C1790010wZY>(roomDatabase) { // from class: X.0wZb
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "UPDATE OR ABORT `pz_journals` SET `id` = ?,`component_id` = ?,`component_type` = ?,`uid` = ?,`domain` = ?,`time_of_show` = ?,`time_of_hide` = ?,`time_of_consume` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1790010wZY c1790010wZY) {
                C1790010wZY c1790010wZY2 = c1790010wZY;
                Long l = c1790010wZY2.LIZ;
                if (l == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindLong(1, l.longValue());
                }
                String str = c1790010wZY2.LIZIZ;
                if (str == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, str);
                }
                String str2 = c1790010wZY2.LIZJ;
                if (str2 == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, str2);
                }
                String str3 = c1790010wZY2.LIZLLL;
                if (str3 == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, str3);
                }
                String str4 = c1790010wZY2.LJ;
                if (str4 == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, str4);
                }
                supportSQLiteStatement.bindLong(6, c1790010wZY2.LJFF);
                supportSQLiteStatement.bindLong(7, c1790010wZY2.LJI);
                supportSQLiteStatement.bindLong(8, c1790010wZY2.LJII);
                Long l2 = c1790010wZY2.LIZ;
                if (l2 == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindLong(9, l2.longValue());
                }
            }
        };
        this.LIZJ = new SharedSQLiteStatement(roomDatabase) { // from class: X.0wZP
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "UPDATE pz_journals SET time_of_hide = ? WHERE id = ?";
            }
        };
        this.LIZLLL = new SharedSQLiteStatement(roomDatabase) { // from class: X.0wZQ
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "UPDATE pz_journals SET time_of_consume = ? WHERE id = ?";
            }
        };
        this.LJ = new SharedSQLiteStatement(roomDatabase) { // from class: X.0wZR
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM pz_journals WHERE id IN (SELECT id FROM pz_journals ORDER BY time_of_show LIMIT ?)";
            }
        };
        this.LJFF = new SharedSQLiteStatement(roomDatabase) { // from class: X.0wZS
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM pz_journals WHERE time_of_show < ?";
            }
        };
        this.LJI = new SharedSQLiteStatement(roomDatabase) { // from class: X.0wZT
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM pz_journals WHERE id IN (SELECT id FROM pz_journals WHERE domain = ? ORDER BY time_of_show LIMIT ?)";
            }
        };
        this.LJII = new SharedSQLiteStatement(roomDatabase) { // from class: X.0wZU
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM pz_journals WHERE time_of_show < ? AND domain = ?";
            }
        };
        new SharedSQLiteStatement(roomDatabase) { // from class: X.0wZM
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM pz_journals WHERE domain = ?";
            }
        };
        new SharedSQLiteStatement(roomDatabase) { // from class: X.0wZN
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM pz_journals";
            }
        };
        new SharedSQLiteStatement(roomDatabase) { // from class: X.0wZO
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM pz_journals WHERE id = ?";
            }
        };
    }

    public final void LJJI(RenamedLongSparseArray<HashSet<C1789090wY4>> renamedLongSparseArray) {
        HashSet<C1789090wY4> hashSet;
        Long lValueOf;
        String string;
        if (renamedLongSparseArray.isEmpty()) {
            return;
        }
        if (renamedLongSparseArray.size() > 999) {
            RenamedLongSparseArray<HashSet<C1789090wY4>> renamedLongSparseArray2 = new RenamedLongSparseArray<>(999);
            int size = renamedLongSparseArray.size();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                renamedLongSparseArray2.put(renamedLongSparseArray.keyAt(i), renamedLongSparseArray.valueAt(i));
                i++;
                i2++;
                if (i2 == 999) {
                    LJJI(renamedLongSparseArray2);
                    renamedLongSparseArray2 = new RenamedLongSparseArray<>(999);
                    i2 = 0;
                }
            }
            if (i2 > 0) {
                LJJI(renamedLongSparseArray2);
                return;
            }
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `id`,`journal_id`,`tag` FROM `pz_journal_c_tags` WHERE `journal_id` IN (");
        int size2 = renamedLongSparseArray.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size2);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size2);
        int i3 = 1;
        for (int i4 = 0; i4 < renamedLongSparseArray.size(); i4++) {
            roomSQLiteQueryAcquire.bindLong(i3, renamedLongSparseArray.keyAt(i4));
            i3++;
        }
        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "journal_id");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                if (!cursorQuery.isNull(columnIndex) && (hashSet = renamedLongSparseArray.get(cursorQuery.getLong(columnIndex))) != null) {
                    if (cursorQuery.isNull(0)) {
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(cursorQuery.getLong(0));
                    }
                    long j = cursorQuery.getLong(1);
                    if (cursorQuery.isNull(2)) {
                        string = null;
                    } else {
                        string = cursorQuery.getString(2);
                    }
                    hashSet.add(new C1789090wY4(j, lValueOf, string));
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    public final void LJJIFFI(RenamedLongSparseArray<HashSet<C1789140wY9>> renamedLongSparseArray) {
        HashSet<C1789140wY9> hashSet;
        Long lValueOf;
        String string;
        if (renamedLongSparseArray.isEmpty()) {
            return;
        }
        if (renamedLongSparseArray.size() > 999) {
            RenamedLongSparseArray<HashSet<C1789140wY9>> renamedLongSparseArray2 = new RenamedLongSparseArray<>(999);
            int size = renamedLongSparseArray.size();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                renamedLongSparseArray2.put(renamedLongSparseArray.keyAt(i), renamedLongSparseArray.valueAt(i));
                i++;
                i2++;
                if (i2 == 999) {
                    LJJIFFI(renamedLongSparseArray2);
                    renamedLongSparseArray2 = new RenamedLongSparseArray<>(999);
                    i2 = 0;
                }
            }
            if (i2 > 0) {
                LJJIFFI(renamedLongSparseArray2);
                return;
            }
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `id`,`journal_id`,`tag` FROM `pz_journal_s_tags` WHERE `journal_id` IN (");
        int size2 = renamedLongSparseArray.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size2);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size2);
        int i3 = 1;
        for (int i4 = 0; i4 < renamedLongSparseArray.size(); i4++) {
            roomSQLiteQueryAcquire.bindLong(i3, renamedLongSparseArray.keyAt(i4));
            i3++;
        }
        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "journal_id");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                if (!cursorQuery.isNull(columnIndex) && (hashSet = renamedLongSparseArray.get(cursorQuery.getLong(columnIndex))) != null) {
                    if (cursorQuery.isNull(0)) {
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(cursorQuery.getLong(0));
                    }
                    long j = cursorQuery.getLong(1);
                    if (cursorQuery.isNull(2)) {
                        string = null;
                    } else {
                        string = cursorQuery.getString(2);
                    }
                    hashSet.add(new C1789140wY9(j, lValueOf, string));
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1789980wZV
    public final List LJIILJJIL(SimpleSQLiteQuery simpleSQLiteQuery) {
        Object c1790010wZY;
        HashSet<C1789140wY9> hashSet;
        Long lValueOf;
        String string;
        String string2;
        String string3;
        String string4;
        long j;
        long j2;
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            HashSet<C1789090wY4> hashSet2 = null;
            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, true, null);
            try {
                int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "id");
                int columnIndex2 = CursorUtil.getColumnIndex(cursorQuery, "component_id");
                int columnIndex3 = CursorUtil.getColumnIndex(cursorQuery, "component_type");
                int columnIndex4 = CursorUtil.getColumnIndex(cursorQuery, "uid");
                int columnIndex5 = CursorUtil.getColumnIndex(cursorQuery, "domain");
                int columnIndex6 = CursorUtil.getColumnIndex(cursorQuery, "time_of_show");
                int columnIndex7 = CursorUtil.getColumnIndex(cursorQuery, "time_of_hide");
                int columnIndex8 = CursorUtil.getColumnIndex(cursorQuery, "time_of_consume");
                RenamedLongSparseArray<HashSet<C1789090wY4>> renamedLongSparseArray = new RenamedLongSparseArray<>();
                RenamedLongSparseArray<HashSet<C1789140wY9>> renamedLongSparseArray2 = new RenamedLongSparseArray<>();
                while (cursorQuery.moveToNext()) {
                    if (!cursorQuery.isNull(columnIndex)) {
                        long j3 = cursorQuery.getLong(columnIndex);
                        if (renamedLongSparseArray.get(j3) == null) {
                            renamedLongSparseArray.put(j3, new HashSet<>());
                        }
                    }
                    if (!cursorQuery.isNull(columnIndex)) {
                        long j4 = cursorQuery.getLong(columnIndex);
                        if (renamedLongSparseArray2.get(j4) == null) {
                            renamedLongSparseArray2.put(j4, new HashSet<>());
                        }
                    }
                }
                int i = -1;
                cursorQuery.moveToPosition(-1);
                LJJI(renamedLongSparseArray);
                LJJIFFI(renamedLongSparseArray2);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    if ((columnIndex != i && !cursorQuery.isNull(columnIndex)) || ((columnIndex2 != i && !cursorQuery.isNull(columnIndex2)) || ((columnIndex3 != i && !cursorQuery.isNull(columnIndex3)) || ((columnIndex4 != i && !cursorQuery.isNull(columnIndex4)) || ((columnIndex5 != i && !cursorQuery.isNull(columnIndex5)) || ((columnIndex6 != i && !cursorQuery.isNull(columnIndex6)) || ((columnIndex7 != i && !cursorQuery.isNull(columnIndex7)) || (columnIndex8 != i && !cursorQuery.isNull(columnIndex8))))))))) {
                        if (columnIndex != i && !cursorQuery.isNull(columnIndex)) {
                            lValueOf = Long.valueOf(cursorQuery.getLong(columnIndex));
                        } else {
                            lValueOf = hashSet2;
                        }
                        if (columnIndex2 != i && !cursorQuery.isNull(columnIndex2)) {
                            string = cursorQuery.getString(columnIndex2);
                        } else {
                            string = hashSet2;
                        }
                        if (columnIndex3 != i && !cursorQuery.isNull(columnIndex3)) {
                            string2 = cursorQuery.getString(columnIndex3);
                        } else {
                            string2 = hashSet2;
                        }
                        if (columnIndex4 != i && !cursorQuery.isNull(columnIndex4)) {
                            string3 = cursorQuery.getString(columnIndex4);
                        } else {
                            string3 = hashSet2;
                        }
                        if (columnIndex5 != i && !cursorQuery.isNull(columnIndex5)) {
                            string4 = cursorQuery.getString(columnIndex5);
                        } else {
                            string4 = hashSet2;
                        }
                        long j5 = 0;
                        if (columnIndex6 == i) {
                            j = 0;
                        } else {
                            j = cursorQuery.getLong(columnIndex6);
                        }
                        if (columnIndex7 == i) {
                            j2 = 0;
                        } else {
                            j2 = cursorQuery.getLong(columnIndex7);
                        }
                        if (columnIndex8 != i) {
                            j5 = cursorQuery.getLong(columnIndex8);
                        }
                        c1790010wZY = new C1790010wZY(lValueOf, string, string2, string3, string4, j, j2, j5);
                    } else {
                        c1790010wZY = hashSet2;
                    }
                    if (!cursorQuery.isNull(columnIndex)) {
                        hashSet2 = renamedLongSparseArray.get(cursorQuery.getLong(columnIndex));
                    }
                    if (hashSet2 == null) {
                        hashSet2 = new HashSet<>();
                    }
                    if (!cursorQuery.isNull(columnIndex)) {
                        hashSet = renamedLongSparseArray2.get(cursorQuery.getLong(columnIndex));
                    } else {
                        hashSet = null;
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                    }
                    arrayList.add(new C1789860wZJ(c1790010wZY, hashSet2, hashSet));
                    hashSet2 = null;
                    i = -1;
                }
                this.LIZ.setTransactionSuccessful();
                return arrayList;
            } finally {
                cursorQuery.close();
            }
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.AbstractC1789980wZV
    public final void LJIIJJI(int i, String str) {
        this.LIZ.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, str);
        }
        supportSQLiteStatementAcquire.bindLong(2, i);
        this.LIZ.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.LIZ.setTransactionSuccessful();
        } finally {
            this.LIZ.endTransaction();
            release(supportSQLiteStatementAcquire);
        }
    }

    @Override // X.AbstractC1789980wZV
    public final void LJIILIIL(long j, String str) {
        this.LIZ.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        supportSQLiteStatementAcquire.bindLong(1, j);
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, str);
        }
        this.LIZ.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.LIZ.setTransactionSuccessful();
        } finally {
            this.LIZ.endTransaction();
            release(supportSQLiteStatementAcquire);
        }
    }

    @Override // X.AbstractC1789980wZV
    public final int LJIL(long j, long j2) {
        this.LIZ.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        supportSQLiteStatementAcquire.bindLong(1, j2);
        supportSQLiteStatementAcquire.bindLong(2, j);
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

    @Override // X.AbstractC1789980wZV
    public final int LJJ(long j, long j2) {
        this.LIZ.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        supportSQLiteStatementAcquire.bindLong(1, j2);
        supportSQLiteStatementAcquire.bindLong(2, j);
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

    @Override // X.AbstractC1789980wZV
    public final List LJIILL(long j, String str) {
        Long lValueOf;
        String string;
        String string2;
        String string3;
        String string4;
        C1790010wZY c1790010wZY;
        HashSet<C1789090wY4> hashSet;
        HashSet<C1789140wY9> hashSet2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM pz_journals WHERE component_id = ? AND time_of_show >= ? ORDER BY time_of_show", 2);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        roomSQLiteQueryAcquire.bindLong(2, j);
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, true, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_id");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_type");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "domain");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_show");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_hide");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_consume");
                RenamedLongSparseArray<HashSet<C1789090wY4>> renamedLongSparseArray = new RenamedLongSparseArray<>();
                RenamedLongSparseArray<HashSet<C1789140wY9>> renamedLongSparseArray2 = new RenamedLongSparseArray<>();
                while (cursorQuery.moveToNext()) {
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        long j2 = cursorQuery.getLong(columnIndexOrThrow);
                        if (renamedLongSparseArray.get(j2) == null) {
                            renamedLongSparseArray.put(j2, new HashSet<>());
                        }
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        long j3 = cursorQuery.getLong(columnIndexOrThrow);
                        if (renamedLongSparseArray2.get(j3) == null) {
                            renamedLongSparseArray2.put(j3, new HashSet<>());
                        }
                    }
                }
                cursorQuery.moveToPosition(-1);
                LJJI(renamedLongSparseArray);
                LJJIFFI(renamedLongSparseArray2);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    if (cursorQuery.isNull(columnIndexOrThrow) && cursorQuery.isNull(columnIndexOrThrow2) && cursorQuery.isNull(columnIndexOrThrow3) && cursorQuery.isNull(columnIndexOrThrow4) && cursorQuery.isNull(columnIndexOrThrow5) && cursorQuery.isNull(columnIndexOrThrow6) && cursorQuery.isNull(columnIndexOrThrow7) && cursorQuery.isNull(columnIndexOrThrow8)) {
                        c1790010wZY = null;
                    } else {
                        if (cursorQuery.isNull(columnIndexOrThrow)) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow));
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow2)) {
                            string = null;
                        } else {
                            string = cursorQuery.getString(columnIndexOrThrow2);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow3)) {
                            string2 = null;
                        } else {
                            string2 = cursorQuery.getString(columnIndexOrThrow3);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow4)) {
                            string3 = null;
                        } else {
                            string3 = cursorQuery.getString(columnIndexOrThrow4);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow5)) {
                            string4 = null;
                        } else {
                            string4 = cursorQuery.getString(columnIndexOrThrow5);
                        }
                        c1790010wZY = new C1790010wZY(lValueOf, string, string2, string3, string4, cursorQuery.getLong(columnIndexOrThrow6), cursorQuery.getLong(columnIndexOrThrow7), cursorQuery.getLong(columnIndexOrThrow8));
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        hashSet = renamedLongSparseArray.get(cursorQuery.getLong(columnIndexOrThrow));
                    } else {
                        hashSet = null;
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        hashSet2 = renamedLongSparseArray2.get(cursorQuery.getLong(columnIndexOrThrow));
                    } else {
                        hashSet2 = null;
                    }
                    if (hashSet2 == null) {
                        hashSet2 = new HashSet<>();
                    }
                    arrayList.add(new C1789860wZJ(c1790010wZY, hashSet, hashSet2));
                }
                this.LIZ.setTransactionSuccessful();
                return arrayList;
            } finally {
                cursorQuery.close();
                roomSQLiteQueryAcquire.release();
            }
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.AbstractC1789980wZV
    public final void LJIIIZ(int i, long j, String str) {
        this.LIZ.beginTransaction();
        try {
            super.LJIIIZ(i, j, str);
            this.LIZ.setTransactionSuccessful();
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.AbstractC1789980wZV
    public final List LJIILLIIL(long j, String str, String str2) {
        Long lValueOf;
        String string;
        String string2;
        String string3;
        String string4;
        C1790010wZY c1790010wZY;
        HashSet<C1789090wY4> hashSet;
        HashSet<C1789140wY9> hashSet2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM pz_journals WHERE component_id = ? AND uid = ? AND time_of_show >= ? ORDER BY time_of_show", 3);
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
        roomSQLiteQueryAcquire.bindLong(3, j);
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, true, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_id");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_type");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "domain");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_show");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_hide");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_consume");
                RenamedLongSparseArray<HashSet<C1789090wY4>> renamedLongSparseArray = new RenamedLongSparseArray<>();
                RenamedLongSparseArray<HashSet<C1789140wY9>> renamedLongSparseArray2 = new RenamedLongSparseArray<>();
                while (cursorQuery.moveToNext()) {
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        long j2 = cursorQuery.getLong(columnIndexOrThrow);
                        if (renamedLongSparseArray.get(j2) == null) {
                            renamedLongSparseArray.put(j2, new HashSet<>());
                        }
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        long j3 = cursorQuery.getLong(columnIndexOrThrow);
                        if (renamedLongSparseArray2.get(j3) == null) {
                            renamedLongSparseArray2.put(j3, new HashSet<>());
                        }
                    }
                }
                cursorQuery.moveToPosition(-1);
                LJJI(renamedLongSparseArray);
                LJJIFFI(renamedLongSparseArray2);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    if (cursorQuery.isNull(columnIndexOrThrow) && cursorQuery.isNull(columnIndexOrThrow2) && cursorQuery.isNull(columnIndexOrThrow3) && cursorQuery.isNull(columnIndexOrThrow4) && cursorQuery.isNull(columnIndexOrThrow5) && cursorQuery.isNull(columnIndexOrThrow6) && cursorQuery.isNull(columnIndexOrThrow7) && cursorQuery.isNull(columnIndexOrThrow8)) {
                        c1790010wZY = null;
                    } else {
                        if (cursorQuery.isNull(columnIndexOrThrow)) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow));
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow2)) {
                            string = null;
                        } else {
                            string = cursorQuery.getString(columnIndexOrThrow2);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow3)) {
                            string2 = null;
                        } else {
                            string2 = cursorQuery.getString(columnIndexOrThrow3);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow4)) {
                            string3 = null;
                        } else {
                            string3 = cursorQuery.getString(columnIndexOrThrow4);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow5)) {
                            string4 = null;
                        } else {
                            string4 = cursorQuery.getString(columnIndexOrThrow5);
                        }
                        c1790010wZY = new C1790010wZY(lValueOf, string, string2, string3, string4, cursorQuery.getLong(columnIndexOrThrow6), cursorQuery.getLong(columnIndexOrThrow7), cursorQuery.getLong(columnIndexOrThrow8));
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        hashSet = renamedLongSparseArray.get(cursorQuery.getLong(columnIndexOrThrow));
                    } else {
                        hashSet = null;
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        hashSet2 = renamedLongSparseArray2.get(cursorQuery.getLong(columnIndexOrThrow));
                    } else {
                        hashSet2 = null;
                    }
                    if (hashSet2 == null) {
                        hashSet2 = new HashSet<>();
                    }
                    arrayList.add(new C1789860wZJ(c1790010wZY, hashSet, hashSet2));
                }
                this.LIZ.setTransactionSuccessful();
                return arrayList;
            } finally {
                cursorQuery.close();
                roomSQLiteQueryAcquire.release();
            }
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.AbstractC1789980wZV
    public final List LJIIZILJ(int i, long j, String str) {
        Long lValueOf;
        String string;
        String string2;
        String string3;
        String string4;
        C1790010wZY c1790010wZY;
        HashSet<C1789090wY4> hashSet;
        HashSet<C1789140wY9> hashSet2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM pz_journals WHERE component_id = ? AND time_of_show >= ? ORDER BY time_of_show DESC LIMIT ?", 3);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        roomSQLiteQueryAcquire.bindLong(2, j);
        roomSQLiteQueryAcquire.bindLong(3, i);
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, true, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_id");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_type");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "domain");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_show");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_hide");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_consume");
                RenamedLongSparseArray<HashSet<C1789090wY4>> renamedLongSparseArray = new RenamedLongSparseArray<>();
                RenamedLongSparseArray<HashSet<C1789140wY9>> renamedLongSparseArray2 = new RenamedLongSparseArray<>();
                while (cursorQuery.moveToNext()) {
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        long j2 = cursorQuery.getLong(columnIndexOrThrow);
                        if (renamedLongSparseArray.get(j2) == null) {
                            renamedLongSparseArray.put(j2, new HashSet<>());
                        }
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        long j3 = cursorQuery.getLong(columnIndexOrThrow);
                        if (renamedLongSparseArray2.get(j3) == null) {
                            renamedLongSparseArray2.put(j3, new HashSet<>());
                        }
                    }
                }
                cursorQuery.moveToPosition(-1);
                LJJI(renamedLongSparseArray);
                LJJIFFI(renamedLongSparseArray2);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    if (cursorQuery.isNull(columnIndexOrThrow) && cursorQuery.isNull(columnIndexOrThrow2) && cursorQuery.isNull(columnIndexOrThrow3) && cursorQuery.isNull(columnIndexOrThrow4) && cursorQuery.isNull(columnIndexOrThrow5) && cursorQuery.isNull(columnIndexOrThrow6) && cursorQuery.isNull(columnIndexOrThrow7) && cursorQuery.isNull(columnIndexOrThrow8)) {
                        c1790010wZY = null;
                    } else {
                        if (cursorQuery.isNull(columnIndexOrThrow)) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow));
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow2)) {
                            string = null;
                        } else {
                            string = cursorQuery.getString(columnIndexOrThrow2);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow3)) {
                            string2 = null;
                        } else {
                            string2 = cursorQuery.getString(columnIndexOrThrow3);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow4)) {
                            string3 = null;
                        } else {
                            string3 = cursorQuery.getString(columnIndexOrThrow4);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow5)) {
                            string4 = null;
                        } else {
                            string4 = cursorQuery.getString(columnIndexOrThrow5);
                        }
                        c1790010wZY = new C1790010wZY(lValueOf, string, string2, string3, string4, cursorQuery.getLong(columnIndexOrThrow6), cursorQuery.getLong(columnIndexOrThrow7), cursorQuery.getLong(columnIndexOrThrow8));
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        hashSet = renamedLongSparseArray.get(cursorQuery.getLong(columnIndexOrThrow));
                    } else {
                        hashSet = null;
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        hashSet2 = renamedLongSparseArray2.get(cursorQuery.getLong(columnIndexOrThrow));
                    } else {
                        hashSet2 = null;
                    }
                    if (hashSet2 == null) {
                        hashSet2 = new HashSet<>();
                    }
                    arrayList.add(new C1789860wZJ(c1790010wZY, hashSet, hashSet2));
                }
                this.LIZ.setTransactionSuccessful();
                return arrayList;
            } finally {
                cursorQuery.close();
                roomSQLiteQueryAcquire.release();
            }
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.AbstractC1789980wZV
    public final List LJIJI(int i, long j, String str) {
        Long lValueOf;
        String string;
        String string2;
        String string3;
        String string4;
        C1790010wZY c1790010wZY;
        HashSet<C1789090wY4> hashSet;
        HashSet<C1789140wY9> hashSet2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM pz_journals WHERE component_id = ? AND time_of_consume >= ? ORDER BY time_of_show DESC LIMIT ?", 3);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        roomSQLiteQueryAcquire.bindLong(2, j);
        roomSQLiteQueryAcquire.bindLong(3, i);
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, true, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_id");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_type");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "domain");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_show");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_hide");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_consume");
                RenamedLongSparseArray<HashSet<C1789090wY4>> renamedLongSparseArray = new RenamedLongSparseArray<>();
                RenamedLongSparseArray<HashSet<C1789140wY9>> renamedLongSparseArray2 = new RenamedLongSparseArray<>();
                while (cursorQuery.moveToNext()) {
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        long j2 = cursorQuery.getLong(columnIndexOrThrow);
                        if (renamedLongSparseArray.get(j2) == null) {
                            renamedLongSparseArray.put(j2, new HashSet<>());
                        }
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        long j3 = cursorQuery.getLong(columnIndexOrThrow);
                        if (renamedLongSparseArray2.get(j3) == null) {
                            renamedLongSparseArray2.put(j3, new HashSet<>());
                        }
                    }
                }
                cursorQuery.moveToPosition(-1);
                LJJI(renamedLongSparseArray);
                LJJIFFI(renamedLongSparseArray2);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    if (cursorQuery.isNull(columnIndexOrThrow) && cursorQuery.isNull(columnIndexOrThrow2) && cursorQuery.isNull(columnIndexOrThrow3) && cursorQuery.isNull(columnIndexOrThrow4) && cursorQuery.isNull(columnIndexOrThrow5) && cursorQuery.isNull(columnIndexOrThrow6) && cursorQuery.isNull(columnIndexOrThrow7) && cursorQuery.isNull(columnIndexOrThrow8)) {
                        c1790010wZY = null;
                    } else {
                        if (cursorQuery.isNull(columnIndexOrThrow)) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow));
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow2)) {
                            string = null;
                        } else {
                            string = cursorQuery.getString(columnIndexOrThrow2);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow3)) {
                            string2 = null;
                        } else {
                            string2 = cursorQuery.getString(columnIndexOrThrow3);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow4)) {
                            string3 = null;
                        } else {
                            string3 = cursorQuery.getString(columnIndexOrThrow4);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow5)) {
                            string4 = null;
                        } else {
                            string4 = cursorQuery.getString(columnIndexOrThrow5);
                        }
                        c1790010wZY = new C1790010wZY(lValueOf, string, string2, string3, string4, cursorQuery.getLong(columnIndexOrThrow6), cursorQuery.getLong(columnIndexOrThrow7), cursorQuery.getLong(columnIndexOrThrow8));
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        hashSet = renamedLongSparseArray.get(cursorQuery.getLong(columnIndexOrThrow));
                    } else {
                        hashSet = null;
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        hashSet2 = renamedLongSparseArray2.get(cursorQuery.getLong(columnIndexOrThrow));
                    } else {
                        hashSet2 = null;
                    }
                    if (hashSet2 == null) {
                        hashSet2 = new HashSet<>();
                    }
                    arrayList.add(new C1789860wZJ(c1790010wZY, hashSet, hashSet2));
                }
                this.LIZ.setTransactionSuccessful();
                return arrayList;
            } finally {
                cursorQuery.close();
                roomSQLiteQueryAcquire.release();
            }
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.AbstractC1789980wZV
    public final List LJIJ(int i, long j, String str, String str2) {
        Long lValueOf;
        String string;
        String string2;
        String string3;
        String string4;
        C1790010wZY c1790010wZY;
        HashSet<C1789090wY4> hashSet;
        HashSet<C1789140wY9> hashSet2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM pz_journals WHERE component_id = ? AND time_of_show >= ? AND uid = ? ORDER BY time_of_show DESC LIMIT ?", 4);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        roomSQLiteQueryAcquire.bindLong(2, j);
        if (str2 == null) {
            roomSQLiteQueryAcquire.bindNull(3);
        } else {
            roomSQLiteQueryAcquire.bindString(3, str2);
        }
        roomSQLiteQueryAcquire.bindLong(4, i);
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, true, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_id");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_type");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "domain");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_show");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_hide");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_consume");
                RenamedLongSparseArray<HashSet<C1789090wY4>> renamedLongSparseArray = new RenamedLongSparseArray<>();
                RenamedLongSparseArray<HashSet<C1789140wY9>> renamedLongSparseArray2 = new RenamedLongSparseArray<>();
                while (cursorQuery.moveToNext()) {
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        long j2 = cursorQuery.getLong(columnIndexOrThrow);
                        if (renamedLongSparseArray.get(j2) == null) {
                            renamedLongSparseArray.put(j2, new HashSet<>());
                        }
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        long j3 = cursorQuery.getLong(columnIndexOrThrow);
                        if (renamedLongSparseArray2.get(j3) == null) {
                            renamedLongSparseArray2.put(j3, new HashSet<>());
                        }
                    }
                }
                cursorQuery.moveToPosition(-1);
                LJJI(renamedLongSparseArray);
                LJJIFFI(renamedLongSparseArray2);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    if (cursorQuery.isNull(columnIndexOrThrow) && cursorQuery.isNull(columnIndexOrThrow2) && cursorQuery.isNull(columnIndexOrThrow3) && cursorQuery.isNull(columnIndexOrThrow4) && cursorQuery.isNull(columnIndexOrThrow5) && cursorQuery.isNull(columnIndexOrThrow6) && cursorQuery.isNull(columnIndexOrThrow7) && cursorQuery.isNull(columnIndexOrThrow8)) {
                        c1790010wZY = null;
                    } else {
                        if (cursorQuery.isNull(columnIndexOrThrow)) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow));
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow2)) {
                            string = null;
                        } else {
                            string = cursorQuery.getString(columnIndexOrThrow2);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow3)) {
                            string2 = null;
                        } else {
                            string2 = cursorQuery.getString(columnIndexOrThrow3);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow4)) {
                            string3 = null;
                        } else {
                            string3 = cursorQuery.getString(columnIndexOrThrow4);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow5)) {
                            string4 = null;
                        } else {
                            string4 = cursorQuery.getString(columnIndexOrThrow5);
                        }
                        c1790010wZY = new C1790010wZY(lValueOf, string, string2, string3, string4, cursorQuery.getLong(columnIndexOrThrow6), cursorQuery.getLong(columnIndexOrThrow7), cursorQuery.getLong(columnIndexOrThrow8));
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        hashSet = renamedLongSparseArray.get(cursorQuery.getLong(columnIndexOrThrow));
                    } else {
                        hashSet = null;
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        hashSet2 = renamedLongSparseArray2.get(cursorQuery.getLong(columnIndexOrThrow));
                    } else {
                        hashSet2 = null;
                    }
                    if (hashSet2 == null) {
                        hashSet2 = new HashSet<>();
                    }
                    arrayList.add(new C1789860wZJ(c1790010wZY, hashSet, hashSet2));
                }
                this.LIZ.setTransactionSuccessful();
                return arrayList;
            } finally {
                cursorQuery.close();
                roomSQLiteQueryAcquire.release();
            }
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.AbstractC1789980wZV
    public final List LJIJJ(int i, long j, String str, String str2) {
        Long lValueOf;
        String string;
        String string2;
        String string3;
        String string4;
        C1790010wZY c1790010wZY;
        HashSet<C1789090wY4> hashSet;
        HashSet<C1789140wY9> hashSet2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM pz_journals WHERE component_id = ? AND uid = ? AND time_of_consume >= ? ORDER BY time_of_show DESC LIMIT ?", 4);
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
        roomSQLiteQueryAcquire.bindLong(3, j);
        roomSQLiteQueryAcquire.bindLong(4, i);
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, true, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_id");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_type");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "domain");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_show");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_hide");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_consume");
                RenamedLongSparseArray<HashSet<C1789090wY4>> renamedLongSparseArray = new RenamedLongSparseArray<>();
                RenamedLongSparseArray<HashSet<C1789140wY9>> renamedLongSparseArray2 = new RenamedLongSparseArray<>();
                while (cursorQuery.moveToNext()) {
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        long j2 = cursorQuery.getLong(columnIndexOrThrow);
                        if (renamedLongSparseArray.get(j2) == null) {
                            renamedLongSparseArray.put(j2, new HashSet<>());
                        }
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        long j3 = cursorQuery.getLong(columnIndexOrThrow);
                        if (renamedLongSparseArray2.get(j3) == null) {
                            renamedLongSparseArray2.put(j3, new HashSet<>());
                        }
                    }
                }
                cursorQuery.moveToPosition(-1);
                LJJI(renamedLongSparseArray);
                LJJIFFI(renamedLongSparseArray2);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    if (cursorQuery.isNull(columnIndexOrThrow) && cursorQuery.isNull(columnIndexOrThrow2) && cursorQuery.isNull(columnIndexOrThrow3) && cursorQuery.isNull(columnIndexOrThrow4) && cursorQuery.isNull(columnIndexOrThrow5) && cursorQuery.isNull(columnIndexOrThrow6) && cursorQuery.isNull(columnIndexOrThrow7) && cursorQuery.isNull(columnIndexOrThrow8)) {
                        c1790010wZY = null;
                    } else {
                        if (cursorQuery.isNull(columnIndexOrThrow)) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow));
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow2)) {
                            string = null;
                        } else {
                            string = cursorQuery.getString(columnIndexOrThrow2);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow3)) {
                            string2 = null;
                        } else {
                            string2 = cursorQuery.getString(columnIndexOrThrow3);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow4)) {
                            string3 = null;
                        } else {
                            string3 = cursorQuery.getString(columnIndexOrThrow4);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow5)) {
                            string4 = null;
                        } else {
                            string4 = cursorQuery.getString(columnIndexOrThrow5);
                        }
                        c1790010wZY = new C1790010wZY(lValueOf, string, string2, string3, string4, cursorQuery.getLong(columnIndexOrThrow6), cursorQuery.getLong(columnIndexOrThrow7), cursorQuery.getLong(columnIndexOrThrow8));
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        hashSet = renamedLongSparseArray.get(cursorQuery.getLong(columnIndexOrThrow));
                    } else {
                        hashSet = null;
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                    }
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        hashSet2 = renamedLongSparseArray2.get(cursorQuery.getLong(columnIndexOrThrow));
                    } else {
                        hashSet2 = null;
                    }
                    if (hashSet2 == null) {
                        hashSet2 = new HashSet<>();
                    }
                    arrayList.add(new C1789860wZJ(c1790010wZY, hashSet, hashSet2));
                }
                this.LIZ.setTransactionSuccessful();
                return arrayList;
            } finally {
                cursorQuery.close();
                roomSQLiteQueryAcquire.release();
            }
        } finally {
            this.LIZ.endTransaction();
        }
    }
}
