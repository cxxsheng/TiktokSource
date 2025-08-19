package X;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.bottom.panel.AdjustVideoIntervalFragment;
import com.ss.android.ugc.aweme.davinci.bottom.panel.SelectSegmentInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS194S0101000_52;
import kotlin.jvm.internal.ALambdaS369S0300000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I6V, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I6V extends RecyclerView.Adapter<C1I6W> {
    public final C1I6X a;
    public final List<SelectSegmentInfo> b;
    public final /* synthetic */ AdjustVideoIntervalFragment c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C1I6V(AdjustVideoIntervalFragment adjustVideoIntervalFragment, C2399401Ipb callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c = adjustVideoIntervalFragment;
        this.a = callback;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(p0.getContext()), R.layout.__res_0x7f0d01ee, p0, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1I6W(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Integer numValueOf;
        float fIntValue;
        C1I6W holder = (C1I6W) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AdjustVideoIntervalFragment adjustVideoIntervalFragment = this.c;
        SelectSegmentInfo selectSegmentInfo = (SelectSegmentInfo) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        if (selectSegmentInfo != null) {
            holder.b.setTag(selectSegmentInfo.getPath());
            double d = 1000;
            int i2 = 0;
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf((selectSegmentInfo.getDuration() / d) / d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            holder.a.setText(str);
            Bitmap bitmapLIZ = this.a.LIZ(selectSegmentInfo.getDropTime(), selectSegmentInfo.getPath());
            if (bitmapLIZ != null) {
                holder.b.setImageBitmap(bitmapLIZ);
            } else {
                C1HDO c1hdo = (C1HDO) CollectionsKt___CollectionsKt.getOrNull(adjustVideoIntervalFragment.f9295t, i);
                Integer numValueOf2 = null;
                if (c1hdo != null) {
                    numValueOf = Integer.valueOf(c1hdo.LJII);
                } else {
                    numValueOf = null;
                }
                C1HDO c1hdo2 = (C1HDO) CollectionsKt___CollectionsKt.getOrNull(adjustVideoIntervalFragment.f9295t, i);
                if (c1hdo2 != null) {
                    numValueOf2 = Integer.valueOf(c1hdo2.LJI);
                }
                if (numValueOf != null && numValueOf2 != null) {
                    fIntValue = numValueOf.intValue() / numValueOf2.intValue();
                } else {
                    fIntValue = 1.0f;
                }
                int iDip2Px = (int) UIUtils.dip2Px(adjustVideoIntervalFragment.getActivity(), 40.0f);
                this.a.LIZIZ(selectSegmentInfo.getPath(), selectSegmentInfo.getDropTime(), iDip2Px, (int) (fIntValue * iDip2Px), new ALambdaS369S0300000_52(holder, this, selectSegmentInfo, 0));
            }
            View view = holder.c;
            if (i != adjustVideoIntervalFragment.x) {
                i2 = 8;
            }
            view.setVisibility(i2);
            C1373670lk2.LIZLLL(holder.b, new ALambdaS194S0101000_52(this, i, 0));
        }
    }
}
