package X;

import X.C1378540lrt;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import cn.everphoto.template_panel.fragment.CutSameRootFragment;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0lru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378550lru extends UIScene<C1378540lrt, Unit> {
    public CutSameRootFragment a;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        CutSameRootFragment cutSameRootFragment = new CutSameRootFragment();
        ViewModelProvider viewModelProvider = C0R63.LIZLLL(this, SceneExtensionsKt.LJ(this), null);
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        cutSameRootFragment.f5116m = viewModelProvider;
        this.a = cutSameRootFragment;
        FragmentTransaction fragmentTransactionBeginTransaction = SceneExtensionsKt.LJ(this).getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        CutSameRootFragment cutSameRootFragment2 = this.a;
        if (cutSameRootFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootFragment");
            cutSameRootFragment2 = null;
        }
        fragmentTransactionBeginTransaction.replace(R.id.whz, cutSameRootFragment2, "CutSameRootFragment");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cutsame.InfiniCutSameRootScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1378540lrt) obj).LIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 748), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cutsame.InfiniCutSameRootScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1378540lrt) obj).LIZJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 749), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0ad9, container, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = C706770RhA.LJIILIIL(getActivity());
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
