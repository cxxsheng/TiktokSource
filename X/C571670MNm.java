package X;

import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HotspotCommentShareContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MNm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571670MNm {
    public static final void LIZ(HotspotCommentShareContent hotspotCommentShareContent) {
        String schema = hotspotCommentShareContent.getSchema();
        if (schema != null && schema.length() != 0) {
            C1726060uuP.LIZJ(hotspotCommentShareContent.getSchema(), "comment_detail", "smart_router");
        }
    }

    public static final void LIZIZ(Message message, SessionInfo sessionInfo, View view) {
        HotspotCommentShareContent hotspotCommentShareContent;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (sessionInfo != null && view != null && CommonExtKt.LJIL(message) && !message.isRecalled() && !message.isDeleted()) {
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            if ((baseContentLIZ instanceof HotspotCommentShareContent) && (hotspotCommentShareContent = (HotspotCommentShareContent) baseContentLIZ) != null) {
                LIZ(hotspotCommentShareContent);
            }
        }
    }
}
