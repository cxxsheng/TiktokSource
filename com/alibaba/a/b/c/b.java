package com.alibaba.a.b.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.alibaba.a.b.d.i;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes41.dex */
public class b implements com.alibaba.a.b.c.a {
    public String a = "SELECT * FROM %s ORDER BY %s ASC LIMIT %s";
    public String b = "SELECT count(*) FROM %s";
    public String c = "DELETE FROM log where _id in ( select _id from log  ORDER BY _id ASC LIMIT %d )";
    public a d;

    public class a extends SQLiteOpenHelper {
        public AtomicInteger b;
        public SQLiteDatabase c;

        public a(Context context) {
            super(context, "ut.db", (SQLiteDatabase.CursorFactory) null, 2);
            this.b = new AtomicInteger();
        }

        public synchronized void a(SQLiteDatabase sQLiteDatabase) {
            SQLiteDatabase sQLiteDatabase2;
            if (sQLiteDatabase == null) {
                return;
            }
            try {
                if (this.b.decrementAndGet() == 0 && (sQLiteDatabase2 = this.c) != null) {
                    sQLiteDatabase2.close();
                    this.c = null;
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public synchronized SQLiteDatabase getWritableDatabase() {
            try {
            } finally {
                return this.c;
            }
            if (this.b.incrementAndGet() == 1) {
                this.c = super.getWritableDatabase();
            }
            return this.c;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS log (_id INTEGER PRIMARY KEY AUTOINCREMENT, eventId TEXT,priority TEXT, streamId TEXT, time TEXT, content TEXT, _index TEXT )");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA journal_mode=DELETE", null);
            } catch (Throwable unused) {
            }
            b.this.a(cursorRawQuery);
            super.onOpen(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (i == 1 && i2 == 2) {
                try {
                    sQLiteDatabase.execSQL("ALTER TABLE log ADD COLUMN _index TEXT ");
                } catch (Throwable th) {
                    i.a("UTSqliteLogStore", "DB Upgrade Error", th);
                }
            }
        }
    }

    public b(Context context) {
        this.d = new a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com_alibaba_a_b_c_b_-671984070_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m165x8596b44e(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-671984070);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    @Override // com.alibaba.a.b.c.a
    public synchronized int a() {
        int i;
        a aVar;
        SQLiteDatabase writableDatabase = this.d.getWritableDatabase();
        i = 0;
        if (writableDatabase != null) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = writableDatabase.rawQuery(String.format(this.b, "log"), null);
                if (cursorRawQuery != null) {
                    cursorRawQuery.moveToFirst();
                    i = cursorRawQuery.getInt(0);
                }
                a(cursorRawQuery);
                aVar = this.d;
            } catch (Throwable unused) {
                a(cursorRawQuery);
                aVar = this.d;
            }
            aVar.a(writableDatabase);
        } else {
            i.a("UTSqliteLogStore", "db is null");
        }
        return i;
    }

    @Override // com.alibaba.a.b.c.a
    public void a(int i) {
        if (i <= 0) {
            return;
        }
        SQLiteDatabase writableDatabase = this.d.getWritableDatabase();
        if (writableDatabase == null) {
            i.a("UTSqliteLogStore", "db is null");
        } else {
            try {
                writableDatabase.execSQL(String.format(this.c, Integer.valueOf(i)));
            } catch (Throwable unused) {
            }
            this.d.a(writableDatabase);
        }
    }

