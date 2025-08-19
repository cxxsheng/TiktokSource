package X;

import android.view.View;
import android.view.Window;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zbO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906470zbO {
    public final C1907590zdC LIZ;
    public final PoiChainDurationMonitor LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public boolean LJ;

    public C1906470zbO(long j, Window window, View view, boolean z, int i) {
        String str;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(view, "view");
        PoiChainDurationMonitor poiChainDurationMonitor = new PoiChainDurationMonitor("poi_choose_page", null, j, null, 26);
        this.LIZIZ = poiChainDurationMonitor;
        if (z) {
            str = "location_shop";
        } else {
            str = "location";
        }
        poiChainDurationMonitor.LJFF("tabs", str);
        poiChainDurationMonitor.LJFF("default_selected_tab", String.valueOf(i));
        C1907590zdC c1907590zdC = new C1907590zdC("poi_choose_page", view, window, j, 0, 0.0f, false, null, false, 2032);
        this.LIZ = c1907590zdC;
        c1907590zdC.LIZ(new FmpCallback() { // from class: X.0zbj
            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final boolean canStartCalculate() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final String getViewGroupName(View view2) {
                return FmpCallback.DefaultImpls.getViewGroupName(this, view2);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            @Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "View#setTag(R.id.poi_dynamic_fmp_invalid_view_mark,true)", imports = {}))
            public final boolean isViewValid(View view2) {
                return FmpCallback.DefaultImpls.isViewValid(this, view2);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final boolean needCalculateCardFmp(View view2) {
                return FmpCallback.DefaultImpls.needCalculateCardFmp(this, view2);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final void onFmpResult(FmpCallback.Type type, long j2, long j3, FmpCallback.Metrics metrics) {
                boolean z2;
                String str2;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(metrics, "metrics");
                C1903590zWk c1903590zWk = C1903590zWk.LIZ;
                String type2 = String.valueOf(type.ordinal());
                String totalCost = String.valueOf(metrics.LIZ);
                String totalCount = String.valueOf(metrics.LIZIZ);
                if (this.LIZ.LIZLLL > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                synchronized (c1903590zWk) {
                    Intrinsics.checkNotNullParameter(type2, "type");
                    Intrinsics.checkNotNullParameter(totalCost, "totalCost");
                    Intrinsics.checkNotNullParameter(totalCount, "totalCount");
                    C1906470zbO c1906470zbO = C1903590zWk.LIZIZ;
                    if (c1906470zbO != null) {
                        if (!c1906470zbO.LJ) {
                            PoiChainDurationMonitor poiChainDurationMonitor2 = c1906470zbO.LIZIZ;
                            C1015760cQl c1015760cQl = new C1015760cQl("poi_fmp_complete");
                            c1015760cQl.LIZLLL = true;
                            c1015760cQl.LIZ("type", type2);
                            c1015760cQl.LIZ("total_cost", totalCost);
                            c1015760cQl.LIZ("total_count", totalCount);
                            if (z2) {
                                str2 = ProfileManager.VERSION;
                            } else {
                                str2 = "0";
                            }
                            c1015760cQl.LIZ("repeat_request", str2);
                            c1015760cQl.LIZIZ = j3;
                            poiChainDurationMonitor2.LIZLLL(c1015760cQl.LIZJ());
                        }
                    }
                }
                this.LIZ.LJ = true;
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final void onCardStateChange(View view2, boolean z2, boolean z3, long j2, long j3) {
                FmpCallback.DefaultImpls.onCardStateChange(this, view2, z2, z3, j2, j3);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final void onCalculateLayoutChange(long j2, long j3, int i2, int i3, int i4, int i5, float f, float f2, boolean z2) {
                FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j2, j3, i2, i3, i4, i5, f, f2, z2);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final void onCalculateLayoutChange(long j2, long j3, byte[] bArr, byte[] bArr2, int i2, int i3, int i4, int i5, float f, float f2, boolean z2, DiffResult diffResult) {
                FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j2, j3, bArr, bArr2, i2, i3, i4, i5, f, f2, z2, diffResult);
            }
        });
        c1907590zdC.LIZIZ();
    }
}
