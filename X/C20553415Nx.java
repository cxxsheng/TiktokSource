package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingCommentInfo;
import com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingItemViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20553415Nx extends BaseAdapter<ServiceRatingCommentInfo> {
    public final Function2<Boolean, ServiceRatingCommentInfo, Unit> x;
    public final Function1<ServiceRatingCommentInfo, Unit> y;
    public final boolean z;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof ServiceRatingItemViewHolder) {
            Object obj = this.mItems.get(holder.getAdapterPosition());
            Function1<ServiceRatingCommentInfo, Unit> function1 = this.y;
            Intrinsics.checkNotNull(obj);
            function1.invoke(obj);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e86, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new ServiceRatingItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03a1 A[Catch: all -> 0x0408, TryCatch #2 {all -> 0x0408, blocks: (B:102:0x030a, B:104:0x0346, B:105:0x034f, B:106:0x036b, B:112:0x038b, B:116:0x0392, B:118:0x0398, B:120:0x03b8, B:119:0x03a1, B:109:0x0382), top: B:167:0x030a }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015e  */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r16v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r18v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r19v1, types: [kotlin.jvm.functions.Function1] */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r23, int r24) {
        /*
            Method dump skipped, instructions count: 1399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20553415Nx.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public C20553415Nx(Function1 onViewHolderAttachedToWindow, Function2 onDiggStatusChanged, boolean z) {
        Intrinsics.checkNotNullParameter(onDiggStatusChanged, "onDiggStatusChanged");
        Intrinsics.checkNotNullParameter(onViewHolderAttachedToWindow, "onViewHolderAttachedToWindow");
        this.x = onDiggStatusChanged;
        this.y = onViewHolderAttachedToWindow;
        this.z = z;
    }
}
