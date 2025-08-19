package X;

import android.util.LruCache;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.ss.android.ugc.aweme.discover.widget.SearchHorizontalSlideAlbumLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Xza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC871070Xza implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SearchHorizontalSlideAlbumLayout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Aweme c;

    public RunnableC871070Xza(SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout, int i, Aweme aweme) {
        this.a = searchHorizontalSlideAlbumLayout;
        this.b = i;
        this.c = aweme;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindViewWithTag;
        String aid;
        String aid2;
        SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout = this.a;
        int i = this.b;
        RecyclerView recyclerView = searchHorizontalSlideAlbumLayout.b;
        String aid3 = null;
        if (recyclerView != null && (viewFindViewWithTag = recyclerView.findViewWithTag(Integer.valueOf(i))) != null) {
            Aweme aweme = this.c;
            LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
            if (aweme != null) {
                aid = aweme.getAid();
                aid2 = aweme.getAid();
            } else {
                aid = null;
                aid2 = null;
            }
            SlidesStaggerScaleAnimStore.LJII(aid, aid2, viewFindViewWithTag, false, false, null);
        }
        Aweme aweme2 = this.c;
        if (aweme2 != null) {
            aid3 = aweme2.getAid();
        }
        EventBusWrapper.post(new C871120Xzf(aid3));
    }
}
