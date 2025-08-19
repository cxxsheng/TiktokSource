package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.feed.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;

/* renamed from: X.1EOQ, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EOQ extends C1EOS {
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public C1EOR f4806m;
    public C1EOP n;
    public final C0BEM o;
    public boolean p;
    public long q;

    @Override // X.C1EOS, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1EOS
    public final void LIZIZ() {
        LJI();
    }

    @Override // X.C1EOS
    public final boolean LIZ() {
        if (this.p) {
            return LiveFeedSettings.LIVE_FEED_ENABLE_PREVIEW.getValue().booleanValue();
        }
        return true;
    }

    public final C1EOT LJFF() {
        if (this.p) {
            if (this.f4806m == null) {
                this.f4806m = new C1EOR(this);
            }
            return this.f4806m;
        }
        if (this.n == null) {
            this.n = new C1EOP(this);
        }
        return this.n;
    }

    public final void LJI() {
        if (this.q < 0) {
            return;
        }
        HashMap map = new HashMap();
        map.put("event_belong", "live_view");
        map.put("event_page", "live");
        C0BEM c0bem = this.o;
        if (c0bem != null && c0bem.a7() != null) {
            this.l = this.o.a7().LJ();
        }
        map.put("enter_from_merge", "live_merge");
        map.put("enter_method", "live_cover");
        map.put("event_module", this.l);
        C1EOT c1eot = this.f;
        if (c1eot != null && c1eot.LLJJJJJIL() != null) {
            Room roomLLJJJJJIL = this.f.LLJJJJJIL();
            map.put("log_pb", roomLLJJJJJIL.getLog_pb());
            map.put("anchor_id", String.valueOf(roomLLJJJJJIL.getOwnerUserIdString()));
            map.put("request_id", roomLLJJJJJIL.getRequestId());
            map.put("room_id", String.valueOf(roomLLJJJJJIL.getId()));
            map.put("live_type", C0C7G.LIZ(roomLLJJJJJIL.getStreamType()));
            map.putAll(C0C7G.LIZIZ(roomLLJJJJJIL));
        }
        map.put("duration", String.valueOf(System.currentTimeMillis() - this.q));
        map.put("action_type", "click");
        C921700Zz3.LJFF(map);
        C0B3N.LIZLLL("live_window_duration", map);
        this.q = -1L;
    }

    public final void LJII(boolean z) {
        C1EOT c1eot;
        this.p = z;
        if (!LIZ()) {
            RecyclerView recyclerView = this.a;
            if (recyclerView != null && (c1eot = this.f) != null) {
                recyclerView.removeOnScrollListener(c1eot);
                this.f.reset();
                return;
            }
            return;
        }
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 == null) {
            return;
        }
        C1EOT c1eot2 = this.f;
        if (c1eot2 != null) {
            recyclerView2.removeOnScrollListener(c1eot2);
            this.f.reset();
            this.b.unregisterAdapterDataObserver(this.j);
        }
        C1EOT c1eotLJFF = LJFF();
        this.f = c1eotLJFF;
        if (c1eotLJFF == null) {
            return;
        }
        this.a.addOnScrollListener(c1eotLJFF);
        this.b.registerAdapterDataObserver(this.j);
        BannerSwipeRefreshLayout bannerSwipeRefreshLayout = this.c;
        if (bannerSwipeRefreshLayout != null) {
            bannerSwipeRefreshLayout.setStartEndRefreshListener(new C1EOY(this));
        }
        if (this.f.b > 0) {
            LJ();
        }
        LIZLLL();
    }

    public C1EOQ(C1EOW c1eow, C0BEM c0bem) {
        super(c1eow);
        this.l = c1eow.me();
        this.o = c0bem;
    }
}
