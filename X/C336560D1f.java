package X;

import android.net.Uri;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.api.PlaybackVideoRequestParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D1f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336560D1f {
    public static PlaybackVideoRequestParams LIZ(String url) {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        String strLJIIIZ = C337620D5h.LJIIIZ(uri.getQueryParameter("promotion_id"));
        String strLJIIIZ2 = C337620D5h.LJIIIZ(uri.getQueryParameter("room_id"));
        String strLJIIIZ3 = C337620D5h.LJIIIZ(uri.getQueryParameter("author_id"));
        String strLJIIIZ4 = C337620D5h.LJIIIZ(uri.getQueryParameter("sec_author_id"));
        String queryParameter = uri.getQueryParameter("entrance_info");
        if (C337620D5h.LJIIIZ(uri.getQueryParameter("from_live")).length() > 0) {
            str = "live_room";
        } else {
            str = null;
        }
        String strLJIIIZ5 = C337620D5h.LJIIIZ(uri.getQueryParameter("fragment_id"));
        String strLJIIIZ6 = C337620D5h.LJIIIZ(uri.getQueryParameter("enter_scene"));
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (ECSettingKeys.getPDP_OPT_REPLAY_VIDEO() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        return new PlaybackVideoRequestParams(strLJIIIZ, strLJIIIZ2, strLJIIIZ3, strLJIIIZ4, null, str, queryParameter, strLJIIIZ6, strLJIIIZ5, i);
    }
}
