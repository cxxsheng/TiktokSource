package X;

import X.C05VZ;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05VY, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05VY extends UIScene<C05VZ, C1241804mj> {
    public DmtTextView a;

    public final Drawable LLJJIJIIJIL() {
        int i;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C901003Xh.LIZ(8.0f));
        Context contextRequireSceneContext = requireSceneContext();
        if (getUiStates().getState().LIZ) {
            i = R.color.__res_0x7f062418;
        } else {
            i = R.color.__res_0x7f06241a;
        }
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextRequireSceneContext, i));
        return new RippleDrawable(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireSceneContext(), R.color.__res_0x7f06016b)), gradientDrawable, null);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DmtTextView dmtTextView = this.a;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("button");
            dmtTextView = null;
        }
        dmtTextView.setBackground(LLJJIJIIJIL());
        dmtTextView.setText(R.string.__res_0x7f11113f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 4276));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.change.bottombar.InfiniChangeMusicBottomBarScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C05VZ) obj).LIZ);
            }
        }, null, new ALambdaS886S0100000_2(this, 404), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        FrameLayout frameLayout = new FrameLayout(requireSceneContext());
        DmtTextView dmtTextView = new DmtTextView(frameLayout.getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(C901003Xh.LIZ(44.0f)));
        layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(C901003Xh.LIZ(2.0f));
        layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(C901003Xh.LIZ(11.0f));
        layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(C901003Xh.LIZ(8.0f)));
        layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(C901003Xh.LIZ(8.0f)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
        dmtTextView.setGravity(17);
        dmtTextView.setTextSize(15.0f);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.ConstTextInverse));
        this.a = dmtTextView;
        frameLayout.addView(dmtTextView);
        return frameLayout;
    }
}
