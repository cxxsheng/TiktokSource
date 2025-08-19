package X;

import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.CJPluginLoadedResult;
import com.bytedance.caijing.sdk.infra.base.api.trip.ICJTripService;
import com.bytedance.caijing.sdk.infra.base.api.trip.sidebar.ComponentUiType;
import com.bytedance.caijing.sdk.infra.base.api.trip.sidebar.HostSideBarContext;
import com.bytedance.caijing.sdk.infra.base.api.trip.sidebar.IHostSideBarAbility;
import com.bytedance.caijing.sdk.infra.base.api.trip.sidebar.IHostSidebarComponent;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManagerKt;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.cjpay.hostimpl.CJHostEnvController;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252201Cyl extends C852090XOa {
    public IHostSidebarComponent q;

    @Override // X.C852090XOa
    public final boolean LJJL() {
        return true;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        CJHelper.LIZJ().i("HostTripSideBarComponent", "onSideBarClose");
        super.LJJIJL();
        IHostSidebarComponent iHostSidebarComponentLJJLI = LJJLI();
        if (iHostSidebarComponentLJJLI != null) {
            iHostSidebarComponentLJJLI.onSideBarClose();
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        CJHelper.LIZJ().i("HostTripSideBarComponent", "onSideBarOpen");
        super.LJJIJLIJ();
        IHostSidebarComponent iHostSidebarComponentLJJLI = LJJLI();
        if (iHostSidebarComponentLJJLI != null) {
            iHostSidebarComponentLJJLI.onSideBarOpen();
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJZLJL() {
        CJHelper.LIZJ().i("HostTripSideBarComponent", "onComponentHide");
        super.LJJIIJZLJL();
        IHostSidebarComponent iHostSidebarComponentLJJLI = LJJLI();
        if (iHostSidebarComponentLJJLI != null) {
            iHostSidebarComponentLJJLI.onComponentHide();
        }
        IHostSidebarComponent iHostSidebarComponentLJJLI2 = LJJLI();
        if (iHostSidebarComponentLJJLI2 != null) {
            iHostSidebarComponentLJJLI2.onSideBarHide();
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        CJHelper.LIZJ().i("HostTripSideBarComponent", "onComponentShow");
        super.LJJIIZ();
        IHostSidebarComponent iHostSidebarComponentLJJLI = LJJLI();
        if (iHostSidebarComponentLJJLI != null) {
            iHostSidebarComponentLJJLI.onSideBarShow();
        }
        IHostSidebarComponent iHostSidebarComponentLJJLI2 = LJJLI();
        if (iHostSidebarComponentLJJLI2 != null) {
            iHostSidebarComponentLJJLI2.onComponentShow();
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        super.LJJIIZI();
        CJHostEnvController cJHostEnvController = CJHostEnvController.LIZ;
        if (!cJHostEnvController.isCJPluginLoaded()) {
            CJHelper.LIZJ().e("HostTripSideBarComponent", "CJPlugin is Not Ready when HostTripSideBarComponent create!");
            CJHelper.LIZJ().i("HostTripSideBarComponent", "try prepare CJPlugin");
            cJHostEnvController.prepareCJPlugin("HostTripSideBarComponent", new CJCallback<CJPluginLoadedResult>() { // from class: X.0pDJ
                @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
                public final void onResult(CJResult<CJPluginLoadedResult> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (result.isSuccess()) {
                        CJHelper.LIZJ().i("HostTripSideBarComponent", "cj_plungin_load_success");
                    } else {
                        CJHelper.LIZJ().e("HostTripSideBarComponent", "cj_plungin_load_fail");
                    }
                }
            });
            return;
        }
        CJHelper.LIZJ().i("HostTripSideBarComponent", "CJPlugin is Ready when HostTripSideBarComponent create!");
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated: tripSidebarComponent=");
        sb.append(LJJLI());
        aLogServiceLIZJ.i("HostTripSideBarComponent", StringBuilderCache.release(sb));
        super.LJJIL();
    }

    @Override // X.C852090XOa
    public final Map<String, String> LJJJJL() {
        Map<String, String> appendQueryParams;
        IHostSidebarComponent iHostSidebarComponentLJJLI = LJJLI();
        if (iHostSidebarComponentLJJLI != null) {
            appendQueryParams = iHostSidebarComponentLJJLI.getAppendQueryParams();
        } else {
            appendQueryParams = null;
        }
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendQueryParams: appendQueryParams=");
        sb.append(appendQueryParams);
        aLogServiceLIZJ.i("HostTripSideBarComponent", StringBuilderCache.release(sb));
        return appendQueryParams;
    }

    public final IHostSidebarComponent LJJLI() {
        IHostSidebarComponent tripSidebarComponent;
        boolean z;
        IHostSidebarComponent iHostSidebarComponent = this.q;
        if (iHostSidebarComponent == null) {
            CJHelper.LIZJ().i("HostTripSideBarComponent", "getTripSidebarComponent: null");
            ICJTripService iCJTripService = (ICJTripService) CJServiceManagerKt.getOrNull(ICJTripService.class);
            if (iCJTripService != null) {
                tripSidebarComponent = iCJTripService.getTripSidebarComponent();
            } else {
                tripSidebarComponent = null;
            }
            this.q = tripSidebarComponent;
            ALogService aLogServiceLIZJ = CJHelper.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reset tripSidebarComponent: isNull=");
            if (this.q == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            aLogServiceLIZJ.i("HostTripSideBarComponent", StringBuilderCache.release(sb));
            LJJLIIIIJ(this.q);
            return this.q;
        }
        return iHostSidebarComponent;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJ(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2252201Cyl(C849860XFl sContext) {
        IHostSidebarComponent tripSidebarComponent;
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        ICJTripService iCJTripService = (ICJTripService) CJServiceManagerKt.getOrNull(ICJTripService.class);
        if (iCJTripService != null && (tripSidebarComponent = iCJTripService.getTripSidebarComponent()) != null) {
            LJJLIIIIJ(tripSidebarComponent);
        } else {
            tripSidebarComponent = null;
        }
        this.q = tripSidebarComponent;
    }

    public final void LJJLIIIIJ(IHostSidebarComponent iHostSidebarComponent) {
        boolean z;
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initTripSidebarComponent: component isNull=");
        if (iHostSidebarComponent == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        aLogServiceLIZJ.i("HostTripSideBarComponent", StringBuilderCache.release(sb));
        if (iHostSidebarComponent == null) {
            return;
        }
        iHostSidebarComponent.init(new HostSideBarContext(this.a.LIZ.getContext(), ComponentUiType.Companion.fromString(LJJIFFI()), this.a.LJ), new IHostSideBarAbility() { // from class: X.1Cyp
            @Override // com.bytedance.caijing.sdk.infra.base.api.trip.sidebar.IHostSideBarAbility
            public final void setSubTitle(String str) {
                ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setSubTitle: subTitle=");
                sb2.append(str);
                aLogServiceLIZJ2.i("HostTripSideBarComponent", StringBuilderCache.release(sb2));
                this.LIZ.LJJJZ(str);
            }
        });
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        CJHelper.LIZJ().i("HostTripSideBarComponent", "onClick");
        IHostSidebarComponent iHostSidebarComponentLJJLI = LJJLI();
        if (iHostSidebarComponentLJJLI != null) {
            iHostSidebarComponentLJJLI.onComponentWillClick();
        }
        super.LJJJLL(interfaceC828980WXd, c0xf7);
        IHostSidebarComponent iHostSidebarComponentLJJLI2 = LJJLI();
        if (iHostSidebarComponentLJJLI2 != null) {
            iHostSidebarComponentLJJLI2.onComponentClick();
        }
    }
}
