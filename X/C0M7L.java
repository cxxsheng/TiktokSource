package X;

import android.database.Cursor;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M7L, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7L {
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
        extraInfo.setHashTokenValue(-1674807221);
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

    @JvmStatic
    public static String LIZIZ(MediaModel media) {
        Intrinsics.checkNotNullParameter(media, "media");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(media.getDate() * 1000);
        return new SimpleDateFormat("yyyy年MM月dd日HH时mm分", Locale.CHINA).format(calendar.getTime());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0099 A[Catch: Exception -> 0x00ba, all -> 0x0204, TRY_ENTER, TryCatch #0 {all -> 0x0204, blocks: (B:3:0x000d, B:5:0x004f, B:7:0x0057, B:8:0x005f, B:20:0x00a9, B:22:0x00af, B:23:0x00b1, B:16:0x0099, B:18:0x009f, B:19:0x00a2, B:25:0x00bb, B:26:0x00d8, B:28:0x00df, B:29:0x00e2, B:48:0x0134, B:51:0x014f, B:53:0x0159, B:55:0x015f, B:57:0x0166, B:60:0x01b2, B:62:0x01bc, B:73:0x01ee, B:68:0x01c8, B:71:0x01e3, B:69:0x01d5, B:75:0x01f9, B:33:0x00f6, B:36:0x00fd, B:38:0x0107, B:40:0x010d, B:42:0x0117, B:44:0x0125), top: B:80:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e3 A[Catch: all -> 0x0204, TryCatch #0 {all -> 0x0204, blocks: (B:3:0x000d, B:5:0x004f, B:7:0x0057, B:8:0x005f, B:20:0x00a9, B:22:0x00af, B:23:0x00b1, B:16:0x0099, B:18:0x009f, B:19:0x00a2, B:25:0x00bb, B:26:0x00d8, B:28:0x00df, B:29:0x00e2, B:48:0x0134, B:51:0x014f, B:53:0x0159, B:55:0x015f, B:57:0x0166, B:60:0x01b2, B:62:0x01bc, B:73:0x01ee, B:68:0x01c8, B:71:0x01e3, B:69:0x01d5, B:75:0x01f9, B:33:0x00f6, B:36:0x00fd, B:38:0x0107, B:40:0x010d, B:42:0x0117, B:44:0x0125), top: B:80:0x000d }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.service.model.MediaModel LIZJ(android.database.Cursor r24) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0M7L.LIZJ(android.database.Cursor):com.ss.android.ugc.aweme.im.service.model.MediaModel");
    }
}
