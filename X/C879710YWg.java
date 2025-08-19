package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.result.ECSearchEmptyView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879710YWg extends RecyclerView.ViewHolder implements ICommonSearchViewHolder {
    public static final /* synthetic */ int c = 0;
    public final Fragment a;
    public final ECSearchEmptyView b;

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return true;
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewAttachedToWindow() {
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewDetachedFromWindow() {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder, X.InterfaceC890150YpG
    public final void setMobParam(ECSearchMobParam param, ECSearchParam eCSearchParam) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void onAdapterViewRecycled() {
        ICommonSearchViewHolder.DefaultImpls.onAdapterViewRecycled(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C879710YWg(Fragment fragment, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = (ECSearchEmptyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w7p);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[PHI: r3 r4
      0x0020: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:9:0x001e, B:7:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x0020: PHI (r4v3 int) = (r4v1 int), (r4v4 int) binds: [B:9:0x001e, B:7:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c A[PHI: r3 r4
      0x001c: PHI (r3v0 java.lang.String) = (r3v3 java.lang.String), (r3v4 java.lang.String) binds: [B:7:0x001a, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r4v1 int) = (r4v4 int), (r4v5 int) binds: [B:7:0x001a, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLZ(java.lang.String r6, int r7, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r8) {
        /*
            r5 = this;
            java.lang.String r0 = "commodity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "layoutType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            androidx.fragment.app.Fragment r0 = r5.a
            X.0Ypj r0 = X.C879680YWd.LIZ(r0)
            if (r0 == 0) goto L2d
            int r4 = r0.b
            java.lang.String r3 = r0.d
            if (r3 != 0) goto L1c
        L18:
            java.lang.String r3 = "goods"
            if (r0 == 0) goto L20
        L1c:
            com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene r2 = r0.c
            if (r2 != 0) goto L22
        L20:
            com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene r2 = com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene.EC_SEARCH
        L22:
            android.view.View r1 = r5.itemView
            X.0YWh r0 = new X.0YWh
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
            return
        L2d:
            r4 = 1
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C879710YWg.LJLZ(java.lang.String, int, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):void");
    }
}
