package X;

import Y.AObjectS156S0100000_18;
import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.settings.InfiniEditSettingsPanel;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Tyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768640Tyl extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] x;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2297m;
    public final AbstractC2274651Dts n;
    public InfiniEditSettingsPanel o;
    public final InterfaceC756950Tfu p;
    public final CreationData q;
    public boolean r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f2298t;
    public final C680160QfL u;
    public final AObjectS156S0100000_18 v;
    public final AObjectS156S0100000_18 w;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f117b18;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f08331e;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f117b18;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.SETTING;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2297m;
    }

    public final InterfaceC761570TnM LJJJJ() {
        return (InterfaceC761570TnM) this.u.getValue(this, x[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C768640Tyl.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C768640Tyl.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C768640Tyl.class, "advancePanelApi", "getAdvancePanelApi()Lcom/ss/android/ugc/aweme/tools/infini/advancepanel/AdvancePanelApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.SETTING;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.v);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.w);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        CommentVideoModel commentVideoModel;
        if (!C720690S8q.LIZ() || C701330RWe.LJJIJLIJ(this.q.getEditReportModel().getShootWay()) || !CreativeLoginDSLKt.LJFF() || !this.r || ((commentVideoModel = this.q.getCommentVideoModel()) != null && commentVideoModel.getType() == 5)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0TJI] */
    /* JADX WARN: Type inference failed for: r5v6 */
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
        ?? r5 = 0;
        C0TJI c0tji = null;
        if (!zIsLogin) {
            CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(LJI(), "video_edit_page", (String) r5, 12));
            return;
        }
        if (this.o == null) {
            Activity activityRequireActivity = this.n.requireActivity();
            Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.o = new InfiniEditSettingsPanel((FragmentActivity) activityRequireActivity, this.p.getData(), this.q, false);
        }
        if (VideoPublishEditModelExtKt.LJIIIIZZ(this.q)) {
            InfiniEditSettingsPanel infiniEditSettingsPanel = this.o;
            if (infiniEditSettingsPanel == null) {
                return;
            }
            if (LJJJJ() != null) {
                c0tji = new C0TJI() { // from class: X.0Tym
                    @Override // X.C0TJI
                    public final void Vf(Function0<Unit> onDismiss) {
                        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
                        InterfaceC761570TnM interfaceC761570TnMLJJJJ = this.LIZ.LJJJJ();
                        if (interfaceC761570TnMLJJJJ != null) {
                            interfaceC761570TnMLJJJJ.Vf(onDismiss);
                        }
                    }
                };
            }
            Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> function3LIZ = infiniEditSettingsPanel.LIZ(c0tji);
            if (function3LIZ == null) {
                return;
            }
            function3LIZ.invoke(Boolean.TRUE, 0, new PopupWindow.OnDismissListener() { // from class: X.0Tys
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                }
            });
            return;
        }
        InfiniEditSettingsPanel infiniEditSettingsPanel2 = this.o;
        if (infiniEditSettingsPanel2 != null) {
            C0TAY c0tay = new C0TAY() { // from class: X.0Tyq
                @Override // X.C0TAY
                public final void LIZ() {
                }

                @Override // X.C0TAY
                public final void LIZIZ() {
                }
            };
            if (LJJJJ() != null) {
                r5 = new C0TJI() { // from class: X.0Typ
                    @Override // X.C0TJI
                    public final void Vf(Function0<Unit> onDismiss) {
                        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
                        InterfaceC761570TnM interfaceC761570TnMLJJJJ = this.LIZ.LJJJJ();
                        if (interfaceC761570TnMLJJJJ != null) {
                            interfaceC761570TnMLJJJJ.Vf(onDismiss);
                        }
                    }
                };
            }
            InfiniEditSettingsPanel.LIZLLL(infiniEditSettingsPanel2, c0tay, r5, new ALambdaS849S0100000_18(this, 805), new ALambdaS902S0100000_18(this, 807));
        }
        CreativeMonitorExperiment.LJII("click_privacy_setting", new ALambdaS893S0100000_9(this, 1001));
    }

    public C768640Tyl(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f2297m = diContainer;
        this.n = parentScene;
        this.p = (InterfaceC756950Tfu) diContainer.LJII(null, InterfaceC756950Tfu.class);
        this.q = (CreationData) diContainer.LJII(null, CreationData.class);
        this.r = true;
        this.s = C680170QfM.LIZIZ(diContainer, C0TSE.class);
        this.f2298t = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.u = C680170QfM.LIZIZ(diContainer, InterfaceC761570TnM.class);
        this.v = new AObjectS156S0100000_18(this, 32);
        this.w = new AObjectS156S0100000_18(this, 33);
    }
}
