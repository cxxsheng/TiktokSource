package X;

import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05dH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1438005dH extends RecyclerView.Adapter<C1438105dI> {
    public final List<UrlModel> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d186c, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1438105dI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1438105dI holder = (C1438105dI) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        UrlModel urlModel = (UrlModel) ((ArrayList) this.a).get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        float f = 2;
        holder.a.setPadding((int) DuxUnitExtensionKt.LJFF(f), (int) DuxUnitExtensionKt.LJFF(f), (int) DuxUnitExtensionKt.LJFF(f), (int) DuxUnitExtensionKt.LJFF(f));
        C555440Ljf c555440Ljf = new C555440Ljf(holder.a);
        c555440Ljf.LIZ("cause_ThumbnailViewHolder");
        c555440Ljf.LIZ.setUrlModel(urlModel);
        c555440Ljf.LIZ.LJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 33, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJFF = iRoundToInt;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        holder.itemView.setTag(Integer.valueOf(i));
    }
}