    @Override // com.alibaba.a.b.c.a
    public synchronized void a(String str, String str2) {
        a aVar;
        SQLiteDatabase writableDatabase = this.d.getWritableDatabase();
        if (writableDatabase != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" < ?");
                writableDatabase.delete("log", StringBuilderCache.release(sb), new String[]{String.valueOf(str2)});
                aVar = this.d;
            } catch (Throwable unused) {
                aVar = this.d;
            }
            aVar.a(writableDatabase);
        } else {
            i.a("UTSqliteLogStore", "db is null");
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.alibaba.a.b.c.a
    public synchronized boolean a(List<com.alibaba.a.b.e.b> list) {
        boolean z = true;
        if (list != null) {
            if (list.size() != 0) {
                boolean z2 = false;
                SQLiteDatabase writableDatabase = null;
                try {
                    writableDatabase = this.d.getWritableDatabase();
                    if (writableDatabase != null) {
                        writableDatabase.beginTransaction();
                        int i = 0;
                        while (true) {
                            try {
                                if (i >= list.size()) {
                                    break;
                                }
                                com.alibaba.a.b.e.b bVar = list.get(i);
                                if (bVar != null) {
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("eventId", bVar.b);
                                    contentValues.put("priority", bVar.c);
                                    contentValues.put(MiPushMessage.KEY_CONTENT, bVar.b());
                                    contentValues.put("time", bVar.d);
                                    contentValues.put("_index", bVar.e);
                                    long jInsert = writableDatabase.insert("log", "", contentValues);
                                    if (jInsert == -1) {
                                        z = false;
                                        break;
                                    }
                                    i.a("UTSqliteLogStore", "[insert] ", bVar.e, " isSuccess:", Boolean.TRUE, "ret", Long.valueOf(jInsert));
                                }
                                i++;
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    i.a("UTSqliteLogStore", "insert error", th);
                                    com.alibaba.a.a.b.b.a(th);
                                    if (writableDatabase != null) {
                                        try {
                                            writableDatabase.setTransactionSuccessful();
                                        } catch (Throwable unused) {
                                        }
                                        try {
                                            writableDatabase.endTransaction();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    this.d.a(writableDatabase);
                                    z2 = z;
                                    return z2;
                                } catch (Throwable th2) {
                                    if (writableDatabase != null) {
                                        try {
                                            writableDatabase.setTransactionSuccessful();
                                        } catch (Throwable unused3) {
                                        }
                                        try {
                                            writableDatabase.endTransaction();
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                    this.d.a(writableDatabase);
                                    throw th2;
                                }
                            }
                        }
                        z2 = z;
                        try {
                            writableDatabase.setTransactionSuccessful();
                        } catch (Throwable unused5) {
                        }
                        try {
                            writableDatabase.endTransaction();
                        } catch (Throwable unused6) {
                        }
                    } else {
                        i.a("UTSqliteLogStore", "db is null");
                    }
                    this.d.a(writableDatabase);
                } catch (Throwable th3) {
                    th = th3;
                    z = false;
                }
                return z2;
            }
        }
        return true;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.alibaba.a.b.c.a
    public synchronized int b(List<com.alibaba.a.b.e.b> list) {
        int i;
        boolean z;
        if (list != null) {
            if (list.size() != 0) {
                SQLiteDatabase writableDatabase = this.d.getWritableDatabase();
                if (writableDatabase != null) {
                    try {
                        writableDatabase.beginTransaction();
                        i = 0;
                        z = true;
                        for (int i2 = 0; i2 < list.size(); i2++) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(list.get(i2).a);
                            sb.append("");
                            long jDelete = writableDatabase.delete("log", "_id=?", new String[]{StringBuilderCache.release(sb)});
                            if (jDelete <= 0) {
                                i.a("UTSqliteLogStore", "[delete]  ", Integer.valueOf(list.get(i2).a), " ret:", Long.valueOf(jDelete));
                                z = false;
                            } else if (!"6005".equalsIgnoreCase(list.get(i2).b)) {
                                i++;
                            }
                        }
                        try {
                            writableDatabase.setTransactionSuccessful();
                        } catch (Throwable unused) {
                        }
                        try {
                            writableDatabase.endTransaction();
                        } catch (Throwable unused2) {
                        }
                        this.d.a(writableDatabase);
                    } catch (Throwable th) {
                        try {
                            writableDatabase.setTransactionSuccessful();
                        } catch (Throwable unused3) {
                        }
                        try {
                            writableDatabase.endTransaction();
                        } catch (Throwable unused4) {
                        }
                        this.d.a(writableDatabase);
                        throw th;
                    }
                } else {
                    i.a("UTSqliteLogStore", "db is null");
                    z = false;
                    i = 0;
                }
                i.a("UTSqliteLogStore", "delete ", Integer.valueOf(list.size()), " isSuccess:", Boolean.valueOf(z));
                return i;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList<com.alibaba.a.b.e.b>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // com.alibaba.a.b.c.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized ArrayList<com.alibaba.a.b.e.b> a(String str, int i) {
        ?? r3;
        a aVar;
        Cursor cursorRawQuery = null;
        if (i <= 0) {
            return (ArrayList) Collections.EMPTY_LIST;
        }
        ?? arrayList = new ArrayList(i);
        try {
            SQLiteDatabase writableDatabase = this.d.getWritableDatabase();
            if (writableDatabase != null) {
                StringBuilder sb = new StringBuilder("SELECT * FROM log");
                if (!TextUtils.isEmpty(str)) {
                    sb.append(" WHERE ");
                    sb.append(str);
                }
                sb.append(" ORDER BY time ASC  LIMIT ");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i);
                sb2.append("");
                sb.append(StringBuilderCache.release(sb2));
                String string = sb.toString();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sql:");
                sb3.append(string);
                i.a("UTSqliteLogStore", StringBuilderCache.release(sb3));
                try {
                    cursorRawQuery = writableDatabase.rawQuery(string, null);
                    while (cursorRawQuery != null) {
                        if (!cursorRawQuery.moveToNext()) {
                            break;
                        }
                        com.alibaba.a.b.e.b bVar = new com.alibaba.a.b.e.b();
                        i.a("UTSqliteLogStore", "pos", Integer.valueOf(cursorRawQuery.getPosition()), "count", Integer.valueOf(cursorRawQuery.getCount()));
                        bVar.a = cursorRawQuery.getInt(m165x8596b44e(cursorRawQuery, "_id"));
                        bVar.b = cursorRawQuery.getString(m165x8596b44e(cursorRawQuery, "eventId"));
                        bVar.c = cursorRawQuery.getString(m165x8596b44e(cursorRawQuery, "priority"));
                        bVar.b(cursorRawQuery.getString(m165x8596b44e(cursorRawQuery, MiPushMessage.KEY_CONTENT)));
                        bVar.d = cursorRawQuery.getString(m165x8596b44e(cursorRawQuery, "time"));
                        try {
                            bVar.e = cursorRawQuery.getString(m165x8596b44e(cursorRawQuery, "_index"));
                        } catch (Throwable unused) {
                        }
                        arrayList.add(bVar);
                    }
                    a(cursorRawQuery);
                    aVar = this.d;
                } catch (Throwable th) {
                    try {
                        i.a("UTSqliteLogStore", "[get]", th);
                        a(cursorRawQuery);
                        aVar = this.d;
                    } catch (Throwable th2) {
                        a(cursorRawQuery);
                        this.d.a(writableDatabase);
                        throw th2;
                    }
                }
                aVar.a(writableDatabase);
                r3 = arrayList;
            } else {
                i.a("UTSqliteLogStore", "db is null");
                r3 = arrayList;
            }
        } catch (Throwable unused2) {
            cursorRawQuery = arrayList;
            r3 = cursorRawQuery;
            return r3;
        }
        return r3;
    }

    @Override // com.alibaba.a.b.c.a
    public synchronized void b() {
        SQLiteDatabase writableDatabase = this.d.getWritableDatabase();
        if (writableDatabase != null) {
            writableDatabase.delete("log", null, null);
            this.d.a(writableDatabase);
        }
    }
}
