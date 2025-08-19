package X;

import O.O;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439630H5q {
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
        extraInfo.setHashTokenValue(-1761219873);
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

    public static MediaAlbum2 LIZIZ() {
        return new MediaAlbum2(0, MediaAlbum2.h, null, MediaAlbum2.i, 0L);
    }

    @JvmStatic
    public static MediaAlbum2 LIZLLL(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return new MediaAlbum2(0, (String) LIZJ(cursor, "bucket_id", MediaAlbum2.j), Uri.parse((String) LIZJ(cursor, "uri", "")), (String) LIZJ(cursor, "bucket_display_name", ""), ((Number) LIZJ(cursor, "count", 0L)).longValue());
    }

    @JvmStatic
    public static Object LIZJ(Cursor cursor, String str, Object obj) {
        Object objValueOf;
        try {
            if (obj instanceof String) {
                objValueOf = cursor.getString(LIZ(cursor, str));
            } else if (obj instanceof Long) {
                objValueOf = Long.valueOf(cursor.getLong(LIZ(cursor, str)));
            } else {
                objValueOf = obj;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.mo.med36", "trpava", "java/lang/Exception", ProfileManager.VERSION);
            objValueOf = null;
        }
        if (objValueOf == null) {
            IMLog.e("media_album", O.C("parse album cursor [", str, "] failed!"));
            return obj;
        }
        return objValueOf;
    }
}
