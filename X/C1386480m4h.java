package X;

import X.C1386360m4V;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0m4h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386480m4h extends UIScene<C1386360m4V, C1241704mi> {
    public View a;
    public View b;
    public TextView c;

    public final void LLJJIJIL(boolean z) {
        LinearLayout.LayoutParams layoutParams;
        View view = this.a;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view != null) {
            layoutParams2 = view.getLayoutParams();
        }
        if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
            if (z) {
                layoutParams.weight = 0.0f;
                layoutParams.width = -2;
            } else {
                layoutParams.weight = 1.0f;
                layoutParams.width = 0;
            }
            View view2 = this.a;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
    }

    public final void LLJJIJIIJIL(boolean z) {
        Context sceneContext = getSceneContext();
        if (sceneContext == null) {
            return;
        }
        if (z) {
            View view = this.b;
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C1775600wCJ.LIZIZ(44), -1);
                layoutParams.setMarginEnd(C1775600wCJ.LIZIZ(8));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            View view2 = this.b;
            if (view2 != null) {
                view2.setBackground(null);
                return;
            }
            return;
        }
        View view3 = this.b;
        if (view3 != null) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams2.setMarginEnd(C1775600wCJ.LIZIZ(8));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
        }
        View view4 = this.b;
        if (view4 == null) {
            return;
        }
        view4.setBackground(sceneContext.getResources().getDrawable(R.drawable.__res_0x7f080cc2));
    }

    public final void LLJJJ(boolean z) {
        Context sceneContext = getSceneContext();
        if (sceneContext == null) {
            return;
        }
        if (z) {
            Drawable drawable = sceneContext.getResources().getDrawable(R.drawable.__res_0x7f08303b);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            TextView textView = this.c;
            if (textView != null) {
                textView.setCompoundDrawables(null, drawable, null, null);
            }
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setCompoundDrawablePadding(0);
            }
            TextView textView3 = this.c;
            if (textView3 != null) {
                textView3.setTextSize(11.0f);
                return;
            }
            return;
        }
        Drawable drawable2 = sceneContext.getResources().getDrawable(R.drawable.__res_0x7f083401);
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        TextView textView4 = this.c;
        if (textView4 != null) {
            textView4.setCompoundDrawables(drawable2, null, null, null);
        }
        TextView textView5 = this.c;
        if (textView5 != null) {
            textView5.setCompoundDrawablePadding((int) UIUtils.dip2Px(sceneContext, 4.0f));
        }
        TextView textView6 = this.c;
        if (textView6 != null) {
            textView6.setTextSize(15.0f);
        }
        TextView textView7 = this.c;
        if (textView7 == null) {
            return;
        }
        textView7.postInvalidate();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.b = requireViewById(R.id.ghs);
        this.c = (TextView) requireViewById(R.id.gic);
        if (!getUiStates().getState().LIZ) {
            View view = this.b;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.a;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        View view3 = this.a;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.b;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        C05U6.LIZ(this.b);
        View view5 = this.b;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS40S0100000_2(this, 3964));
        }
        if (getUiStates().getState().LIZIZ) {
            LLJJIJIL(true);
            LLJJIJIIJIL(true);
            LLJJJ(true);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.group.child.SaveDraftScene$initViews$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1386360m4V) obj).LIZIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 546), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        container.setVisibility(0);
        this.a = container;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d44b6, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
