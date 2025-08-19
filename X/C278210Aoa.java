package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aoa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278210Aoa {
    public static final Map<String, AbstractC272200Aet> LIZ = new ConcurrentHashMap();

    @JvmStatic
    public static final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("RoomListProviderCenter", msg);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x014d  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.AbstractC272200Aet LIZIZ(X.C278220Aob r15) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C278210Aoa.LIZIZ(X.0Aob):X.0Aet");
    }

    public static DrawRoomListProvider LIZ(String str, Bundle bundle, String str2, C275840Akl c275840Akl, Room room, C279290AqK c279290AqK, boolean z, String str3, Bundle bundle2) {
        String strRelease;
        String reqFrom;
        String str4 = "";
        if (!TextUtils.isEmpty(str)) {
            if (str != null) {
                str4 = str;
            }
            return new DrawRoomListProvider(bundle, str2, str4, c275840Akl, room, c279290AqK, z);
        }
        if (!(!TextUtils.isEmpty(bundle.getString("double_stream_feed_url")))) {
            strRelease = "";
        } else {
            strRelease = "draw";
        }
        if ((Intrinsics.areEqual("drawer_cover", str3) || Intrinsics.areEqual("drawer_cell", str3)) && TextUtils.isEmpty(strRelease)) {
            if (!TextUtils.isEmpty(bundle2.getString("drawer_inner_req_from"))) {
                reqFrom = bundle2.getString("drawer_inner_req_from", "");
            } else {
                reqFrom = C278020AoH.LJIILL().getReqFrom();
                if (reqFrom == null) {
                    reqFrom = "";
                }
            }
            if (TextUtils.isEmpty(reqFrom)) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(reqFrom);
                sb.append("_draw");
                strRelease = StringBuilderCache.release(sb);
            }
        }
        if (bundle2.containsKey("from_lable")) {
            bundle2.getString("from_lable", "");
        }
        if (strRelease != null) {
            str4 = strRelease;
        }
        return new DrawRoomListProvider(bundle, str2, str4, c275840Akl, room, c279290AqK, z);
    }
}
