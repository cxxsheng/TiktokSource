package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feed.IFeedActionCallback;
import com.bytedance.android.livesdk.feed.widget.LiveTabIndicator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;

/* renamed from: X.0BFG, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BFG extends C0BF6<FeedItem> {
    public final IFeedActionCallback c;
    public final LiveTabIndicator d;

    @Override // X.C0BF6
    public final boolean h2() {
        return true;
    }

    public C0BFG(View view, IFeedActionCallback iFeedActionCallback) {
        super(view);
        this.d = (LiveTabIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1d7_res_0x7f0ab267);
        this.c = iFeedActionCallback;
    }

    @Override // X.C0BF6
    public final void bind(FeedItem feedItem, int i) {
        C0BFL c0bfl = (C0BFL) feedItem.item;
        this.d.setTitles(c0bfl.a);
        this.d.setOnTabClickListener(new C0BFQ() { // from class: X.0BFF
            @Override // X.C0BFQ
            public final void LIZ(C2284211EMe c2284211EMe) {
                C0BFG c0bfg = this.LIZ;
                c0bfg.getClass();
                HashMap map = new HashMap();
                map.put("event_belong", "live");
                map.put("event_page", "live");
                map.put("event_type", "click");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("live_");
                sb.append(c2284211EMe.LJ());
                map.put("event_module", StringBuilderCache.release(sb));
                C0B3N.LIZLLL("subtab_click", map);
                c0bfg.c.eo(IFeedActionCallback.FeedAction.TAB_CLICK, c2284211EMe);
            }
        });
        HashMap map = new HashMap();
        map.put("event_belong", "live");
        map.put("event_page", "live");
        map.put("event_type", "show");
        for (C2284211EMe c2284211EMe : c0bfl.a) {
            if (c2284211EMe.LJIJ) {
                this.d.LIZIZ(c2284211EMe);
                String strLJ = c2284211EMe.LJ();
                if (strLJ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("live_");
                    sb.append(strLJ);
                    map.put("enter_from_merge", StringBuilderCache.release(sb));
                }
            }
        }
        C0B3N.LIZLLL("subtab_show", map);
    }
}
