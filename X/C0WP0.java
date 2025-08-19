package X;

import Y.ACListenerS21S0300000_20;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.newdetail.widget.trip.TripPoiHeadAdapter$showTypeChangeListener$1;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS17S0102000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WP0, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WP0 extends RecyclerView.Adapter<C164E> {
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final String f;
    public final C164Y g;
    public final C0WEO h;
    public List<? extends PoiPhoto> i;
    public List<Integer> j;
    public final HashMap<Integer, WeakReference<C164E>> k;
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
        C164E holder = (C164E) viewHolder;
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
        RecyclerView.ViewHolder c165n;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2949, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            c165n = new C165U(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.d, this.e, this.f, this.h);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2947, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            c165n = new C165N(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.l, this.j, this.b, this.c, this.d, this.e);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS21S0300000_20(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c165n, this, 24));
        return c165n;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.newdetail.widget.trip.TripPoiHeadAdapter$showTypeChangeListener$1] */
    public C0WP0(boolean z, int i, boolean z2, int i2, String poiEnterId, C164Y c164y, C164X c164x) {
        Intrinsics.checkNotNullParameter(poiEnterId, "poiEnterId");
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = i2;
        this.e = 0;
        this.f = poiEnterId;
        this.g = c164y;
        this.h = c164x;
        this.k = new HashMap<>();
        this.l = new C165R() { // from class: com.ss.android.ugc.aweme.newdetail.widget.trip.TripPoiHeadAdapter$showTypeChangeListener$1
            @Override // X.C165R
            public final void LIZ(int i3, int i4) {
                Integer numValueOf;
                if (i3 >= 0) {
                    List<? extends PoiPhoto> list = this.LIZ.i;
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    Intrinsics.checkNotNull(numValueOf);
                    if (i3 < numValueOf.intValue()) {
                        List<Integer> list2 = this.LIZ.j;
                        if (list2 != null && list2.get(i3).intValue() == i4) {
                            return;
                        }
                        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS17S0102000_20(this.LIZ, i3, i4, 2));
                    }
                }
            }
        };
    }
}
