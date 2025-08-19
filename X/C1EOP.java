package X;

import Y.ARunnableS180S0200000_49;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import t.TimonTransmit;

/* renamed from: X.1EOP, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EOP extends C1EOT {
    public final /* synthetic */ C1EOQ g;

    @Override // X.C1EOT
    public final int[] LLJJJIL() {
        FeedItem feedItemLLLLLZIL;
        int[] iArr = {-1, -1};
        RecyclerView recyclerView = this.g.a;
        if (recyclerView == null) {
            return iArr;
        }
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) this.g.a.getLayoutManager()).findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
            int height = this.g.a.getHeight();
            while (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                View viewFindViewByPosition = this.g.a.getLayoutManager().findViewByPosition(iFindFirstVisibleItemPosition);
                float bottom = (viewFindViewByPosition.getBottom() - viewFindViewByPosition.getTop()) * 0.7f;
                int i = (int) (height - bottom);
                if (viewFindViewByPosition.getTop() > 0 && viewFindViewByPosition.getTop() <= i && (feedItemLLLLLZIL = this.g.b.LLLLLZIL(iFindFirstVisibleItemPosition)) != null) {
                    int i2 = feedItemLLLLLZIL.type;
                    if (i2 == 1) {
                        iArr[1] = iFindFirstVisibleItemPosition;
                    } else if (i2 == 3) {
                        C0B2E c0b2e = feedItemLLLLLZIL.item;
                        if ((c0b2e instanceof HotsoonAd) && ((HotsoonAd) c0b2e).LJII() != null) {
                            iArr[1] = iFindFirstVisibleItemPosition;
                        }
                    }
                }
                if (viewFindViewByPosition.getBottom() > 0 && viewFindViewByPosition.getBottom() < bottom) {
                    iArr[0] = iFindFirstVisibleItemPosition;
                }
                iFindFirstVisibleItemPosition++;
            }
        }
        return iArr;
    }

    @Override // X.C1EOT
    public final void LLJJJJLIIL() {
        View viewFindViewByPosition = this.g.a.getLayoutManager().findViewByPosition(this.a);
        if (viewFindViewByPosition != null && viewFindViewByPosition.getBottom() > 0 && this.g.a.getParent() != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.g.d.getLayoutParams();
            marginLayoutParams.topMargin = (viewFindViewByPosition.getBottom() - marginLayoutParams.height) + ((View) this.g.a.getParent()).getPaddingTop();
            marginLayoutParams.rightMargin = this.g.a.getPaddingRight() + C1621630sBy.LIZJ(1.0f);
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId() == ThreadMethodProxy.currentThread().getId()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g.d, marginLayoutParams);
                Activity activity = this.g.e;
                if (activity != null && activity.getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.g.e.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.g.e.getWindow()).requestLayout();
                    return;
                }
                return;
            }
            TimonTransmit.android_view_View_post(this.g.d, new ARunnableS180S0200000_49(this, marginLayoutParams, 0));
            return;
        }
        this.g.d.setVisibility(4);
        this.g.LJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EOP(C1EOQ c1eoq) {
        super(c1eoq);
        this.g = c1eoq;
    }

    @Override // X.C1EOT
    public final int LLJJJJ(boolean z) {
        int i;
        RecyclerView recyclerView = this.g.a;
        if (recyclerView == null) {
            return -1;
        }
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) this.g.a.getLayoutManager()).findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
            int height = this.g.a.getHeight() / 2;
            while (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                View viewFindViewByPosition = this.g.a.getLayoutManager().findViewByPosition(iFindFirstVisibleItemPosition);
                if (viewFindViewByPosition.getTop() <= height && viewFindViewByPosition.getBottom() >= height) {
                    return iFindFirstVisibleItemPosition;
                }
                if (viewFindViewByPosition.getTop() > height && iFindFirstVisibleItemPosition - 1 >= 0) {
                    View viewFindViewByPosition2 = this.g.a.getLayoutManager().findViewByPosition(i);
                    if (viewFindViewByPosition2 != null && viewFindViewByPosition.getTop() - height >= height - viewFindViewByPosition2.getBottom()) {
                        return i;
                    }
                    return iFindFirstVisibleItemPosition;
                }
                iFindFirstVisibleItemPosition++;
            }
        }
        return -1;
    }

    @Override // X.C1EOT
    public final void LLJJIJIL(int[] iArr) {
        super.LLJJIJIL(iArr);
        FeedItem feedItemLLLLLZIL = this.g.b.LLLLLZIL(iArr[1]);
        if (feedItemLLLLLZIL != null && feedItemLLLLLZIL.type == 1) {
            Room room = (Room) feedItemLLLLLZIL.item;
            if (this.c.get(Long.valueOf(room.getId())) != null) {
                return;
            }
            this.c.put(Long.valueOf(room.getId()), Long.valueOf(System.currentTimeMillis()));
            HashMap map = new HashMap();
            map.put("enter_from_merge", "live_merge");
            map.put("enter_method", "live_cover");
            map.put("log_pb", room.getLog_pb());
            map.put("anchor_id", room.getOwnerUserIdString());
            map.put("request_id", room.getRequestId());
            map.put("room_id", String.valueOf(room.getId()));
            map.put("show_type", "stay");
            map.put("event_belong", "live_view");
            map.put("event_page", "live");
            map.put("event_type", "core");
            map.put("action_type", "click");
            C0B3N.LIZLLL("live_cover_show", map);
            int i = iArr[1];
            if (i != -1) {
                while (i > 0) {
                    i--;
                    FeedItem feedItemLLLLLZIL2 = this.g.b.LLLLLZIL(i);
                    if (feedItemLLLLLZIL2 != null && feedItemLLLLLZIL2.type == 1) {
                        Room room2 = (Room) feedItemLLLLLZIL2.item;
                        if (this.c.get(Long.valueOf(room2.getId())) == null && this.d.get(Long.valueOf(room2.getId())) == null) {
                            this.d.put(Long.valueOf(room2.getId()), Long.valueOf(System.currentTimeMillis()));
                            HashMap map2 = new HashMap();
                            map2.put("enter_from_merge", "live_merge");
                            map2.put("enter_method", "live_cover");
                            map2.put("log_pb", room2.getLog_pb());
                            map2.put("anchor_id", room2.getOwnerUserIdString());
                            map2.put("request_id", room2.getRequestId());
                            map2.put("room_id", String.valueOf(room2.getId()));
                            map2.put("show_type", "streak");
                            map2.put("event_belong", "live_view");
                            map2.put("event_page", "live");
                            map2.put("event_type", "core");
                            map2.put("event_module", this.g.l);
                            map2.put("action_type", "click");
                            C0B3N.LIZLLL("live_cover_show", map2);
                        }
                    }
                }
            }
        }
    }
}
