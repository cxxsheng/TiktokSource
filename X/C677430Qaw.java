package X;

import Y.ACListenerS42S0100000_4;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.LiveDuetParam;
import com.ss.android.ugc.gamora.recorder.control.LiveDuetPanelState;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qaw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677430Qaw extends UIScene<LiveDuetPanelState, Unit> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final LiveDuetParam a;
    public final ObjectContainer b;
    public RecyclerView c;
    public View d;
    public final C680150QfK e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C677430Qaw.class, "viewModel", "getViewModel()Lcom/ss/android/ugc/gamora/recorder/control/LiveDuetPanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.rou);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.c = (RecyclerView) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.s27);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.d = viewRequireViewById2;
        RecyclerView recyclerView = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById2, new ACListenerS42S0100000_4(this, 592));
        File[] fileArrLIZ = this.a.LIZ();
        if (fileArrLIZ != null) {
            RecyclerView recyclerView2 = this.c;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView2 = null;
            }
            recyclerView2.setAdapter(new C677450Qay(fileArrLIZ, (InterfaceC677460Qaz) this.e.getValue(this, f[0])));
            RecyclerView recyclerView3 = this.c;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView3 = null;
            }
            recyclerView3.setLayoutManager(new LinearLayoutManager(SceneExtensionsKt.LJ(this), 0, false));
            RecyclerView recyclerView4 = this.c;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView = recyclerView4;
            }
            recyclerView.addItemDecoration(new C0BQW((int) UIUtils.dip2Px(SceneExtensionsKt.LJ(this), 12.0f)));
        }
    }

    public C677430Qaw(AbstractC2274651Dts parentScene, LiveDuetParam param, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = param;
        this.b = diContainer;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC677460Qaz.class);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d21ff, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
