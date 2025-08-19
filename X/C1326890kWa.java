package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.lynx.horizontallist.HotSpotHorizontalPhotoViewHolder;
import com.ss.android.ugc.aweme.hotspot.lynx.horizontallist.HotspotHorizontalLiveViewHolder;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326890kWa extends RecyclerView.Adapter<AbstractC1326900kWb> {
    public final C1327020kWn a;
    public final C1326920kWd b;
    public List<? extends Aweme> c;
    public final Set<AbstractC1326900kWb> d;
    public String e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Aweme aweme = this.c.get(i);
        if (C21629519e6.LJJJIL(aweme)) {
            return 2;
        }
        if (aweme.isLive()) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC1326900kWb holder = (AbstractC1326900kWb) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        this.d.add(holder);
        holder.onViewAttachedToWindow();
        C1327020kWn c1327020kWn = this.a;
        C1326910kWc c1326910kWc = holder.f;
        c1327020kWn.getClass();
        if (c1326910kWc != null) {
            c1326910kWc.LIZ = 0;
            c1327020kWn.LJFF.add(c1326910kWc);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC1326900kWb holder = (AbstractC1326900kWb) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        this.d.remove(holder);
        holder.onViewDetachedFromWindow();
        C1327020kWn c1327020kWn = this.a;
        C1326910kWc c1326910kWc = holder.f;
        if (c1326910kWc != null) {
            c1327020kWn.LJFF.remove(c1326910kWc);
            C1327020kWn.LIZIZ(c1326910kWc);
        } else {
            c1327020kWn.getClass();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1326900kWb holder = (AbstractC1326900kWb) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2(this.c.get(i), this.c, this.b, this.e, i);
    }

    public C1326890kWa(C1327020kWn mViewScrollStateManager, C1326920kWd mViewParam) {
        Intrinsics.checkNotNullParameter(mViewScrollStateManager, "mViewScrollStateManager");
        Intrinsics.checkNotNullParameter(mViewParam, "mViewParam");
        this.a = mViewScrollStateManager;
        this.b = mViewParam;
        this.c = CollectionsKt__CollectionsKt.emptyList();
        this.d = new LinkedHashSet();
        this.e = "";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    int i2 = C1326860kWX.o;
                    return C1326870kWY.LIZ(parent);
                }
                int i3 = HotSpotHorizontalPhotoViewHolder.o;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d15e5, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new HotSpotHorizontalPhotoViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            int i4 = HotspotHorizontalLiveViewHolder.f10429m;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d15e4, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new HotspotHorizontalLiveViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        int i5 = C1326860kWX.o;
        return C1326870kWY.LIZ(parent);
    }
}
