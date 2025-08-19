package X;

import android.view.View;
import android.widget.ViewFlipper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0BF5, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BF5 extends C0BF6<FeedItem> {
    public final ViewFlipper c;

    public C0BF5(View view) {
        super(view);
        this.c = (ViewFlipper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kmu);
    }

    @Override // X.C0BF6
    public final void bind(FeedItem feedItem, int i) {
        feedItem.item.getClass();
        this.c.stopFlipping();
        this.c.setVisibility(8);
    }
}
