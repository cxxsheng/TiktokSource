package X;

import X.C0GO3;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0GPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419330GPo extends UIScene<C0GO3, C13351054g> {
    public View a;
    public View b;
    public DuxTextView c;
    public ProgressBar d;
    public DuxTextView e;
    public DuxTextView f;
    public boolean g;

    public final void LLJJIJIIJIL(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (this.b != null) {
            View view = this.a;
            if (view != null) {
                view.setClickable(true);
            } else {
                C1G59.LJII(C1776250wDM.LIZIZ, "aigc_unify", "enableClick progressRootView not initialized");
            }
            View view2 = this.b;
            DuxTextView duxTextView = null;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressContainer");
                view2 = null;
            }
            view2.setVisibility(8);
            this.g = true;
            DuxTextView duxTextView2 = this.f;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorTextView");
            } else {
                duxTextView = duxTextView2;
            }
            duxTextView.setVisibility(0);
            duxTextView.setText(title);
        }
    }

    public final void LLJJIJIL(String msg) {
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.e != null) {
            DuxTextView duxTextView = null;
            if (StringExtKt.isNotNullOrEmpty(msg)) {
                str = msg;
            } else {
                str = null;
            }
            if (str != null) {
                DuxTextView duxTextView2 = this.e;
                if (duxTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_DESC);
                    duxTextView2 = null;
                }
                duxTextView2.setVisibility(0);
                DuxTextView duxTextView3 = this.e;
                if (duxTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_DESC);
                } else {
                    duxTextView = duxTextView3;
                }
                duxTextView.setText(msg);
                return;
            }
            DuxTextView duxTextView4 = this.e;
            if (duxTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_DESC);
            } else {
                duxTextView = duxTextView4;
            }
            duxTextView.setVisibility(4);
            return;
        }
        C1G59.LJII(C1776250wDM.LIZIZ, "aigc_unify", "updateMsg description not initialized");
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.u3b);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.a = viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.q3_);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.b = viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id.pyk);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.c = (DuxTextView) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.progress);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.d = (ProgressBar) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.ehv);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.e = (DuxTextView) viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id.f3j);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.f = (DuxTextView) viewRequireViewById6;
        View view2 = this.a;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressRootView");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 4254));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationLoadingScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GO3) obj).LIZ;
            }
        }, null, new ALambdaS893S0100000_9(this, 822), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e00, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
