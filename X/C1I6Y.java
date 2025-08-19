package X;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.bottom.panel.AdjustVideoIntervalFragmentV2;
import com.ss.android.ugc.aweme.davinci.bottom.panel.SelectSegmentInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS194S0101000_52;
import kotlin.jvm.internal.ALambdaS369S0300000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I6Y, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I6Y extends RecyclerView.Adapter<C1I6Z> {
    public final InterfaceC2381931I6a a;
    public long b;
    public final List<SelectSegmentInfo> c;
    public final /* synthetic */ AdjustVideoIntervalFragmentV2 d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public C1I6Y(AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV2, C2399411Ipc callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = adjustVideoIntervalFragmentV2;
        this.a = callback;
        this.b = -1L;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(p0.getContext()), R.layout.__res_0x7f0d01ef, p0, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1I6Z(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Integer numValueOf;
        float fIntValue;
        C1I6Z holder = (C1I6Z) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV2 = this.d;
        SelectSegmentInfo selectSegmentInfo = (SelectSegmentInfo) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        if (selectSegmentInfo != null) {
            holder.b.setTag(selectSegmentInfo.getPath());
            double d = 1000;
            int i2 = 0;
            String str = String.format("%.1fs", Arrays.copyOf(new Object[]{Double.valueOf(((selectSegmentInfo.getEnd() - selectSegmentInfo.getStart()) / d) / d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            holder.a.setText(str);
            Bitmap bitmapLIZ = this.a.LIZ(selectSegmentInfo.getDropTime(), selectSegmentInfo.getPath());
            if (bitmapLIZ != null) {
                holder.b.setImageBitmap(bitmapLIZ);
            } else {
                C1HDO c1hdo = (C1HDO) CollectionsKt___CollectionsKt.getOrNull(adjustVideoIntervalFragmentV2.f9296t, i);
                Integer numValueOf2 = null;
                if (c1hdo != null) {
                    numValueOf = Integer.valueOf(c1hdo.LJII);
                } else {
                    numValueOf = null;
                }
                C1HDO c1hdo2 = (C1HDO) CollectionsKt___CollectionsKt.getOrNull(adjustVideoIntervalFragmentV2.f9296t, i);
                if (c1hdo2 != null) {
                    numValueOf2 = Integer.valueOf(c1hdo2.LJI);
                }
                if (numValueOf != null && numValueOf2 != null) {
                    fIntValue = numValueOf.intValue() / numValueOf2.intValue();
                } else {
                    fIntValue = 1.0f;
                }
                int iDip2Px = (int) UIUtils.dip2Px(adjustVideoIntervalFragmentV2.getActivity(), 40.0f);
                this.a.LIZIZ(selectSegmentInfo.getPath(), selectSegmentInfo.getDropTime(), iDip2Px, (int) (fIntValue * iDip2Px), new ALambdaS369S0300000_52(holder, this, selectSegmentInfo, 1));
            }
            View view = holder.c;
            if (i != adjustVideoIntervalFragmentV2.x) {
                i2 = 8;
            }
            view.setVisibility(i2);
            C1373670lk2.LIZLLL(holder.b, new ALambdaS194S0101000_52(this, i, 1));
        }
    }
}
