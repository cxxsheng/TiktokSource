package X;

import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.live.base.model.feed.FeedItem;

/* renamed from: X.0BHc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C289730BHc extends DiffUtil.ItemCallback<FeedItem> {
    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areContentsTheSame(FeedItem feedItem, FeedItem feedItem2) {
        int i = feedItem.type;
        if (i == feedItem2.type && i == 1003) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areItemsTheSame(FeedItem feedItem, FeedItem feedItem2) {
        int i = feedItem.type;
        if (i == feedItem2.type && i == 1003) {
            return true;
        }
        return false;
    }
}
