package X;

import android.database.Cursor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;

/* renamed from: X.0H4N, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0H4N {
    public final Cursor LIZ;
    public final HashMap<String, Integer> LIZIZ;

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
        extraInfo.setHashTokenValue(1631626470);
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

    public final long LIZJ(String str) {
        try {
            return this.LIZ.getLong(LIZIZ(str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.bat13.da.BaseDao$CursorWrapper", "glon", "java/lang/Throwable", ProfileManager.VERSION);
            return -1L;
        }
    }

    public final String LIZLLL(String str) {
        try {
            return this.LIZ.getString(LIZIZ(str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.bat13.da.BaseDao$CursorWrapper", "gstr", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }

    public final int LIZIZ(String str) {
        Integer numValueOf = this.LIZIZ.get(str);
        if (numValueOf == null) {
            try {
                numValueOf = Integer.valueOf(LIZ(this.LIZ, str));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.bat13.da.BaseDao$CursorWrapper", "gind", "java/lang/Throwable", ProfileManager.VERSION);
                numValueOf = -1;
            }
            this.LIZIZ.put(str, numValueOf);
        }
        return numValueOf.intValue();
    }

    public C0H4N(Cursor cursor, HashMap map) {
        this.LIZ = cursor;
        this.LIZIZ = map;
    }
}
