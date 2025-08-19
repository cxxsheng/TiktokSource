package X;

import Y.ACListenerS19S2100000_2;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gtn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187520gtn extends AbstractC1186690gsS {
    public static final /* synthetic */ int i = 0;
    public final View f;
    public final DuxTextView g;
    public final View h;

    @Override // X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void onPutCachedPool() {
        super.onPutCachedPool();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187520gtn(View root) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        this.f = root;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.x_g_res_0x7f0a9eb0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.g = duxTextView;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.zun);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) C938603ev.LIZ(14), (int) C938603ev.LIZ(2));
        layoutParams2.addRule(12);
        layoutParams2.addRule(14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams2);
    }

    public final void LJJIJIIJIL(String str, String str2, String str3, InterfaceC1188120gul interfaceC1188120gul, int i2, int i3, int i4) {
        boolean z;
        DuxTextView duxTextView = this.g;
        if (duxTextView != null) {
            duxTextView.setText(str);
        }
        View view = this.f;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, -1);
        layoutParams.leftMargin = i3;
        layoutParams.rightMargin = i4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        if (str2 != null && str2.equals(str3)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            DuxTextView duxTextView2 = this.g;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
            }
            DuxTextView duxTextView3 = this.g;
            if (duxTextView3 != null) {
                ViewExtensionFunctionsKt.setBold(duxTextView3, true, false);
            }
            View view2 = this.h;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else {
            DuxTextView duxTextView4 = this.g;
            if (duxTextView4 != null) {
                duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B0161823"));
            }
            DuxTextView duxTextView5 = this.g;
            if (duxTextView5 != null) {
                ViewExtensionFunctionsKt.setBold(duxTextView5, false, false);
            }
            View view3 = this.h;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new ACListenerS19S2100000_2(interfaceC1188120gul, str2, str3, 3));
    }
}
