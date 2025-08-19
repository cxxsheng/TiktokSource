package X;

import android.database.Cursor;
import android.database.MergeCursor;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* renamed from: X.0M6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567240M6l extends MergeCursor {
    public final Cursor a;
    public int[] b;
    public final int[] c;
    public int d;
    public int e;
    public int f;

    public static int LIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1383667694);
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

    @Override // android.database.MergeCursor, android.database.AbstractCursor, android.database.Cursor
    public final int getCount() {
        if (this.e < 0) {
            this.e = super.getCount();
        }
        return this.e;
    }

    public C567240M6l(Cursor cursor) {
        super(new Cursor[]{cursor});
        this.a = cursor;
        this.c = new int[cursor != null ? cursor.getCount() : 0];
        this.e = -1;
    }
}
