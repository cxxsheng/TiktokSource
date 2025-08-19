package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.utils.BlockInteractionPopupInfo;
import com.ss.android.ugc.aweme.feed.utils.FeedBlockInteractionPopupTrigger;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.feed.utils.NonNullPopupInfo;
import com.ss.android.ugc.aweme.feed.utils.PopupLogicEnable;

/* renamed from: X.0jID, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279540jID {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, LifecycleOwner lifecycleOwner, BlockInteractionPopupInfo blockInteractionPopupInfo) {
        if (!((Boolean) PopupLogicEnable.LIZ.getValue()).booleanValue() || blockInteractionPopupInfo.getBody() == null) {
            return false;
        }
        NonNullPopupInfo nonNullPopupInfo = new NonNullPopupInfo(blockInteractionPopupInfo.getFrom(), blockInteractionPopupInfo.getBody());
        if (context == null || lifecycleOwner == null) {
            return false;
        }
        boolean zLJIILIIL = PopViewManager.LJIILIIL(C112K.LIZ(C112J.LIZJ, context, lifecycleOwner), new FeedBlockInteractionPopupTrigger(nonNullPopupInfo));
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try show block popView, result is ");
        sb.append(zLJIILIIL);
        feedCommonLogger.i("FeedBlockInteraction", StringBuilderCache.release(sb));
        return zLJIILIIL;
    }
}
