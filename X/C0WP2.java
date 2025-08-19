package X;

import X.C830980Wc1;
import Y.ACListenerS21S0300000_20;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.locallife.poi.newdetail.widget.trip.TripPoiHeadAdapter$showTypeChangeListener$1;
import com.bytedance.locallife.poi.utils.PoiSaaSUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS17S0102000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WP2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WP2 extends RecyclerView.Adapter<AbstractC207579164o> {
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final String f;
    public final AnonymousClass1654 g;
    public final C0WEP h;
    public List<? extends PoiPhoto> i;
    public List<Integer> j;
    public final HashMap<Integer, WeakReference<AbstractC207579164o>> k;
    public final TripPoiHeadAdapter$showTypeChangeListener$1 l;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends PoiPhoto> list = this.i;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        PoiPhoto poiPhoto;
        List<? extends PoiPhoto> list = this.i;
        if (list != null && (poiPhoto = list.get(i)) != null && poiPhoto.mediaType == 1) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC207579164o holder = (AbstractC207579164o) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.k.put(Integer.valueOf(i), new WeakReference<>(holder));
        List<? extends PoiPhoto> list = this.i;
        if (list != null && i >= 0 && i < list.size()) {
            holder.i2(list.get(i), this.b, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        RecyclerView.ViewHolder c165m;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2d38, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(parent.context).inf…ead_video, parent, false)");
            c165m = new C165V(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.d, this.e, this.f, this.h);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2d36, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(parent.context).inf…ead_image, parent, false)");
            c165m = new C165M(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.l, this.j, this.b, this.c, this.d, this.e);
        }
        if (!PoiSaaSUtils.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS21S0300000_20(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c165m, this, 0));
        }
        return c165m;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.locallife.poi.newdetail.widget.trip.TripPoiHeadAdapter$showTypeChangeListener$1] */
    public C0WP2(boolean z, int i, boolean z2, int i2, int i3, String poiEnterId, AnonymousClass1654 anonymousClass1654, AnonymousClass1653 anonymousClass1653) {
        Intrinsics.checkNotNullParameter(poiEnterId, "poiEnterId");
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = i2;
        this.e = i3;
        this.f = poiEnterId;
        this.g = anonymousClass1654;
        this.h = anonymousClass1653;
        this.k = new HashMap<>();
        this.l = new C165Q() { // from class: com.bytedance.locallife.poi.newdetail.widget.trip.TripPoiHeadAdapter$showTypeChangeListener$1
            @Override // X.C165Q
            public final void LIZ(int i4, int i5) {
                Integer numValueOf;
                if (i4 >= 0) {
                    List<? extends PoiPhoto> list = this.LIZ.i;
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    Intrinsics.checkNotNull(numValueOf);
                    if (i4 < numValueOf.intValue()) {
                        List<Integer> list2 = this.LIZ.j;
                        if (list2 != null && list2.get(i4).intValue() == i5) {
                            return;
                        }
                        C830980Wc1.LIZIZ(0L, new ALambdaS17S0102000_20(this.LIZ, i4, i5, 1));
                    }
                }
            }
        };
    }
}
