package androidx.room.util;

import X.C1787650wVk;
import android.database.Cursor;
import androidx.room.Index$Order;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes30.dex */
public final class TableInfo {
    public final Map<String, Column> columns;
    public final Set<ForeignKey> foreignKeys;
    public final Set<Index> indices;
    public final String name;

    /* renamed from: androidx_room_util_TableInfo_-1174923936_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m82xc53715e0(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1174923936);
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

    /* renamed from: androidx_room_util_TableInfo_-1932453207_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m83xbcedc31(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1932453207);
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

    /* renamed from: androidx_room_util_TableInfo_-748547350_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m84x5021c604(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-748547350);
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

    /* renamed from: androidx_room_util_TableInfo_-793463189_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m85xf984a503(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-793463189);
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

    public static int androidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1368661285);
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

    public static final class Column {
        public final int affinity;
        public final String defaultValue;
        public final int mCreatedFrom;
        public final String name;
        public final boolean notNull;
        public final int primaryKeyPosition;
        public final String type;

        public boolean isPrimaryKey() {
            if (this.primaryKeyPosition > 0) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int iHashCode = ((this.name.hashCode() * 31) + this.affinity) * 31;
            if (this.notNull) {
                i = 1231;
            } else {
                i = 1237;
            }
            return ((iHashCode + i) * 31) + this.primaryKeyPosition;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Column{name='");
            sb.append(this.name);
            sb.append('\'');
            sb.append(", type='");
            sb.append(this.type);
            sb.append('\'');
            sb.append(", affinity='");
            sb.append(this.affinity);
            sb.append('\'');
            sb.append(", notNull=");
            sb.append(this.notNull);
            sb.append(", primaryKeyPosition=");
            sb.append(this.primaryKeyPosition);
            sb.append(", defaultValue='");
            sb.append(this.defaultValue);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public static boolean containsSurroundingParenthesis(String str) {
            if (str.length() == 0) {
                return false;
            }
            int i = 0;
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (i2 == 0) {
                    if (cCharAt != '(') {
                        return false;
                    }
                } else {
                    if (cCharAt != '(') {
                        if (cCharAt == ')' && i - 1 == 0 && i2 != str.length() - 1) {
                            return false;
                        }
                    }
                }
                i++;
            }
            if (i != 0) {
                return false;
            }
            return true;
        }

        public static int findAffinity(String str) {
            if (str == null) {
                return 5;
            }
            String upperCase = str.toUpperCase(Locale.US);
            if (upperCase.contains("INT")) {
                return 3;
            }
            if (!upperCase.contains("CHAR") && !upperCase.contains("CLOB") && !upperCase.contains("TEXT")) {
                if (upperCase.contains("BLOB")) {
                    return 5;
                }
                if (!upperCase.contains("REAL") && !upperCase.contains("FLOA") && !upperCase.contains("DOUB")) {
                    return 1;
                }
                return 4;
            }
            return 2;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Column)) {
                return false;
            }
            Column column = (Column) obj;
            if (this.primaryKeyPosition != column.primaryKeyPosition || !this.name.equals(column.name) || this.notNull != column.notNull) {
                return false;
            }
            if (this.mCreatedFrom == 1 && column.mCreatedFrom == 2 && (str2 = this.defaultValue) != null && !defaultValueEquals(str2, column.defaultValue)) {
                return false;
            }
            if (this.mCreatedFrom == 2 && column.mCreatedFrom == 1 && (str = column.defaultValue) != null && !defaultValueEquals(str, this.defaultValue)) {
                return false;
            }
            int i = this.mCreatedFrom;
            if (i != 0 && i == column.mCreatedFrom) {
                String str3 = this.defaultValue;
                if (str3 != null) {
                    if (!defaultValueEquals(str3, column.defaultValue)) {
                        return false;
                    }
                } else if (column.defaultValue != null) {
                    return false;
                }
            }
            if (this.affinity == column.affinity) {
                return true;
            }
            return false;
        }

        public static boolean defaultValueEquals(String str, String str2) {
            if (str2 == null) {
                return false;
            }
            if (str.equals(str2)) {
                return true;
            }
            if (!containsSurroundingParenthesis(str)) {
                return false;
            }
            return str.substring(1, str.length() - 1).trim().equals(str2);
        }

        public Column(String str, String str2, boolean z, int i) {
            this(str, str2, z, i, null, 0);
        }

        public Column(String str, String str2, boolean z, int i, String str3, int i2) {
            this.name = str;
            this.type = str2;
            this.notNull = z;
            this.primaryKeyPosition = i;
            this.affinity = findAffinity(str2);
            this.defaultValue = str3;
            this.mCreatedFrom = i2;
        }
    }

    /* loaded from: classes4.dex */
    public static final class ForeignKey {
        public final List<String> columnNames;
        public final String onDelete;
        public final String onUpdate;
        public final List<String> referenceColumnNames;
        public final String referenceTable;

