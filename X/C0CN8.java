package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.livepkaudience.emoji.LinkPKAudienceInteractDynamicEmojiDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CN8, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CN8 {
    @JvmStatic
    public static LinkPKAudienceInteractDynamicEmojiDialog LIZ(Context context, DataCenter dataCenter, boolean z, String requestPage, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new instance link pk audience from ");
        sb.append(requestPage);
        ALogger.i("LinkPKAudienceInteractDynamicEmojiDialog", StringBuilderCache.release(sb));
        LinkPKAudienceInteractDynamicEmojiDialog linkPKAudienceInteractDynamicEmojiDialog = new LinkPKAudienceInteractDynamicEmojiDialog(context, dataCenter, z, z2);
        linkPKAudienceInteractDynamicEmojiDialog.setRequestPage(requestPage);
        return linkPKAudienceInteractDynamicEmojiDialog;
    }
}
