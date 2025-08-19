package X;

import android.view.View;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.OnlineListPrivacySetting;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;

/* renamed from: X.0yCJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852480yCJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(View view) {
        int iDp2px;
        int iDp2px2;
        int iLIZ = C1852470yCI.LIZ();
        if (iLIZ != 0) {
            if (iLIZ != 1) {
                if (iLIZ == 2) {
                    if (view != null) {
                        view.setScaleX(1.0f);
                        view.setScaleY(1.0f);
                    }
                    if (C8284035j.LIZ()) {
                        iDp2px2 = UnitUtils.dp2px(14.5d);
                    } else {
                        iDp2px2 = UnitUtils.dp2px(9.5d);
                    }
                    if (view != null) {
                        IMViewExtKt.LJIIIIZZ(view, iDp2px2);
                        LayoutParamsExtKt.setLayoutMarginBottom(view, UnitUtils.dp2px(12.5d));
                    }
                    C2030107qa.LIZ(view, Float.valueOf(24.0f), Float.valueOf(24.0f));
                    return;
                }
                return;
            }
            if (view != null) {
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
            }
            if (C8284035j.LIZ()) {
                iDp2px = UnitUtils.dp2px(9.5d);
            } else {
                iDp2px = UnitUtils.dp2px(5.5d);
            }
            if (view != null) {
                IMViewExtKt.LJIIIIZZ(view, iDp2px);
                LayoutParamsExtKt.setLayoutMarginBottom(view, UnitUtils.dp2px(12.5d));
            }
            C2030107qa.LIZ(view, Float.valueOf(22.0f), Float.valueOf(22.0f));
            return;
        }
        if (view == null) {
            return;
        }
        IMViewExtKt.LJIIIIZZ(view, DuxUnitExtensionKt.dp2px(4));
        IMExtKt.LJIIL(UnitUtils.dp2px(4.0d), view);
        LayoutParamsExtKt.setLayoutMarginBottom(view, UnitUtils.dp2px(8.0d));
    }

    public static void LIZIZ(View view, BaseInfo baseInfo) {
        int iLIZ = C1852470yCI.LIZ();
        if (iLIZ != 0) {
            if (iLIZ != 1) {
                if (iLIZ == 2 && view != null) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    LayoutParamsExtKt.setLayoutMarginBottom(view, UnitUtils.dp2px(8.0d));
                    LayoutParamsExtKt.setLayoutGravity(view, 81);
                }
            } else if (view != null) {
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                LayoutParamsExtKt.setLayoutMarginBottom(view, UnitUtils.dp2px(8.0d));
                LayoutParamsExtKt.setLayoutGravity(view, 81);
            }
        } else if (view != null) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            LayoutParamsExtKt.LJ(UnitUtils.dp2px(50.0d), view);
            LayoutParamsExtKt.setLayoutGravity(view, 1);
        }
        if ((baseInfo instanceof IconInfo) && C1851440yAd.LIZ(baseInfo)) {
            C2030107qa.LIZ(view, Float.valueOf(40.0f), Float.valueOf(22.0f));
        } else {
            C2030107qa.LIZ(view, Float.valueOf(48.0f), Float.valueOf(22.0f));
        }
    }

    public static void LIZ(View view, DmtTextView dmtTextView, View view2, BaseInfo baseInfo) {
        int iLIZ = C1852470yCI.LIZ();
        if (iLIZ != 0) {
            float f = 82.0f;
            if (iLIZ != 1) {
                if (iLIZ == 2) {
                    if (view != null) {
                        view.setScaleX(1.2857143f);
                        view.setScaleY(1.2857143f);
                    }
                    if (!(baseInfo instanceof OnlineListPrivacySetting)) {
                        IMViewExtKt.setTopMargin(view, DuxUnitExtensionKt.dp2px(16));
                        if (dmtTextView != null) {
                            IMViewExtKt.setTopMargin(dmtTextView, DuxUnitExtensionKt.dp2px(2));
                        }
                    } else if (dmtTextView != null) {
                        IMViewExtKt.setTopMargin(dmtTextView, DuxUnitExtensionKt.dp2px(18));
                    }
                    if (C8284035j.LIZ()) {
                        f = 92.0f;
                    }
                    IMViewExtKt.LIZJ(view2, UnitUtils.dp2px(1.0d));
                    IMViewExtKt.LJIIIIZZ(view2, UnitUtils.dp2px(1.0d));
                    C2030107qa.LIZ(view2, Float.valueOf(f), Float.valueOf(128.0f));
                    return;
                }
                return;
            }
            if (view != null) {
                view.setScaleX(1.1428572f);
                view.setScaleY(1.1428572f);
            }
            if (!(baseInfo instanceof OnlineListPrivacySetting)) {
                IMViewExtKt.setTopMargin(view, DuxUnitExtensionKt.dp2px(10));
                if (dmtTextView != null) {
                    IMViewExtKt.setTopMargin(dmtTextView, 2);
                }
            } else {
                IMViewExtKt.setTopMargin(view, DuxUnitExtensionKt.dp2px(-6));
                if (dmtTextView != null) {
                    IMViewExtKt.setTopMargin(dmtTextView, DuxUnitExtensionKt.dp2px(18));
                }
            }
            if (!C8284035j.LIZ()) {
                f = 74.0f;
            }
            IMViewExtKt.LIZJ(view2, UnitUtils.dp2px(1.0d));
            IMViewExtKt.LJIIIIZZ(view2, UnitUtils.dp2px(1.0d));
            C2030107qa.LIZ(view2, Float.valueOf(f), Float.valueOf(114.0f));
            return;
        }
        if (view != null) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (!(baseInfo instanceof OnlineListPrivacySetting)) {
            IMViewExtKt.setTopMargin(view, 0);
        } else {
            IMViewExtKt.setTopMargin(view, DuxUnitExtensionKt.dp2px(-14));
            if (dmtTextView != null) {
                IMViewExtKt.setTopMargin(dmtTextView, 24);
            }
        }
        if (C8284035j.LIZ()) {
            IMViewExtKt.LIZJ(view2, UnitUtils.dp2px(1.0d));
            IMViewExtKt.LJIIIIZZ(view2, UnitUtils.dp2px(1.0d));
        }
        C2030107qa.LIZ(view2, Float.valueOf(72.0f), Float.valueOf(106.0f));
    }
}