        public int hashCode() {
            return (((((((this.referenceTable.hashCode() * 31) + this.onDelete.hashCode()) * 31) + this.onUpdate.hashCode()) * 31) + this.columnNames.hashCode()) * 31) + this.referenceColumnNames.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ForeignKey{referenceTable='");
            sb.append(this.referenceTable);
            sb.append('\'');
            sb.append(", onDelete='");
            sb.append(this.onDelete);
            sb.append('\'');
            sb.append(", onUpdate='");
            sb.append(this.onUpdate);
            sb.append('\'');
            sb.append(", columnNames=");
            sb.append(this.columnNames);
            sb.append(", referenceColumnNames=");
            sb.append(this.referenceColumnNames);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ForeignKey)) {
                return false;
            }
            ForeignKey foreignKey = (ForeignKey) obj;
            if (!this.referenceTable.equals(foreignKey.referenceTable) || !this.onDelete.equals(foreignKey.onDelete) || !this.onUpdate.equals(foreignKey.onUpdate) || !this.columnNames.equals(foreignKey.columnNames)) {
                return false;
            }
            return this.referenceColumnNames.equals(foreignKey.referenceColumnNames);
        }

        public ForeignKey(String str, String str2, String str3, List<String> list, List<String> list2) {
            this.referenceTable = str;
            this.onDelete = str2;
            this.onUpdate = str3;
            this.columnNames = Collections.unmodifiableList(list);
            this.referenceColumnNames = Collections.unmodifiableList(list2);
        }
    }

    /* loaded from: classes4.dex */
    public static final class Index {
        public final List<String> columns;
        public final String name;
        public final List<String> orders;
        public final boolean unique;

        public int hashCode() {
            int iHashCode;
            if (this.name.startsWith("index_")) {
                iHashCode = -1184239155;
            } else {
                iHashCode = this.name.hashCode();
            }
            return (((((iHashCode * 31) + (this.unique ? 1 : 0)) * 31) + this.columns.hashCode()) * 31) + this.orders.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Index{name='");
            sb.append(this.name);
            sb.append('\'');
            sb.append(", unique=");
            sb.append(this.unique);
            sb.append(", columns=");
            sb.append(this.columns);
            sb.append(", orders=");
            sb.append(this.orders);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Index)) {
                return false;
            }
            Index index = (Index) obj;
            if (this.unique != index.unique || !this.columns.equals(index.columns) || !this.orders.equals(index.orders)) {
                return false;
            }
            if (this.name.startsWith("index_")) {
                return index.name.startsWith("index_");
            }
            return this.name.equals(index.name);
        }

        public Index(String str, boolean z, List<String> list) {
            this(str, z, list, null);
        }

        public Index(String str, boolean z, List<String> list, List<String> list2) {
            this.name = str;
            this.unique = z;
            this.columns = list;
            this.orders = (list2 == null || list2.size() == 0) ? Collections.nCopies(list.size(), Index$Order.ASC.name()) : list2;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        String str = this.name;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Map<String, Column> map = this.columns;
        if (map != null) {
            iHashCode2 = map.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        Set<ForeignKey> set = this.foreignKeys;
        if (set != null) {
            iHashCode3 = set.hashCode();
        }
        return i2 + iHashCode3;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TableInfo{name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", columns=");
        sb.append(this.columns);
        sb.append(", foreignKeys=");
        sb.append(this.foreignKeys);
        sb.append(", indices=");
        sb.append(this.indices);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static List<C1787650wVk> readForeignKeyFieldMappings(Cursor cursor) {
        int iM82xc53715e0 = m82xc53715e0(cursor, "id");
        int iM82xc53715e02 = m82xc53715e0(cursor, "seq");
        int iM82xc53715e03 = m82xc53715e0(cursor, "from");
        int iM82xc53715e04 = m82xc53715e0(cursor, "to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new C1787650wVk(cursor.getInt(iM82xc53715e0), cursor.getInt(iM82xc53715e02), cursor.getString(iM82xc53715e03), cursor.getString(iM82xc53715e04)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public boolean equals(Object obj) {
        Set<Index> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo)) {
            return false;
        }
        TableInfo tableInfo = (TableInfo) obj;
        String str = this.name;
        if (str != null) {
            if (!str.equals(tableInfo.name)) {
                return false;
            }
        } else if (tableInfo.name != null) {
            return false;
        }
        Map<String, Column> map = this.columns;
        if (map != null) {
            if (!map.equals(tableInfo.columns)) {
                return false;
            }
        } else if (tableInfo.columns != null) {
            return false;
        }
        Set<ForeignKey> set2 = this.foreignKeys;
        if (set2 != null) {
            if (!set2.equals(tableInfo.foreignKeys)) {
                return false;
            }
        } else if (tableInfo.foreignKeys != null) {
            return false;
        }
        Set<Index> set3 = this.indices;
        if (set3 == null || (set = tableInfo.indices) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public static TableInfo read(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        return new TableInfo(str, readColumns(supportSQLiteDatabase, str), readForeignKeys(supportSQLiteDatabase, str), readIndices(supportSQLiteDatabase, str));
    }

    public static Map<String, Column> readColumns(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRAGMA table_info(`");
        sb.append(str);
        sb.append("`)");
        Cursor cursorQuery = supportSQLiteDatabase.query(StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        try {
            if (cursorQuery.getColumnCount() > 0) {
                int iAndroidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex = androidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex(cursorQuery, "name");
                int iAndroidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex2 = androidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex(cursorQuery, "type");
                int iAndroidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex3 = androidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex(cursorQuery, "notnull");
                int iAndroidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex4 = androidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex(cursorQuery, "pk");
                int iAndroidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex5 = androidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex(cursorQuery, "dflt_value");
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(iAndroidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex);
                    String string2 = cursorQuery.getString(iAndroidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex2);
                    if (cursorQuery.getInt(iAndroidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex3) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    map.put(string, new Column(string, string2, z, cursorQuery.getInt(iAndroidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex4), cursorQuery.getString(iAndroidx_room_util_TableInfo_1368661285_android_database_Cursor_getColumnIndex5), 2));
                }
            }
            return map;
        } finally {
            cursorQuery.close();
        }
    }

    public static Set<Index> readIndices(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRAGMA index_list(`");
        sb.append(str);
        sb.append("`)");
        Cursor cursorQuery = supportSQLiteDatabase.query(StringBuilderCache.release(sb));
        try {
            int iM83xbcedc31 = m83xbcedc31(cursorQuery, "name");
            int iM83xbcedc312 = m83xbcedc31(cursorQuery, "origin");
            int iM83xbcedc313 = m83xbcedc31(cursorQuery, "unique");
            if (iM83xbcedc31 == -1 || iM83xbcedc312 == -1 || iM83xbcedc313 == -1) {
                return null;
            }
            HashSet hashSet = new HashSet();
            while (cursorQuery.moveToNext()) {
                if ("c".equals(cursorQuery.getString(iM83xbcedc312))) {
                    String string = cursorQuery.getString(iM83xbcedc31);
                    boolean z = true;
                    if (cursorQuery.getInt(iM83xbcedc313) != 1) {
                        z = false;
                    }
                    Index index = readIndex(supportSQLiteDatabase, string, z);
                    if (index == null) {
                        return null;
                    }
                    hashSet.add(index);
                }
            }
            return hashSet;
        } finally {
            cursorQuery.close();
        }
    }

    public static Set<ForeignKey> readForeignKeys(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRAGMA foreign_key_list(`");
        sb.append(str);
        sb.append("`)");
        Cursor cursorQuery = supportSQLiteDatabase.query(StringBuilderCache.release(sb));
        try {
            int iM84x5021c604 = m84x5021c604(cursorQuery, "id");
            int iM84x5021c6042 = m84x5021c604(cursorQuery, "seq");
            int iM84x5021c6043 = m84x5021c604(cursorQuery, "table");
            int iM84x5021c6044 = m84x5021c604(cursorQuery, "on_delete");
            int iM84x5021c6045 = m84x5021c604(cursorQuery, "on_update");
            List<C1787650wVk> foreignKeyFieldMappings = readForeignKeyFieldMappings(cursorQuery);
            int count = cursorQuery.getCount();
            for (int i = 0; i < count; i++) {
                cursorQuery.moveToPosition(i);
                if (cursorQuery.getInt(iM84x5021c6042) == 0) {
                    int i2 = cursorQuery.getInt(iM84x5021c604);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (C1787650wVk c1787650wVk : foreignKeyFieldMappings) {
                        if (c1787650wVk.a == i2) {
                            arrayList.add(c1787650wVk.c);
                            arrayList2.add(c1787650wVk.d);
                        }
                    }
                    hashSet.add(new ForeignKey(cursorQuery.getString(iM84x5021c6043), cursorQuery.getString(iM84x5021c6044), cursorQuery.getString(iM84x5021c6045), arrayList, arrayList2));
                }
            }
            return hashSet;
        } finally {
            cursorQuery.close();
        }
    }

    public TableInfo(String str, Map<String, Column> map, Set<ForeignKey> set) {
        this(str, map, set, Collections.emptySet());
    }

    public static Index readIndex(SupportSQLiteDatabase supportSQLiteDatabase, String str, boolean z) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRAGMA index_xinfo(`");
        sb.append(str);
        sb.append("`)");
        Cursor cursorQuery = supportSQLiteDatabase.query(StringBuilderCache.release(sb));
        try {
            int iM85xf984a503 = m85xf984a503(cursorQuery, "seqno");
            int iM85xf984a5032 = m85xf984a503(cursorQuery, "cid");
            int iM85xf984a5033 = m85xf984a503(cursorQuery, "name");
            int iM85xf984a5034 = m85xf984a503(cursorQuery, "desc");
            if (iM85xf984a503 != -1 && iM85xf984a5032 != -1 && iM85xf984a5033 != -1 && iM85xf984a5034 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorQuery.moveToNext()) {
                    if (cursorQuery.getInt(iM85xf984a5032) >= 0) {
                        int i = cursorQuery.getInt(iM85xf984a503);
                        String string = cursorQuery.getString(iM85xf984a5033);
                        if (cursorQuery.getInt(iM85xf984a5034) > 0) {
                            str2 = "DESC";
                        } else {
                            str2 = "ASC";
                        }
                        treeMap.put(Integer.valueOf(i), string);
                        treeMap2.put(Integer.valueOf(i), str2);
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                ArrayList arrayList2 = new ArrayList(treeMap2.size());
                arrayList2.addAll(treeMap2.values());
                return new Index(str, z, arrayList, arrayList2);
            }
            cursorQuery.close();
            return null;
        } finally {
            cursorQuery.close();
        }
    }

    public TableInfo(String str, Map<String, Column> map, Set<ForeignKey> set, Set<Index> set2) {
        Set<Index> setUnmodifiableSet;
        this.name = str;
        this.columns = Collections.unmodifiableMap(map);
        this.foreignKeys = Collections.unmodifiableSet(set);
        if (set2 == null) {
            setUnmodifiableSet = null;
        } else {
            setUnmodifiableSet = Collections.unmodifiableSet(set2);
        }
        this.indices = setUnmodifiableSet;
    }
}
