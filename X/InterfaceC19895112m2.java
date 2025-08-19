package X;

import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.12m2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public interface InterfaceC19895112m2 {
    Aweme getAwemeByIndex(int i);

    IFeedViewHolder getCurFeedViewHolder();

    int getCurIndex();

    Aweme getCurrentAweme();

    int getItemCount();

    IFeedViewHolder getLeafFeedViewHolder();

    IFeedViewHolder getViewHolderByAwemeId(String str);
}
