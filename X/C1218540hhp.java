package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.OrientationHelperEx;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.UiInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hhp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218540hhp {
    public final CachalotLayoutManager LIZ;
    public final C1218570hhs LIZIZ;
    public RecyclerView LIZJ;
    public final Map<View, List<Runnable>> LIZLLL;

    public final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        List list = (List) ((LinkedHashMap) this.LIZLLL).get(view);
        if (list != null) {
            ArrayList arrayList = new ArrayList(list);
            list.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            this.LIZLLL.remove(view);
        }
    }

    public C1218540hhp(CachalotLayoutManager layoutManager, C1218570hhs extraLayoutSpaceHandler) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(extraLayoutSpaceHandler, "extraLayoutSpaceHandler");
        this.LIZ = layoutManager;
        this.LIZIZ = extraLayoutSpaceHandler;
        this.LIZLLL = new LinkedHashMap();
    }

    public final void LIZ(int i, RecyclerView recyclerView, OrientationHelperEx orientationHelperEx) {
        C896500YzV c896500YzV;
        RenderInfoItem renderInfo;
        UiInfo uiInfoLIZLLL;
        float[] cardShowHideExposureRatio;
        C896500YzV c896500YzV2;
        RenderInfoItem renderInfo2;
        UiInfo uiInfoLIZLLL2;
        float[] cardShowHideExposureRatio2;
        float f;
        C896500YzV c896500YzV3;
        RenderInfoItem renderInfo3;
        UiInfo uiInfoLIZLLL3;
        float[] cardShowHideExposureRatio3;
        C896500YzV c896500YzV4;
        RenderInfoItem renderInfo4;
        UiInfo uiInfoLIZLLL4;
        float[] cardShowHideExposureRatio4;
        float f2;
        C896500YzV c896500YzV5;
        RenderInfoItem renderInfo5;
        UiInfo uiInfoLIZLLL5;
        float[] cardShowHideExposureRatio5;
        int end = orientationHelperEx.getEnd();
        if (i > 0) {
            if (!this.LIZ.LJIJJLI()) {
                for (int childCount = this.LIZ.getChildCount() - 1; -1 < childCount; childCount--) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, childCount);
                    RecyclerView.ViewHolder childViewHolder = this.LIZ.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    if ((childViewHolder instanceof C896500YzV) && (c896500YzV5 = (C896500YzV) childViewHolder) != null && (renderInfo5 = c896500YzV5.b.getRenderInfo()) != null && (uiInfoLIZLLL5 = renderInfo5.LIZLLL()) != null && (cardShowHideExposureRatio5 = uiInfoLIZLLL5.getCardShowHideExposureRatio()) != null && cardShowHideExposureRatio5.length >= 1) {
                        int decoratedStart = orientationHelperEx.getDecoratedStart(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        if (orientationHelperEx.getDecoratedEnd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) <= end) {
                            break;
                        }
                        if (cardShowHideExposureRatio5.length > 1) {
                            float f3 = cardShowHideExposureRatio5[0];
                            float fMin = (Math.min(r2, end) - Math.max(decoratedStart, 0)) / viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight();
                            float fMin2 = (Math.min(r2 - i, end) - Math.max(decoratedStart - i, 0)) / viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight();
                            if (fMin < f3 && fMin2 >= f3) {
                                c896500YzV5.b.onEffectiveShow(fMin2, this.LIZ.f);
                            }
                        }
                    }
                }
                int childCount2 = this.LIZ.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i2);
                    RecyclerView.ViewHolder childViewHolder2 = this.LIZ.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
                    if ((childViewHolder2 instanceof C896500YzV) && (c896500YzV4 = (C896500YzV) childViewHolder2) != null && (renderInfo4 = c896500YzV4.b.getRenderInfo()) != null && (uiInfoLIZLLL4 = renderInfo4.LIZLLL()) != null && (cardShowHideExposureRatio4 = uiInfoLIZLLL4.getCardShowHideExposureRatio()) != null && cardShowHideExposureRatio4.length >= 1) {
                        if (cardShowHideExposureRatio4.length == 2) {
                            f2 = cardShowHideExposureRatio4[1];
                        } else {
                            f2 = cardShowHideExposureRatio4[0];
                        }
                        int decoratedStart2 = orientationHelperEx.getDecoratedStart(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
                        int decoratedEnd = orientationHelperEx.getDecoratedEnd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
                        if (decoratedStart2 < 0) {
                            float fMin3 = (Math.min(decoratedEnd, end) - Math.max(decoratedStart2, 0)) / viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getHeight();
                            float fMin4 = (Math.min(decoratedEnd - i, end) - Math.max(decoratedStart2 - i, 0)) / viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getHeight();
                            if (fMin3 >= f2 && fMin4 < f2) {
                                c896500YzV4.b.onEffectiveHide(fMin4, this.LIZ.f);
                            }
                        } else {
                            return;
                        }
                    }
                }
                return;
            }
            return;
        }
        if (i < 0) {
            if (!this.LIZ.LJIJJLI()) {
                int childCount3 = this.LIZ.getChildCount();
                for (int i3 = 0; i3 < childCount3; i3++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i3);
                    RecyclerView.ViewHolder childViewHolder3 = this.LIZ.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3);
                    if ((childViewHolder3 instanceof C896500YzV) && (c896500YzV3 = (C896500YzV) childViewHolder3) != null && (renderInfo3 = c896500YzV3.b.getRenderInfo()) != null && (uiInfoLIZLLL3 = renderInfo3.LIZLLL()) != null && (cardShowHideExposureRatio3 = uiInfoLIZLLL3.getCardShowHideExposureRatio()) != null && cardShowHideExposureRatio3.length >= 1) {
                        int decoratedStart3 = orientationHelperEx.getDecoratedStart(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3);
                        int decoratedEnd2 = orientationHelperEx.getDecoratedEnd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3);
                        if (decoratedStart3 >= 0) {
                            break;
                        }
                        if (cardShowHideExposureRatio3.length > 1) {
                            float f4 = cardShowHideExposureRatio3[0];
                            float fMin5 = (Math.min(decoratedEnd2, end) - Math.max(decoratedStart3, 0)) / viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getHeight();
                            float fMin6 = (Math.min(decoratedEnd2 - i, end) - Math.max(decoratedStart3 - i, 0)) / viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getHeight();
                            if (fMin5 < f4 && fMin6 >= f4) {
                                c896500YzV3.b.onEffectiveShow(fMin6, this.LIZ.f);
                            }
                        }
                    }
                }
                for (int childCount4 = this.LIZ.getChildCount() - 1; -1 < childCount4; childCount4--) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, childCount4);
                    RecyclerView.ViewHolder childViewHolder4 = this.LIZ.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4);
                    if ((childViewHolder4 instanceof C896500YzV) && (c896500YzV2 = (C896500YzV) childViewHolder4) != null && (renderInfo2 = c896500YzV2.b.getRenderInfo()) != null && (uiInfoLIZLLL2 = renderInfo2.LIZLLL()) != null && (cardShowHideExposureRatio2 = uiInfoLIZLLL2.getCardShowHideExposureRatio()) != null && cardShowHideExposureRatio2.length >= 1) {
                        if (cardShowHideExposureRatio2.length == 2) {
                            f = cardShowHideExposureRatio2[1];
                        } else {
                            f = cardShowHideExposureRatio2[0];
                        }
                        int decoratedStart4 = orientationHelperEx.getDecoratedStart(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4);
                        if (orientationHelperEx.getDecoratedEnd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4) > end) {
                            float fMin7 = (Math.min(r2, end) - Math.max(decoratedStart4, 0)) / viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getHeight();
                            float fMin8 = (Math.min(r2 - i, end) - Math.max(decoratedStart4 - i, 0)) / viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getHeight();
                            if (fMin7 >= f && fMin8 < f) {
                                c896500YzV2.b.onEffectiveHide(fMin8, this.LIZ.f);
                            }
                        } else {
                            return;
                        }
                    }
                }
                return;
            }
            return;
        }
        int childCount5 = this.LIZ.getChildCount();
        for (int i4 = 0; i4 < childCount5; i4++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i4);
            RecyclerView.ViewHolder childViewHolder5 = this.LIZ.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5);
            if ((childViewHolder5 instanceof C896500YzV) && (c896500YzV = (C896500YzV) childViewHolder5) != null && (renderInfo = c896500YzV.b.getRenderInfo()) != null && (uiInfoLIZLLL = renderInfo.LIZLLL()) != null && (cardShowHideExposureRatio = uiInfoLIZLLL.getCardShowHideExposureRatio()) != null && cardShowHideExposureRatio.length >= 1) {
                int decoratedStart5 = orientationHelperEx.getDecoratedStart(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5);
                int decoratedEnd3 = orientationHelperEx.getDecoratedEnd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5);
                if (cardShowHideExposureRatio.length > 1) {
                    float fMin9 = (Math.min(decoratedEnd3, end) - Math.max(decoratedStart5, 0)) / viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5.getHeight();
                    if (fMin9 >= cardShowHideExposureRatio[0]) {
                        c896500YzV.b.onEffectiveShow(fMin9, this.LIZ.f);
                    }
                }
            }
        }
    }
}
