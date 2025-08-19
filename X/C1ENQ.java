package X;

import Y.AConsumerS136S0100000_49;
import Y.AConsumerS182S0000000_19;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.performance.TimeCostUtil;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.common.utility.Lists;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1ENQ, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1ENQ extends AbstractC289750BHe<FeedItem> {
    public final PublishSubject<Object> A;
    public final PublishSubject<Object> B;
    public final PublishSubject<Boolean> C;
    public final PublishSubject<Object> D;
    public boolean E;
    public boolean F;

    /* renamed from: t, reason: collision with root package name */
    public final TransmitHandler f4794t;
    public FeedDataKey u;
    public final InterfaceC2284511ENi v;
    public final Map<String, Long> w;
    public final Map<String, Long> x;
    public Map<String, Long> y;
    public final PublishSubject<FeedItem> z;

    public abstract int LLLLLZL(int i);

    public static void LLLLZ(Map map) {
        if (map != null) {
            HashMap map2 = (HashMap) map;
            if (map2.size() != 0) {
                map2.clear();
            }
        }
    }

    @Override // X.C1ENT
    public final int LLLLLLJ(Object obj) {
        FeedItem feedItem = (FeedItem) obj;
        if (feedItem == null) {
            return -8888;
        }
        return LLLLLZL(feedItem.type);
    }

    public final FeedItem LLLLLZIL(int i) {
        InterfaceC2284521ENj interfaceC2284521ENjLJFF = this.v.LJFF(this.u);
        if (interfaceC2284521ENjLJFF == null || Lists.isEmpty(interfaceC2284521ENjLJFF.B2()) || i < 0 || i >= interfaceC2284521ENjLJFF.B2().size() || ((FeedItem) this.v.LJFF(this.u).B2().get(i)).item == null) {
            return null;
        }
        return interfaceC2284521ENjLJFF.LK0(((FeedItem) this.v.LJFF(this.u).B2().get(i)).item.getMixId());
    }

    public final void LLLLZI(boolean z) {
        this.F = z;
        if (!z) {
            LLLLZ(this.w);
        } else {
            Map<String, Long> map = this.y;
            if (map != null && ((HashMap) map).size() != 0) {
                long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
                Iterator it = ((HashMap) this.y).entrySet().iterator();
                while (it.hasNext()) {
                    Object key = ((Map.Entry) it.next()).getKey();
                    ((HashMap) this.w).put(key, Long.valueOf(jCurrentTimeMillis));
                }
                ((HashMap) this.y).clear();
                this.y = null;
            }
        }
        this.C.onNext(Boolean.valueOf(z));
    }

    @Override // X.C1ENT, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        FeedItem item;
        C0B2E c0b2e;
        super.onViewAttachedToWindow(viewHolder);
        if (this.E) {
            return;
        }
        int adapterPosition = viewHolder.getAdapterPosition();
        if (adapterPosition >= 0 && adapterPosition < getItemCount() && (item = getItem(adapterPosition)) != null && (c0b2e = item.item) != null) {
            String mixId = c0b2e.getMixId();
            if (this.F) {
                if (((HashMap) this.w).get(mixId) == null) {
                    ((HashMap) this.w).put(mixId, Long.valueOf(TimeUtils.currentTimeMillis()));
                }
            } else {
                if (this.y == null) {
                    this.y = new HashMap();
                }
                ((HashMap) this.y).put(mixId, -1L);
            }
        }
        TimeCostUtil.Tag tag = TimeCostUtil.Tag.LiveFeedInit;
        TimeCostUtil.LIZIZ("viewholder", viewHolder.getClass().toString());
        C1132004Od c1132004Od = C1132004Od.LIZ;
        tag.name();
        c1132004Od.getClass();
    }

    @Override // X.C1ENT, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        FeedItem item;
        C0B2E c0b2e;
        super.onViewDetachedFromWindow(viewHolder);
        int adapterPosition = viewHolder.getAdapterPosition();
        if (adapterPosition >= 0 && adapterPosition < getItemCount() && (item = getItem(adapterPosition)) != null && (c0b2e = item.item) != null) {
            String mixId = c0b2e.getMixId();
            if (((HashMap) this.w).get(mixId) != null) {
                long jLongValue = ((Long) ((HashMap) this.w).get(mixId)).longValue();
                Long l = (Long) ((HashMap) this.x).get(mixId);
                if (l == null) {
                    l = 0L;
                }
                ((HashMap) this.x).put(mixId, Long.valueOf(l.longValue() + (TimeUtils.currentTimeMillis() - jLongValue)));
                ((HashMap) this.w).remove(mixId);
            }
        }
    }

    public C1ENQ(Map<Integer, C0B4K> map, InterfaceC2284511ENi interfaceC2284511ENi) {
        this(new C289730BHc(), map, interfaceC2284511ENi);
    }

    public C1ENQ(DiffUtil.ItemCallback<FeedItem> itemCallback, Map<Integer, C0B4K> map, InterfaceC2284511ENi interfaceC2284511ENi) {
        super(itemCallback, map);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseFeedAdapter_<init>_preloadHandler");
        this.f4794t = transmitHandler;
        PublishSubject<FeedItem> publishSubjectCreate = PublishSubject.create();
        this.z = publishSubjectCreate;
        this.A = PublishSubject.create();
        this.B = PublishSubject.create();
        this.C = PublishSubject.create();
        this.D = PublishSubject.create();
        this.F = true;
        this.v = interfaceC2284511ENi;
        this.w = new HashMap();
        this.x = new HashMap();
        publishSubjectCreate.subscribe(new AConsumerS136S0100000_49(this, 54), new AConsumerS182S0000000_19(1));
    }
}
