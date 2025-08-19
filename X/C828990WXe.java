package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.SideBarNestedScrollView;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0WXe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828990WXe extends FrameLayout implements InterfaceC849650XEq<C829490WZc> {
    public final String a;
    public final String b;
    public final Map<String, View> c;
    public View d;
    public final LinearLayout e;
    public final LinearLayout f;
    public final SideBarNestedScrollView g;

    @Override // X.InterfaceC828980WXd
    public final void LJJLIIIJJIZ(Bundle bundle, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    @Override // X.InterfaceC849650XEq
    public final boolean LJLLJ() {
        return true;
    }

    @Override // X.InterfaceC828980WXd
    public final void LLI(int i, Integer num) {
    }

    @Override // X.InterfaceC849650XEq
    public final void LLIL() {
    }

    @Override // X.InterfaceC849650XEq
    public DuxTextView getSubTitleView() {
        return null;
    }

    @Override // X.InterfaceC849650XEq
    public final void j(SmartImageView view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC828980WXd
    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC849650XEq
    public void setOnMoreClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC828980WXd
    public final void updateDotTip(boolean z) {
    }

    @Override // X.InterfaceC828980WXd
    public final void updateSubTitle(String str) {
    }

    @Override // X.InterfaceC849650XEq
    public final void updateTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
    }

    @Override // X.InterfaceC849650XEq
    public final void y0() {
    }

    @Override // X.InterfaceC828980WXd
    public final AbstractC829770Wa4 LLJJJ() {
        return C829780Wa5.LIZ;
    }

    @Override // X.InterfaceC828980WXd
    public View getBubbleAnchorView() {
        return C829000WXf.LIZ(this);
    }

    @Override // X.InterfaceC828980WXd
    public final boolean LL(String subTitle) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return false;
    }

    @Override // X.InterfaceC828980WXd
    public final void updateData(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC849650XEq
    public final View LJJLIIIJLJLI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (View) ((LinkedHashMap) this.c).get(key);
    }

    public final void setScrollStateChangedListener(C0XJU listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g.setScrollStateChangedListener(listener);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.ScrollableCombineCellView", "com_ss_android_ugc_aweme_sidebar_templateui_ScrollableCombineCellView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C828990WXe(C849860XFl sideBarContext) {
        super(sideBarContext.LIZ.requireContext(), null, 0);
        Intrinsics.checkNotNullParameter(sideBarContext, "sideBarContext");
        this.a = "key_content";
        this.b = "key_button";
        this.c = new LinkedHashMap();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d15ac, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a_x_res_0x7f0a0c61);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sr_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (SideBarNestedScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    @Override // X.InterfaceC849650XEq
    public final void LLLIL(View view, String key) {
        LinearLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(key, "key");
        LinearLayout.LayoutParams layoutParams2 = null;
        if (StringsKt__StringsJVMKt.startsWith$default(key, this.a, false, 2, null)) {
            this.e.addView(view);
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams3) != null) {
                layoutParams.bottomMargin = DuxUnitExtensionKt.dp2px(8);
            }
        } else if (StringsKt__StringsJVMKt.startsWith$default(key, this.b, false, 2, null)) {
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            View view2 = this.d;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams5 = view2.getLayoutParams();
                if (layoutParams5 instanceof LinearLayout.LayoutParams) {
                    layoutParams2 = (LinearLayout.LayoutParams) layoutParams5;
                }
                if (layoutParams2 != null) {
                    layoutParams2.rightMargin = (int) DuxUnitExtensionKt.dp2px(8.5f);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                layoutParams4.leftMargin = (int) DuxUnitExtensionKt.dp2px(8.5f);
            }
            this.d = view;
            this.f.addView(view, layoutParams4);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid key: ");
            sb.append(key);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        this.c.put(key, view);
    }
}
