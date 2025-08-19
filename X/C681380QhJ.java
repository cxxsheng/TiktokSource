package X;

import Y.ACListenerS46S0100000_9;
import Y.AObjectS286S0100000_16;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.widget.TouchSensitiveRelativeLayout;
import com.ss.android.ugc.gamora.recorder.control.LiveDuetPanelUIComponent;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QhJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681380QhJ extends AbstractC2274651Dts implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C689040Qtf<Integer> b;
    public final C705340Rer<Unit> c;
    public final C689040Qtf<Pair<Boolean, Boolean>> d;
    public final C680150QfK e;
    public final C694510R5y<Unit> f;
    public final C694510R5y g;
    public TouchSensitiveRelativeLayout h;
    public ViewGroup i;
    public View j;
    public final int k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C681380QhJ.class, "liveDuetPanelComponent", "getLiveDuetPanelComponent()Lcom/ss/android/ugc/gamora/recorder/control/LiveDuetPanelUIComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        l = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.wc_);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.h = (TouchSensitiveRelativeLayout) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.hjj);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.i = (ViewGroup) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id.nqj);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.j = viewRequireViewById3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById3, new ACListenerS46S0100000_9(this, 60));
        this.d.observe(this, new AObjectS286S0100000_16(this, 891));
        this.b.observe(this, new AObjectS286S0100000_16(this, 892));
        this.c.observe(this, new AObjectS286S0100000_16(this, 893));
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4435, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public C681380QhJ(ObjectContainer diContainer, C692300Qyv effectContainerVisibility, C694510R5y needNoTouchListener, C689040Qtf relayoutEvent) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(effectContainerVisibility, "effectContainerVisibility");
        Intrinsics.checkNotNullParameter(needNoTouchListener, "needNoTouchListener");
        Intrinsics.checkNotNullParameter(relayoutEvent, "relayoutEvent");
        this.a = diContainer;
        this.b = effectContainerVisibility;
        this.c = needNoTouchListener;
        this.d = relayoutEvent;
        this.e = C680170QfM.LIZ(diContainer, LiveDuetPanelUIComponent.class);
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.f = c694510R5y;
        this.g = c694510R5y;
        this.k = C423810Gcq.LIZ(40.0d);
    }
}
