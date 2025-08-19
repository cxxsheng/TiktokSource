package androidx.room.util;

import O.O;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Build;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class CursorUtil {
    public static int androidx_room_util_CursorUtil_2020229340_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(2020229340);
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

    public static Cursor copyAndClose(Cursor cursor) {
        try {
            MatrixCursor matrixCursor = new MatrixCursor(cursor.getColumnNames(), cursor.getCount());
            while (cursor.moveToNext()) {
                Object[] objArr = new Object[cursor.getColumnCount()];
                for (int i = 0; i < cursor.getColumnCount(); i++) {
                    int type = cursor.getType(i);
                    if (type != 0) {
                        if (type != 1) {
                            if (type != 2) {
                                if (type != 3) {
                                    if (type == 4) {
                                        objArr[i] = cursor.getBlob(i);
                                    } else {
                                        throw new IllegalStateException();
                                    }
                                } else {
                                    objArr[i] = cursor.getString(i);
                                }
                            } else {
                                objArr[i] = Double.valueOf(cursor.getDouble(i));
                            }
                        } else {
                            objArr[i] = Long.valueOf(cursor.getLong(i));
                        }
                    } else {
                        objArr[i] = null;
                    }
                }
                matrixCursor.addRow(objArr);
            }
            return matrixCursor;
        } finally {
            cursor.close();
        }
    }

    public static int findColumnIndexBySuffix(Cursor cursor, String str) {
        if (Build.VERSION.SDK_INT > 25 || str.length() == 0) {
            return -1;
        }
        return findColumnIndexBySuffix(cursor.getColumnNames(), str);
    }

    public static int getColumnIndexOrThrow(Cursor cursor, String str) {
        String string;
        int columnIndex = getColumnIndex(cursor, str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            string = Arrays.toString(cursor.getColumnNames());
        } catch (Exception unused) {
            string = "";
        }
        throw new IllegalArgumentException(O.C("column '", str, "' does not exist. Available columns: ", string));
    }

    public static int getColumnIndex(Cursor cursor, String str) {
        int iAndroidx_room_util_CursorUtil_2020229340_android_database_Cursor_getColumnIndex = androidx_room_util_CursorUtil_2020229340_android_database_Cursor_getColumnIndex(cursor, str);
        if (iAndroidx_room_util_CursorUtil_2020229340_android_database_Cursor_getColumnIndex >= 0) {
            return iAndroidx_room_util_CursorUtil_2020229340_android_database_Cursor_getColumnIndex;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("`");
        sb.append(str);
        sb.append("`");
        int iAndroidx_room_util_CursorUtil_2020229340_android_database_Cursor_getColumnIndex2 = androidx_room_util_CursorUtil_2020229340_android_database_Cursor_getColumnIndex(cursor, StringBuilderCache.release(sb));
        if (iAndroidx_room_util_CursorUtil_2020229340_android_database_Cursor_getColumnIndex2 >= 0) {
            return iAndroidx_room_util_CursorUtil_2020229340_android_database_Cursor_getColumnIndex2;
        }
        return findColumnIndexBySuffix(cursor, str);
    }

    public static int findColumnIndexBySuffix(String[] strArr, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(".");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(".");
        sb2.append(str);
        sb2.append("`");
        String strRelease2 = StringBuilderCache.release(sb2);
        for (int i = 0; i < strArr.length; i++) {
            String str2 = strArr[i];
            if (str2.length() >= str.length() + 2) {
                if (str2.endsWith(strRelease)) {
                    return i;
                }
                if (str2.charAt(0) == '`' && str2.endsWith(strRelease2)) {
                    return i;
                }
            }
        }
        return -1;
    }
}
