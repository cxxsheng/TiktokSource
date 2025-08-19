package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feed.IFeedActionCallback;
import com.bytedance.android.livesdk.feed.widget.LiveTabIndicator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;

/* renamed from: X.0BFH, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BFH extends C0BF6<FeedItem> implements C0BFM {
    public final IFeedActionCallback c;
    public final LiveTabIndicator d;
    public C0BFL e;

    @Override // X.C0BF6
    public final boolean h2() {
        return true;
    }

    @Override // X.C0BFM
    public final void LJLJL(int i) {
        C0BFL c0bfl = this.e;
        if (c0bfl != null && this.d != null) {
            for (C2284211EMe c2284211EMe : c0bfl.a) {
                if (c2284211EMe.LJFF() == i) {
                    this.d.LIZIZ(c2284211EMe);
                    j2(c2284211EMe);
                }
            }
        }
    }

    public final void j2(C2284211EMe c2284211EMe) {
        HashMap map = new HashMap();
        map.put("event_belong", "live");
        map.put("event_page", "live");
        map.put("event_type", "click");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_");
        sb.append(c2284211EMe.LJ());
        map.put("event_module", StringBuilderCache.release(sb));
        C0B3N.LIZLLL("subtab_click", map);
        this.c.eo(IFeedActionCallback.FeedAction.TAB_CLICK, c2284211EMe);
    }

    public C0BFH(View view, IFeedActionCallback iFeedActionCallback) {
        super(view);
        this.d = (LiveTabIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1d7_res_0x7f0ab267);
        this.c = iFeedActionCallback;
        iFeedActionCallback.eo(IFeedActionCallback.FeedAction.SET_SWITCH_TAB_LISTENER, this);
    }

    @Override // X.C0BF6
    public final void bind(FeedItem feedItem, int i) {
        C0BFL c0bfl = (C0BFL) feedItem.item;
        this.e = c0bfl;
        this.d.setTitles(c0bfl.a);
        this.d.setOnTabClickListener(new C0BFQ() { // from class: X.0BFK
            @Override // X.C0BFQ
            public final void LIZ(C2284211EMe c2284211EMe) {
                this.LIZ.j2(c2284211EMe);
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
