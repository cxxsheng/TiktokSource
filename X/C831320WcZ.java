package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831320WcZ {
    public static final C831320WcZ LIZ = new C831320WcZ();

    public static void LIZ(FrameLayout parent, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(listener, "listener");
        DmtTextView dmtTextView = new DmtTextView(parent.getContext());
        int iDip2Px = (int) UIUtils.dip2Px(parent.getContext(), 44.0f);
        ViewGroup.LayoutParams layoutParams = dmtTextView.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            layoutParams = null;
        }
        dmtTextView.setWidth(iDip2Px);
        dmtTextView.setHeight(iDip2Px);
        if (layoutParams == null) {
            layoutParams = new ViewGroup.MarginLayoutParams(iDip2Px, iDip2Px);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
        dmtTextView.setTextSize(1, 14.0f);
        dmtTextView.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, listener);
        dmtTextView.setText(parent.getContext().getString(R.string.__res_0x7f118bda));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getContext().getResources(), R.color.TextPrimary));
        dmtTextView.setContentDescription(dmtTextView.getText());
        dmtTextView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0Wca
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
            }
        });
        parent.addView(dmtTextView);
    }
}
