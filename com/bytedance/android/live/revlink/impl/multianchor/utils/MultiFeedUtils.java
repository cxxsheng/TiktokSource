package com.bytedance.android.live.revlink.impl.multianchor.utils;

import X.C05FN;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiFeedUtils {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ViewIndex {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ViewIndex[] $VALUES;
        public static final ViewIndex INDEX_0;
        public static final ViewIndex INDEX_FRONT;

        public static EnumEntries<ViewIndex> getEntries() {
            return $ENTRIES;
        }

        public static ViewIndex[] values() {
            return (ViewIndex[]) $VALUES.clone();
        }

        static {
            ViewIndex viewIndex = new ViewIndex("INDEX_0", 0);
            INDEX_0 = viewIndex;
            ViewIndex viewIndex2 = new ViewIndex("INDEX_FRONT", 1);
            INDEX_FRONT = viewIndex2;
            ViewIndex[] viewIndexArr = {viewIndex, viewIndex2};
            $VALUES = viewIndexArr;
            $ENTRIES = EnumEntriesKt.enumEntries(viewIndexArr);
        }

        public static ViewIndex valueOf(String str) {
            return (ViewIndex) Enum.valueOf(ViewIndex.class, str);
        }

        public ViewIndex(String str, int i) {
        }
    }

    public static void LIZIZ(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._1aq_res_0x7f0ab1de);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._1ao_res_0x7f0ab1dc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
    }

    public static void LIZ(FrameLayout frameLayout, HSImageView hSImageView, FrameLayout.LayoutParams layoutParams, ViewIndex viewIndex) {
        if (viewIndex == ViewIndex.INDEX_0) {
            frameLayout.addView(hSImageView, 0, layoutParams);
        } else {
            if (viewIndex != ViewIndex.INDEX_FRONT) {
                return;
            }
            frameLayout.addView(hSImageView, layoutParams);
        }
    }

    public static void LJFF(FrameLayout container, int i, int i2, ViewIndex index) {
        FrameLayout.LayoutParams layoutParams;
        View view;
        View view2;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(index, "index");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._1aq_res_0x7f0ab1de);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            HSImageView hSImageView = new HSImageView(container.getContext());
            hSImageView.setId(R.id._1aq_res_0x7f0ab1de);
            SceneContextHookUtil.setViewInvokePoint(hSImageView, "com.bytedance.android.live.revlink.impl.multianchor.utils.MultiFeedUtils.updateBackgrounds()");
            hSImageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
            LIZ(container, hSImageView, new FrameLayout.LayoutParams(i, -1), index);
            hSImageView.setBackgroundResource(R.drawable.__res_0x7f0862d7);
            view = hSImageView;
        } else {
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            FrameLayout.LayoutParams layoutParams3 = null;
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.width = i;
                layoutParams.height = -1;
                layoutParams3 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams3);
            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (index == ViewIndex.INDEX_FRONT) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.bringToFront();
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
        }
        view.setBackgroundResource(R.drawable.__res_0x7f0862d7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._1ao_res_0x7f0ab1dc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            HSImageView hSImageView2 = new HSImageView(container.getContext());
            hSImageView2.setId(R.id._1ao_res_0x7f0ab1dc);
            SceneContextHookUtil.setViewInvokePoint(hSImageView2, "com.bytedance.android.live.revlink.impl.multianchor.utils.MultiFeedUtils.updateBackgrounds()");
            hSImageView2.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams4.leftMargin = i2;
            LIZ(container, hSImageView2, layoutParams4, index);
            view2 = hSImageView2;
        } else {
            ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
            layoutParams6.leftMargin = i2;
            layoutParams6.topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams6);
            view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (index == ViewIndex.INDEX_FRONT) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.bringToFront();
                view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            }
        }
        view2.setBackgroundResource(R.drawable.__res_0x7f0862d7);
    }

    public static void LIZJ(FrameLayout container, int i, int i2, ViewIndex index, String topBgUrl, String bottomBgUrl, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(topBgUrl, "topBgUrl");
        Intrinsics.checkNotNullParameter(bottomBgUrl, "bottomBgUrl");
        LIZLLL(container, i, i2, index, topBgUrl, bottomBgUrl, z, z2, z2);
    }

    public static void LIZLLL(FrameLayout container, int i, int i2, ViewIndex index, String topBgUrl, String bottomBgUrl, boolean z, boolean z2, boolean z3) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(topBgUrl, "topBgUrl");
        Intrinsics.checkNotNullParameter(bottomBgUrl, "bottomBgUrl");
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._1aq_res_0x7f0ab1de);
        if (hSImageView == null) {
            hSImageView = new HSImageView(container.getContext());
            hSImageView.setId(R.id._1aq_res_0x7f0ab1de);
            SceneContextHookUtil.setViewInvokePoint(hSImageView, "com.bytedance.android.live.revlink.impl.multianchor.utils.MultiFeedUtils.updateBackgrounds()");
            hSImageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
            LIZ(container, hSImageView, new FrameLayout.LayoutParams(-1, i), index);
            ImageLoader.LJIIJ(hSImageView, topBgUrl);
        } else {
            ViewGroup.LayoutParams layoutParams2 = hSImageView.getLayoutParams();
            FrameLayout.LayoutParams layoutParams3 = null;
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.leftMargin = 0;
                layoutParams.height = i;
                layoutParams.width = -1;
                layoutParams3 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams3);
            if (index == ViewIndex.INDEX_FRONT) {
                hSImageView.bringToFront();
            }
        }
        if (z) {
            if (z2) {
                C05FN.LIZ(hSImageView, topBgUrl);
            } else {
                ImageLoader.LJIIJ(hSImageView, topBgUrl);
            }
        }
        HSImageView hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._1ao_res_0x7f0ab1dc);
        if (hSImageView2 == null) {
            hSImageView2 = new HSImageView(container.getContext());
            hSImageView2.setId(R.id._1ao_res_0x7f0ab1dc);
            SceneContextHookUtil.setViewInvokePoint(hSImageView2, "com.bytedance.android.live.revlink.impl.multianchor.utils.MultiFeedUtils.updateBackgrounds()");
            hSImageView2.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams4.topMargin = i2;
            LIZ(container, hSImageView2, layoutParams4, index);
            ImageLoader.LJIIJ(hSImageView2, bottomBgUrl);
        } else {
            ViewGroup.LayoutParams layoutParams5 = hSImageView2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
            layoutParams6.leftMargin = 0;
            layoutParams6.topMargin = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView2, layoutParams6);
            if (index == ViewIndex.INDEX_FRONT) {
                hSImageView2.bringToFront();
            }
        }
        if (z) {
            if (z3) {
                C05FN.LIZ(hSImageView2, bottomBgUrl);
            } else {
                ImageLoader.LJIIJ(hSImageView2, bottomBgUrl);
            }
        }
    }
}
