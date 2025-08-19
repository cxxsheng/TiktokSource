package X;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.gifsearch.EmojisResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wTv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1786520wTv implements InterfaceC1735610v9o {
    public final RoomDatabase LIZ;
    public final C1786530wTw LIZIZ;
    public final C1786580wU1 LIZJ = new Object() { // from class: X.0wU1
    };
    public final C1786540wTx LIZLLL;
    public final C1786550wTy LJ;
    public final C1786560wTz LJFF;
    public final C1786570wU0 LJI;

    @Override // X.InterfaceC1735610v9o
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC1735610v9o
    public final int LJ() {
        int i = 0;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM cache_item", 0);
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

    @Override // X.InterfaceC1735610v9o
    public final void LJII() {
        this.LIZ.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
        this.LIZ.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.LIZ.setTransactionSuccessful();
        } finally {
            this.LIZ.endTransaction();
            release(supportSQLiteStatementAcquire);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wU1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wTw] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wTx] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wTy] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wTz] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0wU0] */
    public C1786520wTv(final RoomDatabase roomDatabase) {
        this.LIZ = roomDatabase;
        this.LIZIZ = new EntityInsertionAdapter<C1735630v9q>(roomDatabase) { // from class: X.0wTw
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "INSERT OR REPLACE INTO `cache_item` (`search_key`,`raw_data`,`timestamp`,`conversation_type`,`source`,`version`) VALUES (?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1735630v9q c1735630v9q) {
                C1735630v9q c1735630v9q2 = c1735630v9q;
                String str = c1735630v9q2.LIZ;
                if (str == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, str);
                }
                C1786580wU1 c1786580wU1 = this.LIZ.LIZJ;
                EmojisResponse emojisResponse = c1735630v9q2.LIZIZ;
                c1786580wU1.getClass();
                String strLJIIL = GsonUtil.LJIIL(emojisResponse);
                if (strLJIIL == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, strLJIIL);
                }
                Long l = c1735630v9q2.LIZJ;
                if (l == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindLong(3, l.longValue());
                }
                if (c1735630v9q2.LIZLLL == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindLong(4, r0.intValue());
                }
                String str2 = c1735630v9q2.LJ;
                if (str2 == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, str2);
                }
                if (c1735630v9q2.LJFF == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindLong(6, r0.intValue());
                }
            }
        };
        this.LIZLLL = new SharedSQLiteStatement(roomDatabase) { // from class: X.0wTx
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM cache_item WHERE search_key IN (SELECT search_key FROM cache_item WHERE timestamp<?)";
            }
        };
        this.LJ = new SharedSQLiteStatement(roomDatabase) { // from class: X.0wTy
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM cache_item WHERE search_key IN (SELECT search_key FROM cache_item WHERE search_key NOT IN (SELECT search_key FROM click_stat ) ORDER BY timestamp ASC LIMIT ?)";
            }
        };
        this.LJFF = new SharedSQLiteStatement(roomDatabase) { // from class: X.0wTz
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM cache_item WHERE search_key IN (SELECT search_key FROM cache_item ORDER BY timestamp ASC LIMIT ?)";
            }
        };
        this.LJI = new SharedSQLiteStatement(roomDatabase) { // from class: X.0wU0
            @Override // androidx.room.SharedSQLiteStatement
            public final String createQuery() {
                return "DELETE FROM cache_item";
            }
        };
    }

    @Override // X.InterfaceC1735610v9o
    public final void LIZ(int i) {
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

    @Override // X.InterfaceC1735610v9o
    public final void LIZIZ(long j) {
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

    @Override // X.InterfaceC1735610v9o
    public final void LIZJ(int i) {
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

    @Override // X.InterfaceC1735610v9o
    public final void LJIIIIZZ(C1735630v9q c1735630v9q) {
        this.LIZ.assertNotSuspendingTransaction();
        this.LIZ.beginTransaction();
        try {
            insert((C1786530wTw) c1735630v9q);
            this.LIZ.setTransactionSuccessful();
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.InterfaceC1735610v9o
    public final List LIZLLL(long j) {
        String string;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT search_key FROM  cache_item WHERE source == ?  AND timestamp > ?", 2);
        roomSQLiteQueryAcquire.bindString(1, "warm_up");
        roomSQLiteQueryAcquire.bindLong(2, j);
        this.LIZ.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                if (cursorQuery.isNull(0)) {
                    string = null;
                } else {
                    string = cursorQuery.getString(0);
                }
                arrayList.add(string);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // X.InterfaceC1735610v9o
    public final List<C1735630v9q> LJFF(String str) {
        String string;
        String string2;
        Long lValueOf;
        Integer numValueOf;
        String string3;
        Integer numValueOf2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM  cache_item WHERE search_key = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.LIZ.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "search_key");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "raw_data");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversation_type");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "source");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                C1735630v9q c1735630v9q = new C1735630v9q();
                if (cursorQuery.isNull(columnIndexOrThrow)) {
                    string = null;
                } else {
                    string = cursorQuery.getString(columnIndexOrThrow);
                }
                Intrinsics.checkNotNullParameter(string, "<set-?>");
                c1735630v9q.LIZ = string;
                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                    string2 = null;
                } else {
                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                }
                getClass();
                c1735630v9q.LIZIZ = (EmojisResponse) GsonUtil.LJIIIIZZ(string2, EmojisResponse.class);
                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow3));
                }
                c1735630v9q.LIZJ = lValueOf;
                if (cursorQuery.isNull(columnIndexOrThrow4)) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow4));
                }
                c1735630v9q.LIZLLL = numValueOf;
                if (cursorQuery.isNull(columnIndexOrThrow5)) {
                    string3 = null;
                } else {
                    string3 = cursorQuery.getString(columnIndexOrThrow5);
                }
                c1735630v9q.LJ = string3;
                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                    numValueOf2 = null;
                } else {
                    numValueOf2 = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow6));
                }
                c1735630v9q.LJFF = numValueOf2;
                arrayList.add(c1735630v9q);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // X.InterfaceC1735610v9o
    public final void LJIIIZ(int i, long j) {
        this.LIZ.beginTransaction();
        try {
            C1735620v9p.LIZ(this, i, j);
            this.LIZ.setTransactionSuccessful();
        } finally {
            this.LIZ.endTransaction();
        }
    }

    @Override // X.InterfaceC1735610v9o
    public final void LJI(long j, List<String> list) {
        this.LIZ.assertNotSuspendingTransaction();
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("DELETE FROM cache_item WHERE timestamp <");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" AND search_key IN (");
        StringUtil.appendPlaceholders(sbNewStringBuilder, list.size());
        sbNewStringBuilder.append(")");
        SupportSQLiteStatement supportSQLiteStatementCompileStatement = this.LIZ.compileStatement(sbNewStringBuilder.toString());
        supportSQLiteStatementCompileStatement.bindLong(1, j);
        int i = 2;
        for (String str : list) {
            if (str == null) {
                supportSQLiteStatementCompileStatement.bindNull(i);
            } else {
                supportSQLiteStatementCompileStatement.bindString(i, str);
            }
            i++;
        }
        this.LIZ.beginTransaction();
        try {
            supportSQLiteStatementCompileStatement.executeUpdateDelete();
            this.LIZ.setTransactionSuccessful();
        } finally {
            this.LIZ.endTransaction();
        }
    }
}
