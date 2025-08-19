package X;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10US, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10US extends AbstractC19823812aX<PopupWindow> {
    public DuxPopover b;
    public final String c = ResUtilKt.getString(R.string.__res_0x7f116eac);

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BaseBundle bundle = (BaseBundle) PopViewManager.LIZLLL("CollectOpenPopViewTrigger");
        if (bundle == null) {
            bundle = new Bundle();
        }
        return bundle.getBoolean("entertainment_open", false);
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        View viewLJIIJ;
        final ProfileBubbleManager profileBubbleManager;
        int measuredWidth;
        Intrinsics.checkNotNullParameter(context, "context");
        C10TZ c10tz = C10WB.LIZIZ(context).f;
        Boolean boolValueOf = null;
        if (c10tz != null) {
            viewLJIIJ = c10tz.LJIIJ();
        } else {
            viewLJIIJ = null;
        }
        C10TZ c10tz2 = C10WB.LIZIZ(context).f;
        if (c10tz2 != null) {
            profileBubbleManager = c10tz2.q;
        } else {
            profileBubbleManager = null;
        }
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ != null && viewLJIIJ != null && profileBubbleManager != null && C19512111Fk.LIZIZ.isInMainPageProfile(fragmentActivityLIZJ)) {
            DuxPopover duxPopover = this.b;
            if (duxPopover != null) {
                boolValueOf = Boolean.valueOf(duxPopover.isShowing());
            }
            if (!C098S.LIZIZ(boolValueOf) && !C098S.LIZIZ(Boolean.valueOf(profileBubbleManager.LIZIZ))) {
                DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLIZJ);
                builder.setUseDefaultView(false);
                builder.setNeedArrow(true);
                LinearLayout linearLayout = new LinearLayout(fragmentActivityLIZJ);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.setPadding(12, 12, 12, 12);
                TextView textView = new TextView(linearLayout.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
                textView.setPadding(12, 12, 12, 12);
                textView.setText(this.c);
                textView.setTextSize(13.0f);
                textView.setTextColor(ResUtilKt.getColor(R.color.ConstTextInverse));
                linearLayout.addView(textView);
                builder.setView(linearLayout);
                builder.setXOffset(DimensUtilKt.getDp(0));
                builder.setYOffset(DimensUtilKt.getDp(0));
                builder.setArrowOffset(0.0f);
                builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.10UT
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                    public final void bubbleDismiss() {
                        this.LIZ.b = null;
                    }
                });
                DuxPopover duxPopoverBuild = builder.build();
                this.b = duxPopoverBuild;
                if (duxPopoverBuild != null) {
                    measuredWidth = duxPopoverBuild.getMeasuredWidth();
                } else {
                    measuredWidth = 0;
                }
                int[] iArr = {0, 0};
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJIIJ, iArr);
                Context context2 = viewLJIIJ.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                int iLIZJ = (DuxUnitExtensionKt.LIZJ(context2) - iArr[0]) - (viewLJIIJ.getWidth() / 2);
                int dp = iLIZJ - DimensUtilKt.getDp(17);
                DuxPopover duxPopover2 = this.b;
                if (duxPopover2 != null) {
                    duxPopover2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.10UU
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            profileBubbleManager.LIZIZ = false;
                        }
                    });
                }
                profileBubbleManager.LIZIZ = true;
                DuxPopover duxPopover3 = this.b;
                if (duxPopover3 != null) {
                    duxPopover3.show(viewLJIIJ, 80, true, (measuredWidth / 2) - dp, -(((measuredWidth / 2) - iLIZJ) + DimensUtilKt.getDp(8)), 0);
                }
            }
        }
        return this.b;
    }
}
