package X;

import Y.AObjectS149S0100000_9;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.settings.InfiniEditSettingsPanel;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Tyn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768660Tyn extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] w;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2299m;
    public final AbstractC2274651Dts n;
    public InfiniEditSettingsPanel o;
    public final InterfaceC756950Tfu p;
    public final CreationData q;
    public final C680160QfL r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f2300t;
    public final AObjectS149S0100000_9 u;
    public final AObjectS149S0100000_9 v;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f112a12;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f083437;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f112a12;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.PRIVACY;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2299m;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C768660Tyn.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C768660Tyn.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C768660Tyn.class, "advancePanelApi", "getAdvancePanelApi()Lcom/ss/android/ugc/aweme/tools/infini/advancepanel/AdvancePanelApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.PRIVACY;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.u);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.v);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        C0TJI c0tji = null;
        Object[] objArr = 0;
        if (!zIsLogin) {
            CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD((Context) LJI(), "video_edit_page", (String) (objArr == true ? 1 : 0), 12));
            return;
        }
        if (this.o == null) {
            Activity activityRequireActivity = this.n.requireActivity();
            Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.o = new InfiniEditSettingsPanel((FragmentActivity) activityRequireActivity, this.p.getData(), this.q, true);
        }
        InfiniEditSettingsPanel infiniEditSettingsPanel = this.o;
        if (infiniEditSettingsPanel != null) {
            C0TAY c0tay = new C0TAY() { // from class: X.0Tyr
                @Override // X.C0TAY
                public final void LIZ() {
                }

                @Override // X.C0TAY
                public final void LIZIZ() {
                }
            };
            if (this.f2300t.getValue(this, w[2]) != null) {
                c0tji = new C0TJI() { // from class: X.0Tyo
                    @Override // X.C0TJI
                    public final void Vf(Function0<Unit> onDismiss) {
                        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
                        C768660Tyn c768660Tyn = this.LIZ;
                        InterfaceC761570TnM interfaceC761570TnM = (InterfaceC761570TnM) c768660Tyn.f2300t.getValue(c768660Tyn, C768660Tyn.w[2]);
                        if (interfaceC761570TnM != null) {
                            interfaceC761570TnM.Vf(onDismiss);
                        }
                    }
                };
            }
            InfiniEditSettingsPanel.LIZLLL(infiniEditSettingsPanel, c0tay, c0tji, new ALambdaS849S0100000_18(this, 804), new ALambdaS902S0100000_18(this, 806));
        }
        CreativeMonitorExperiment.LJII("click_privacy_setting", new ALambdaS893S0100000_9(this, 1000));
    }

    public C768660Tyn(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f2299m = diContainer;
        this.n = parentScene;
        this.p = (InterfaceC756950Tfu) diContainer.LJII(null, InterfaceC756950Tfu.class);
        this.q = (CreationData) diContainer.LJII(null, CreationData.class);
        this.r = C680170QfM.LIZIZ(diContainer, C0TSE.class);
        this.s = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f2300t = C680170QfM.LIZIZ(diContainer, InterfaceC761570TnM.class);
        this.u = new AObjectS149S0100000_9(this, 32);
        this.v = new AObjectS149S0100000_9(this, 33);
    }
}
