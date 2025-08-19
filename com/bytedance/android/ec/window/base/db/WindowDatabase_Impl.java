package com.bytedance.android.ec.window.base.db;

import X.C0O0U;
import X.C1785460wSD;
import X.C1785490wSG;
import X.C1785520wSJ;
import X.C1785550wSM;
import X.C1785830wSo;
import X.InterfaceC1785980wT3;
import X.InterfaceC611090NrE;
import X.InterfaceC611100NrF;
import X.InterfaceC614220NwH;
import android.database.Cursor;
import androidx.room.DatabaseConfiguration;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.RoomSQLiteQuery;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes30.dex */
public final class WindowDatabase_Impl extends WindowDatabase {
    public volatile C1785460wSD LIZ;
    public volatile C1785550wSM LIZIZ;
    public volatile C1785520wSJ LIZJ;
    public volatile C1785490wSG LIZLLL;
    public volatile C1785830wSo LJ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wSD] */
    @Override // com.bytedance.android.ec.window.base.db.WindowDatabase
    public final InterfaceC611090NrE LIZJ() {
        C1785460wSD c1785460wSD;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new InterfaceC611090NrE(this) { // from class: X.0wSD
                    public final RoomDatabase LIZ;
                    public final C1785470wSE LIZIZ;
                    public final C1785480wSF LIZJ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wSE] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wSF] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C619770OCm>(this) { // from class: X.0wSE
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR ABORT INTO `store_float_layout` (`id`,`component_name`,`user_id`,`scope_key`,`action`,`time`,`count`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C619770OCm c619770OCm) {
                                C619770OCm c619770OCm2 = c619770OCm;
                                supportSQLiteStatement.bindLong(1, c619770OCm2.LIZ);
                                String str = c619770OCm2.LIZIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str);
                                }
                                String str2 = c619770OCm2.LIZJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str2);
                                }
                                String str3 = c619770OCm2.LIZLLL;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str3);
                                }
                                supportSQLiteStatement.bindLong(5, c619770OCm2.LJ);
                                String str4 = c619770OCm2.LJFF;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str4);
                                }
                                supportSQLiteStatement.bindLong(7, c619770OCm2.LJI);
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C619770OCm>(this) { // from class: X.0wSF
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `store_float_layout` SET `id` = ?,`component_name` = ?,`user_id` = ?,`scope_key` = ?,`action` = ?,`time` = ?,`count` = ? WHERE `id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C619770OCm c619770OCm) {
                                C619770OCm c619770OCm2 = c619770OCm;
                                supportSQLiteStatement.bindLong(1, c619770OCm2.LIZ);
                                String str = c619770OCm2.LIZIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str);
                                }
                                String str2 = c619770OCm2.LIZJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str2);
                                }
                                String str3 = c619770OCm2.LIZLLL;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str3);
                                }
                                supportSQLiteStatement.bindLong(5, c619770OCm2.LJ);
                                String str4 = c619770OCm2.LJFF;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str4);
                                }
                                supportSQLiteStatement.bindLong(7, c619770OCm2.LJI);
                                supportSQLiteStatement.bindLong(8, c619770OCm2.LIZ);
                            }
                        };
                    }

                    @Override // X.InterfaceC611090NrE
                    public final long LIZIZ(C619770OCm c619770OCm) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(c619770OCm);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC611090NrE
                    public final int LIZJ(C619770OCm c619770OCm) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int iHandle = handle(c619770OCm);
                            this.LIZ.setTransactionSuccessful();
                            return iHandle;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC611090NrE
                    public final List<C619770OCm> LIZ(String str, String str2, String str3) {
                        String string;
                        String string2;
                        String string3;
                        String string4;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM store_float_layout WHERE component_name = ? and user_id = ? and time = ?", 3);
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
                        if (str3 == null) {
                            roomSQLiteQueryAcquire.bindNull(3);
                        } else {
                            roomSQLiteQueryAcquire.bindString(3, str3);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_name");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "user_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "scope_key");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "action");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "count");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                long j = cursorQuery.getLong(columnIndexOrThrow);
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
                                int i = cursorQuery.getInt(columnIndexOrThrow5);
                                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                    string4 = null;
                                } else {
                                    string4 = cursorQuery.getString(columnIndexOrThrow6);
                                }
                                arrayList.add(new C619770OCm(i, string, string2, j, string3, string4, cursorQuery.getInt(columnIndexOrThrow7)));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1785460wSD = this.LIZ;
        }
        return c1785460wSD;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wSG] */
    @Override // com.bytedance.android.ec.window.base.db.WindowDatabase
    public final C0O0U LIZLLL() {
        C1785490wSG c1785490wSG;
        if (this.LIZLLL != null) {
            return this.LIZLLL;
        }
        synchronized (this) {
            if (this.LIZLLL == null) {
                this.LIZLLL = new C0O0U(this) { // from class: X.0wSG
                    public final RoomDatabase LIZ;
                    public final C1785500wSH LIZIZ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wSH] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C0O0S>(this) { // from class: X.0wSH
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `window_dynamic_layout` (`layout_name`,`version`,`layout`) VALUES (?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C0O0S c0o0s) {
                                C0O0S c0o0s2 = c0o0s;
                                String str = c0o0s2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c0o0s2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c0o0s2.LIZJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C0O0S>(this) { // from class: X.0wSI
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `window_dynamic_layout` SET `layout_name` = ?,`version` = ?,`layout` = ? WHERE `layout_name` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C0O0S c0o0s) {
                                C0O0S c0o0s2 = c0o0s;
                                String str = c0o0s2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c0o0s2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c0o0s2.LIZJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                String str4 = c0o0s2.LIZ;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str4);
                                }
                            }
                        };
                    }

                    @Override // X.C0O0U
                    public final long LIZIZ(C0O0S c0o0s) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(c0o0s);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.C0O0U
                    public final List<C0O0S> LIZ(String str) {
                        String string;
                        String string2;
                        String string3;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM window_dynamic_layout WHERE layout_name = ?", 1);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "layout_name");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "layout");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                arrayList.add(new C0O0S(string, string2, string3));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1785490wSG = this.LIZLLL;
        }
        return c1785490wSG;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wSJ] */
    @Override // com.bytedance.android.ec.window.base.db.WindowDatabase
    public final InterfaceC614220NwH LJ() {
        C1785520wSJ c1785520wSJ;
        if (this.LIZJ != null) {
            return this.LIZJ;
        }
        synchronized (this) {
            if (this.LIZJ == null) {
                this.LIZJ = new InterfaceC614220NwH(this) { // from class: X.0wSJ
                    public final RoomDatabase LIZ;
                    public final C1785530wSK LIZIZ;
                    public final C1785540wSL LIZJ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wSK] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wSL] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C614240NwJ>(this) { // from class: X.0wSK
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `window_exit_interceptor` (`user_id`,`sec_author_id`,`component_name`,`show_time`) VALUES (?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C614240NwJ c614240NwJ) {
                                C614240NwJ c614240NwJ2 = c614240NwJ;
                                String str = c614240NwJ2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c614240NwJ2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c614240NwJ2.LIZJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                supportSQLiteStatement.bindLong(4, c614240NwJ2.LIZLLL);
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C614240NwJ>(this) { // from class: X.0wSL
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `window_exit_interceptor` SET `user_id` = ?,`sec_author_id` = ?,`component_name` = ?,`show_time` = ? WHERE `user_id` = ? AND `sec_author_id` = ? AND `component_name` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C614240NwJ c614240NwJ) {
                                C614240NwJ c614240NwJ2 = c614240NwJ;
                                String str = c614240NwJ2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c614240NwJ2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c614240NwJ2.LIZJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                supportSQLiteStatement.bindLong(4, c614240NwJ2.LIZLLL);
                                String str4 = c614240NwJ2.LIZ;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str4);
                                }
                                String str5 = c614240NwJ2.LIZIZ;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str5);
                                }
                                String str6 = c614240NwJ2.LIZJ;
                                if (str6 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, str6);
                                }
                            }
                        };
                    }

                    @Override // X.InterfaceC614220NwH
                    public final int LIZIZ(C614240NwJ c614240NwJ) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int iHandle = handle(c614240NwJ);
                            this.LIZ.setTransactionSuccessful();
                            return iHandle;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC614220NwH
                    public final long LIZJ(C614240NwJ c614240NwJ) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(c614240NwJ);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC614220NwH
                    public final List<C614240NwJ> LIZ(String str, String str2, String str3) {
                        String string;
                        String string2;
                        String string3;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM window_exit_interceptor WHERE user_id = ? and sec_author_id = ?  and component_name = ?", 3);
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
                        if (str3 == null) {
                            roomSQLiteQueryAcquire.bindNull(3);
                        } else {
                            roomSQLiteQueryAcquire.bindString(3, str3);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "user_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sec_author_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_name");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "show_time");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                arrayList.add(new C614240NwJ(string, string2, string3, cursorQuery.getLong(columnIndexOrThrow4)));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1785520wSJ = this.LIZJ;
        }
        return c1785520wSJ;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wSM] */
    @Override // com.bytedance.android.ec.window.base.db.WindowDatabase
    public final InterfaceC611100NrF LJFF() {
        C1785550wSM c1785550wSM;
        if (this.LIZIZ != null) {
            return this.LIZIZ;
        }
        synchronized (this) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new InterfaceC611100NrF(this) { // from class: X.0wSM
                    public final RoomDatabase LIZ;
                    public final C1785560wSN LIZIZ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wSN] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C610890Nqu>(this) { // from class: X.0wSN
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `window_layout_type` (`user_id`,`sec_author_id`,`layout`) VALUES (?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C610890Nqu c610890Nqu) {
                                C610890Nqu c610890Nqu2 = c610890Nqu;
                                String str = c610890Nqu2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c610890Nqu2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                if (c610890Nqu2.LIZJ == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindLong(3, r0.intValue());
                                }
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C610890Nqu>(this) { // from class: X.0wSO
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `window_layout_type` SET `user_id` = ?,`sec_author_id` = ?,`layout` = ? WHERE `user_id` = ? AND `sec_author_id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C610890Nqu c610890Nqu) {
                                C610890Nqu c610890Nqu2 = c610890Nqu;
                                String str = c610890Nqu2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c610890Nqu2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                if (c610890Nqu2.LIZJ == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindLong(3, r0.intValue());
                                }
                                String str3 = c610890Nqu2.LIZ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str3);
                                }
                                String str4 = c610890Nqu2.LIZIZ;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str4);
                                }
                            }
                        };
                    }

                    @Override // X.InterfaceC611100NrF
                    public final long LIZIZ(C610890Nqu c610890Nqu) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(c610890Nqu);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC611100NrF
                    public final List<C610890Nqu> LIZ(String str, String str2) {
                        String string;
                        String string2;
                        Integer numValueOf;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM window_layout_type WHERE user_id = ? and sec_author_id = ?", 2);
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
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "user_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sec_author_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "layout");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    numValueOf = null;
                                } else {
                                    numValueOf = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow3));
                                }
                                arrayList.add(new C610890Nqu(string, string2, numValueOf));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1785550wSM = this.LIZIZ;
        }
        return c1785550wSM;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wSo] */
    @Override // com.bytedance.android.ec.window.base.db.WindowDatabase
    public final InterfaceC1785980wT3 LJI() {
        C1785830wSo c1785830wSo;
        if (this.LJ != null) {
            return this.LJ;
        }
        synchronized (this) {
            if (this.LJ == null) {
                this.LJ = new InterfaceC1785980wT3(this) { // from class: X.0wSo
                    public final RoomDatabase LIZ;
                    public final C1785950wT0 LIZIZ;
                    public final C1785940wSz LIZJ;
                    public final C1785970wT2 LIZLLL;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wT0] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wSz] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wT2] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C1785960wT1>(this) { // from class: X.0wT0
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `window_lynx_common` (`user_id`,`scene_id`,`business`,`count`,`timestamp`,`data`,`reserved_string`,`reserved_long`) VALUES (?,?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1785960wT1 c1785960wT1) {
                                C1785960wT1 c1785960wT12 = c1785960wT1;
                                String str = c1785960wT12.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c1785960wT12.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c1785960wT12.LIZJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                supportSQLiteStatement.bindLong(4, c1785960wT12.LIZLLL);
                                supportSQLiteStatement.bindLong(5, c1785960wT12.LJ);
                                String str4 = c1785960wT12.LJFF;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str4);
                                }
                                String str5 = c1785960wT12.LJI;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, str5);
                                }
                                supportSQLiteStatement.bindLong(8, c1785960wT12.LJII);
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C1785960wT1>(this) { // from class: X.0wSz
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `window_lynx_common` WHERE `user_id` = ? AND `scene_id` = ? AND `business` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1785960wT1 c1785960wT1) {
                                C1785960wT1 c1785960wT12 = c1785960wT1;
                                String str = c1785960wT12.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c1785960wT12.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c1785960wT12.LIZJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                            }
                        };
                        this.LIZLLL = new EntityDeletionOrUpdateAdapter<C1785960wT1>(this) { // from class: X.0wT2
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `window_lynx_common` SET `user_id` = ?,`scene_id` = ?,`business` = ?,`count` = ?,`timestamp` = ?,`data` = ?,`reserved_string` = ?,`reserved_long` = ? WHERE `user_id` = ? AND `scene_id` = ? AND `business` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1785960wT1 c1785960wT1) {
                                C1785960wT1 c1785960wT12 = c1785960wT1;
                                String str = c1785960wT12.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c1785960wT12.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c1785960wT12.LIZJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                supportSQLiteStatement.bindLong(4, c1785960wT12.LIZLLL);
                                supportSQLiteStatement.bindLong(5, c1785960wT12.LJ);
                                String str4 = c1785960wT12.LJFF;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str4);
                                }
                                String str5 = c1785960wT12.LJI;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, str5);
                                }
                                supportSQLiteStatement.bindLong(8, c1785960wT12.LJII);
                                String str6 = c1785960wT12.LIZ;
                                if (str6 == null) {
                                    supportSQLiteStatement.bindNull(9);
                                } else {
                                    supportSQLiteStatement.bindString(9, str6);
                                }
                                String str7 = c1785960wT12.LIZIZ;
                                if (str7 == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, str7);
                                }
                                String str8 = c1785960wT12.LIZJ;
                                if (str8 == null) {
                                    supportSQLiteStatement.bindNull(11);
                                } else {
                                    supportSQLiteStatement.bindString(11, str8);
                                }
                            }
                        };
                    }

                    @Override // X.InterfaceC1785980wT3
                    public final int LIZ(C1785960wT1 c1785960wT1) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int iHandle = handle(c1785960wT1);
                            this.LIZ.setTransactionSuccessful();
                            return iHandle;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC1785980wT3
                    public final long LIZIZ(C1785960wT1 c1785960wT1) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(c1785960wT1);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC1785980wT3
                    public final void LIZJ(C1785960wT1 c1785960wT1) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handle(c1785960wT1);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC1785980wT3
                    public final C1785960wT1 LIZLLL(String str, String str2, String str3) {
                        String string;
                        String string2;
                        String string3;
                        String string4;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM window_lynx_common WHERE user_id = ? and scene_id = ? and business = ? limit 1", 3);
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
                        if (str3 == null) {
                            roomSQLiteQueryAcquire.bindNull(3);
                        } else {
                            roomSQLiteQueryAcquire.bindString(3, str3);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        C1785960wT1 c1785960wT1 = null;
                        String string5 = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "user_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "scene_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "business");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "count");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reserved_string");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reserved_long");
                            if (cursorQuery.moveToFirst()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                int i = cursorQuery.getInt(columnIndexOrThrow4);
                                long j = cursorQuery.getLong(columnIndexOrThrow5);
                                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                    string4 = null;
                                } else {
                                    string4 = cursorQuery.getString(columnIndexOrThrow6);
                                }
                                if (!cursorQuery.isNull(columnIndexOrThrow7)) {
                                    string5 = cursorQuery.getString(columnIndexOrThrow7);
                                }
                                c1785960wT1 = new C1785960wT1(i, string, string2, string3, string4, j, cursorQuery.getLong(columnIndexOrThrow8), string5);
                            }
                            return c1785960wT1;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1785830wSo = this.LJ;
        }
        return c1785830wSo;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "store_float_layout", "window_layout_type", "window_exit_interceptor", "window_lynx_common", "window_dynamic_layout");
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC611090NrE.class, Collections.emptyList());
        map.put(InterfaceC611100NrF.class, Collections.emptyList());
        map.put(InterfaceC614220NwH.class, Collections.emptyList());
        map.put(C0O0U.class, Collections.emptyList());
        map.put(InterfaceC1785980wT3.class, Collections.emptyList());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `store_float_layout`");
            writableDatabase.execSQL("DELETE FROM `window_layout_type`");
            writableDatabase.execSQL("DELETE FROM `window_exit_interceptor`");
            writableDatabase.execSQL("DELETE FROM `window_lynx_common`");
            writableDatabase.execSQL("DELETE FROM `window_dynamic_layout`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public final List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // androidx.room.RoomDatabase
    public final SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0w9n
            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            {
                super(11);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `store_float_layout` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `component_name` TEXT NOT NULL, `user_id` TEXT, `scope_key` TEXT, `action` INTEGER NOT NULL, `time` TEXT, `count` INTEGER NOT NULL)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `window_layout_type` (`user_id` TEXT NOT NULL, `sec_author_id` TEXT NOT NULL, `layout` INTEGER, PRIMARY KEY(`user_id`, `sec_author_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `window_exit_interceptor` (`user_id` TEXT NOT NULL, `sec_author_id` TEXT NOT NULL, `component_name` TEXT NOT NULL, `show_time` INTEGER NOT NULL, PRIMARY KEY(`user_id`, `sec_author_id`, `component_name`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `window_lynx_common` (`user_id` TEXT NOT NULL, `scene_id` TEXT NOT NULL, `business` TEXT NOT NULL, `count` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `data` TEXT NOT NULL, `reserved_string` TEXT NOT NULL, `reserved_long` INTEGER NOT NULL, PRIMARY KEY(`user_id`, `scene_id`, `business`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `window_dynamic_layout` (`layout_name` TEXT NOT NULL, `version` TEXT NOT NULL, `layout` TEXT NOT NULL, PRIMARY KEY(`layout_name`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '75fd427307474e00a1b10c51591e9552')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `store_float_layout`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `window_layout_type`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `window_exit_interceptor`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `window_lynx_common`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `window_dynamic_layout`");
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
                this.LIZ.mDatabase = supportSQLiteDatabase;
                this.LIZ.internalInitInvalidationTracker(supportSQLiteDatabase);
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onOpen(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
                HashMap map = new HashMap(7);
                map.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map.put("component_name", new TableInfo.Column("component_name", "TEXT", true, 0, null, 1));
                map.put("user_id", new TableInfo.Column("user_id", "TEXT", false, 0, null, 1));
                map.put("scope_key", new TableInfo.Column("scope_key", "TEXT", false, 0, null, 1));
                map.put("action", new TableInfo.Column("action", "INTEGER", true, 0, null, 1));
                map.put("time", new TableInfo.Column("time", "TEXT", false, 0, null, 1));
                map.put("count", new TableInfo.Column("count", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("store_float_layout", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "store_float_layout");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("store_float_layout(com.bytedance.android.ec.window.base.db.entity.StoreFloatLayoutEntity).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                HashMap map2 = new HashMap(3);
                map2.put("user_id", new TableInfo.Column("user_id", "TEXT", true, 1, null, 1));
                map2.put("sec_author_id", new TableInfo.Column("sec_author_id", "TEXT", true, 2, null, 1));
                map2.put("layout", new TableInfo.Column("layout", "INTEGER", false, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("window_layout_type", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "window_layout_type");
                if (!tableInfo3.equals(tableInfo4)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("window_layout_type(com.bytedance.android.ec.window.base.db.entity.WindowLayoutTypeEntity).\n Expected:\n");
                    sb2.append(tableInfo3);
                    sb2.append("\n Found:\n");
                    sb2.append(tableInfo4);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb2));
                }
                HashMap map3 = new HashMap(4);
                map3.put("user_id", new TableInfo.Column("user_id", "TEXT", true, 1, null, 1));
                map3.put("sec_author_id", new TableInfo.Column("sec_author_id", "TEXT", true, 2, null, 1));
                map3.put("component_name", new TableInfo.Column("component_name", "TEXT", true, 3, null, 1));
                map3.put("show_time", new TableInfo.Column("show_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("window_exit_interceptor", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "window_exit_interceptor");
                if (!tableInfo5.equals(tableInfo6)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("window_exit_interceptor(com.bytedance.android.ec.window.base.db.entity.WindowExitInterceptorEntity).\n Expected:\n");
                    sb3.append(tableInfo5);
                    sb3.append("\n Found:\n");
                    sb3.append(tableInfo6);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb3));
                }
                HashMap map4 = new HashMap(8);
                map4.put("user_id", new TableInfo.Column("user_id", "TEXT", true, 1, null, 1));
                map4.put("scene_id", new TableInfo.Column("scene_id", "TEXT", true, 2, null, 1));
                map4.put("business", new TableInfo.Column("business", "TEXT", true, 3, null, 1));
                map4.put("count", new TableInfo.Column("count", "INTEGER", true, 0, null, 1));
                map4.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                map4.put("data", new TableInfo.Column("data", "TEXT", true, 0, null, 1));
                map4.put("reserved_string", new TableInfo.Column("reserved_string", "TEXT", true, 0, null, 1));
                map4.put("reserved_long", new TableInfo.Column("reserved_long", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo7 = new TableInfo("window_lynx_common", map4, new HashSet(0), new HashSet(0));
                TableInfo tableInfo8 = TableInfo.read(supportSQLiteDatabase, "window_lynx_common");
                if (!tableInfo7.equals(tableInfo8)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("window_lynx_common(com.bytedance.android.ec.window.base.db.entity.WindowLynxEventCardCommonEntity).\n Expected:\n");
                    sb4.append(tableInfo7);
                    sb4.append("\n Found:\n");
                    sb4.append(tableInfo8);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb4));
                }
                HashMap map5 = new HashMap(3);
                map5.put("layout_name", new TableInfo.Column("layout_name", "TEXT", true, 1, null, 1));
                map5.put("version", new TableInfo.Column("version", "TEXT", true, 0, null, 1));
                map5.put("layout", new TableInfo.Column("layout", "TEXT", true, 0, null, 1));
                TableInfo tableInfo9 = new TableInfo("window_dynamic_layout", map5, new HashSet(0), new HashSet(0));
                TableInfo tableInfo10 = TableInfo.read(supportSQLiteDatabase, "window_dynamic_layout");
                if (!tableInfo9.equals(tableInfo10)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("window_dynamic_layout(com.bytedance.android.ec.window.base.db.entity.WindowDynamicLayoutCacheEntity).\n Expected:\n");
                    sb5.append(tableInfo9);
                    sb5.append("\n Found:\n");
                    sb5.append(tableInfo10);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb5));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "75fd427307474e00a1b10c51591e9552", "69e5c2ccaa9fc3755cadac06a4471b1c");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
