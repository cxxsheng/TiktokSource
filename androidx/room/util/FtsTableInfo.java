package androidx.room.util;

import android.database.Cursor;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes30.dex */
public final class FtsTableInfo {
    public static final String[] LIZLLL = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};
    public final String LIZ;
    public final Set<String> LIZIZ;
    public final Set<String> LIZJ;

    public static int LIZ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("name");
        }
        Object[] objArr = {"name"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("name");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(358108696);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("name");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        String str = this.LIZ;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Set<String> set = this.LIZIZ;
        if (set != null) {
            iHashCode2 = set.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        Set<String> set2 = this.LIZJ;
        if (set2 != null) {
            iHashCode3 = set2.hashCode();
        }
        return i2 + iHashCode3;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FtsTableInfo{name='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", columns=");
        sb.append(this.LIZIZ);
        sb.append(", options=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FtsTableInfo)) {
            return false;
        }
        FtsTableInfo ftsTableInfo = (FtsTableInfo) obj;
        String str = this.LIZ;
        if (str != null) {
            if (!str.equals(ftsTableInfo.LIZ)) {
                return false;
            }
        } else if (ftsTableInfo.LIZ != null) {
            return false;
        }
        Set<String> set = this.LIZIZ;
        if (set != null) {
            if (!set.equals(ftsTableInfo.LIZIZ)) {
                return false;
            }
        } else if (ftsTableInfo.LIZIZ != null) {
            return false;
        }
        Set<String> set2 = this.LIZJ;
        Set<String> set3 = ftsTableInfo.LIZJ;
        if (set2 != null) {
            return set2.equals(set3);
        }
        if (set3 == null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Set<java.lang.String> LIZIZ(java.lang.String r7) {
        /*
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto Lc
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            return r0
        Lc:
            r0 = 40
            int r0 = r7.indexOf(r0)
            int r1 = r0 + 1
            r0 = 41
            int r0 = r7.lastIndexOf(r0)
            java.lang.String r3 = r7.substring(r1, r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayDeque r4 = new java.util.ArrayDeque
            r4.<init>()
            r7 = -1
            r2 = 0
        L2a:
            int r0 = r3.length()
            if (r2 >= r0) goto La6
            char r6 = r3.charAt(r2)
            r0 = 34
            if (r6 == r0) goto L88
            r0 = 39
            if (r6 == r0) goto L88
            r0 = 44
            if (r6 == r0) goto L73
            r5 = 91
            if (r6 == r5) goto L65
            r0 = 93
            if (r6 == r0) goto L4f
            r0 = 96
            if (r6 == r0) goto L88
        L4c:
            int r2 = r2 + 1
            goto L2a
        L4f:
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L4c
            java.lang.Object r0 = r4.peek()
            java.lang.Character r0 = (java.lang.Character) r0
            char r0 = r0.charValue()
            if (r0 != r5) goto L4c
            r4.pop()
            goto L4c
        L65:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L4c
            java.lang.Character r0 = java.lang.Character.valueOf(r6)
            r4.push(r0)
            goto L4c
        L73:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L4c
            int r0 = r7 + 1
            java.lang.String r0 = r3.substring(r0, r2)
            java.lang.String r0 = r0.trim()
            r1.add(r0)
            r7 = r2
            goto L4c
        L88:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L96
            java.lang.Character r0 = java.lang.Character.valueOf(r6)
            r4.push(r0)
            goto L4c
        L96:
            java.lang.Object r0 = r4.peek()
            java.lang.Character r0 = (java.lang.Character) r0
            char r0 = r0.charValue()
            if (r0 != r6) goto L4c
            r4.pop()
            goto L4c
        La6:
            int r0 = r7 + 1
            java.lang.String r0 = r3.substring(r0)
            java.lang.String r0 = r0.trim()
            r1.add(r0)
            java.util.HashSet r6 = new java.util.HashSet
            r6.<init>()
            java.util.Iterator r5 = r1.iterator()
        Lbc:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Ldc
            java.lang.Object r4 = r5.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String[] r3 = androidx.room.util.FtsTableInfo.LIZLLL
            int r2 = r3.length
            r1 = 0
        Lcc:
            if (r1 >= r2) goto Lbc
            r0 = r3[r1]
            boolean r0 = r4.startsWith(r0)
            if (r0 == 0) goto Ld9
            r6.add(r4)
        Ld9:
            int r1 = r1 + 1
            goto Lcc
        Ldc:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.FtsTableInfo.LIZIZ(java.lang.String):java.util.Set");
    }

    public static FtsTableInfo read(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRAGMA table_info(`");
        sb.append(str);
        sb.append("`)");
        Cursor cursorQuery = supportSQLiteDatabase.query(StringBuilderCache.release(sb));
        HashSet hashSet = new HashSet();
        try {
            if (cursorQuery.getColumnCount() > 0) {
                int iLIZ = LIZ(cursorQuery);
                while (cursorQuery.moveToNext()) {
                    hashSet.add(cursorQuery.getString(iLIZ));
                }
            }
            cursorQuery.close();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT * FROM sqlite_master WHERE `name` = '");
            sb2.append(str);
            sb2.append("'");
            cursorQuery = supportSQLiteDatabase.query(StringBuilderCache.release(sb2));
            try {
                if (cursorQuery.moveToFirst()) {
                    string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("sql"));
                } else {
                    string = "";
                }
                cursorQuery.close();
                return new FtsTableInfo(str, hashSet, LIZIZ(string));
            } finally {
            }
        } finally {
        }
    }

    public FtsTableInfo(String str, Set<String> set, String str2) {
        this.LIZ = str;
        this.LIZIZ = set;
        this.LIZJ = LIZIZ(str2);
    }

    public FtsTableInfo(String str, Set<String> set, Set<String> set2) {
        this.LIZ = str;
        this.LIZIZ = set;
        this.LIZJ = set2;
    }
}
