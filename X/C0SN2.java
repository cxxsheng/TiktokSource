package X;

import X.C0SOA;
import Y.ACListenerS7S0101000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.ugc.android.editor.components.base.console.ConsoleItemType;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0SN2, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SN2 extends UIScene<C0SOA, C0SN0> {
    public C0SN4 a;

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onPause();
    }

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onResume();
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStart();
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStop();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onDestroyView();
        Lifecycle lifecycle = getLifecycle();
        C0SN4 c0sn4 = this.a;
        if (c0sn4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consoleBar");
            c0sn4 = null;
        }
        lifecycle.removeObserver(c0sn4);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onActivityCreated(bundle);
        HashMap<String, Object> map = C0SO6.LIZ;
        int iIntValue = ((Number) C0SO6.LIZ(SettingsKey.MAX_EDIT_VIDEO_LIMIT_TIME_MILLIS, Integer.valueOf(UserPublishActiveness.INVALID_VALUE))).intValue();
        C0SN4 c0sn4 = new C0SN4(SceneExtensionsKt.LJ(this));
        Integer numValueOf = Integer.valueOf(R.layout.__res_0x7f0d0f5c);
        c0sn4.k = new C0SN3(R.drawable.__res_0x7f081bd2, iIntValue, numValueOf, getUiActions().LIZJ.invoke(numValueOf));
        getLifecycle().addObserver(c0sn4);
        c0sn4.l = new InterfaceC674110QPm() { // from class: X.0SN1
            @Override // X.InterfaceC674110QPm
            public final void LIZ(View view, ConsoleItemType type) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(type, "type");
                this.LIZ.getUiActions().LIZIZ.invoke(view, type);
            }
        };
        c0sn4.LIZJ(R.id._8k_res_0x7f0a05bb);
        View view = c0sn4.j;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mg5)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS7S0101000_2(iIntValue, this, 54));
        }
        this.a = c0sn4;
        Function1<C0SN4, Unit> function1 = getUiActions().LIZ;
        C0SN4 c0sn42 = this.a;
        if (c0sn42 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consoleBar");
            c0sn42 = null;
        }
        function1.invoke(c0sn42);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.ConsoleScene$initEvent$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SOA) obj).LIZLLL;
            }
        }, null, new ALambdaS901S0100000_17(this, 308), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1ed3, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
