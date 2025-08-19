package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0aEh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931400aEh {
    public static void LIZ(Aweme aweme) {
        if (aweme != null) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "show", "umeng");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("draw_ad_type", "double");
            String aid = aweme.getAid();
            if (aid != null) {
                for (Map.Entry entry : ((LinkedHashMap) C21403418ij.LIZ(aid)).entrySet()) {
                    jsonObject.addProperty((String) entry.getKey(), entry.getValue().toString());
                }
            }
            c19818112ZcLJ.LIZLLL(FormatExtensionKtKt.toJSONString(jsonObject), "ad_extra_data");
            c19818112ZcLJ.LJIIIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            if (r4 == 0) goto L2f
            boolean r1 = r4.isLive()
            r0 = 1
            if (r1 != r0) goto L2f
        L9:
            r3 = 0
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct r0 = r4.getRoomFeedCellStruct()
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.feed.model.live.LiveRoomStruct r0 = r0.room
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r0.roomCover
        L18:
            X.08hE r1 = new X.08hE
            if (r2 == 0) goto L2b
            java.lang.String r0 = r2.getUri()
            java.util.List r3 = r2.getUrlList()
        L24:
            r1.<init>(r0, r3)
            com.bytedance.lighten.core.Lighten.load(r1)
            return
        L2b:
            r0 = r3
            goto L24
        L2d:
            r2 = r3
            goto L18
        L2f:
            r0 = 0
            goto L9
        L31:
            X.08hE r2 = new X.08hE
            if (r4 == 0) goto L60
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getCover()
            if (r0 == 0) goto L60
            java.lang.String r1 = r0.getUri()
        L45:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getCover()
            if (r0 == 0) goto L55
            java.util.List r3 = r0.getUrlList()
        L55:
            r2.<init>(r1, r3)
            com.bytedance.lighten.core.LightenImageRequestBuilder r0 = com.bytedance.lighten.core.Lighten.load(r2)
            r0.loadBitmap()
            return
        L60:
            r1 = r3
            if (r4 == 0) goto L55
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C931400aEh.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
