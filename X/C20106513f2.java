package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;

/* renamed from: X.13f2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20106513f2<T> implements Observer {
    public static final C20106513f2<T> a = new C20106513f2<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        VideoItemParams videoItemParams;
        IFeedViewHolder curFeedViewHolder;
        FeedFirstFrameParam feedFirstFrameParam = (FeedFirstFrameParam) obj;
        C20106413f1 c20106413f1 = C20106413f1.LIZ;
        feedFirstFrameParam.getId();
        IBaseListFragmentPanel listFragmentPanel = feedFirstFrameParam.getListFragmentPanel();
        if (listFragmentPanel != null && (curFeedViewHolder = listFragmentPanel.getCurFeedViewHolder()) != null) {
            videoItemParams = curFeedViewHolder.getVideoItemParams();
        } else {
            videoItemParams = null;
        }
        c20106413f1.getClass();
        InterfaceC20107513fC interfaceC20107513fCLIZ = C20106413f1.LIZ();
        if (interfaceC20107513fCLIZ != null) {
            interfaceC20107513fCLIZ.LIZ(videoItemParams);
        }
    }
}
