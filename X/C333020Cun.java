package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerComponent;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Cun, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333020Cun extends AbstractC333690Cvs implements InterfaceC328330CnE {
    public final PendantContainerComponent c;

    @Override // X.AbstractC333690Cvs, X.InterfaceC333860Cw9
    public final void onDestroy() {
        clearDisposable();
        PendantContainerComponent pendantContainerComponent = this.c;
        if (pendantContainerComponent != null) {
            pendantContainerComponent.LJ();
        }
    }

    @Override // X.InterfaceC328330CnE
    public final void LJIILLIIL(PendantContainerVO pendantContainerVO) {
        PendantContainerComponent pendantContainerComponent = this.c;
        if (pendantContainerComponent != null) {
            pendantContainerComponent.LIZ(pendantContainerVO);
        }
    }

    @Override // X.InterfaceC328330CnE
    public final void LIZJ(C331800Csp sharedUIVariables) {
        Intrinsics.checkNotNullParameter(sharedUIVariables, "sharedUIVariables");
        PendantContainerComponent pendantContainerComponent = this.c;
        if (pendantContainerComponent != null) {
            pendantContainerComponent.LJIIL = sharedUIVariables;
        }
    }

    @Override // X.InterfaceC328330CnE
    public final void LIZIZ(float f) {
        C331800Csp c331800Csp;
        PendantContainerComponent pendantContainerComponent = this.c;
        if (pendantContainerComponent != null && f >= 0.0f && (c331800Csp = pendantContainerComponent.LJIIL) != null) {
            int statusBarHeight = (int) ((1 - f) * (c331800Csp.LIZJ + StatusBarUtils.getStatusBarHeight(pendantContainerComponent.LIZ)));
            FrameLayout frameLayout = pendantContainerComponent.LJIIJJI;
            if (frameLayout != null) {
                C333070Cus.LIZ(frameLayout, statusBarHeight);
            }
        }
    }

    @Override // X.InterfaceC328330CnE
    public final View LJJJ(String pendantId) {
        String str;
        Intrinsics.checkNotNullParameter(pendantId, "pendantId");
        PendantContainerComponent pendantContainerComponent = this.c;
        if (pendantContainerComponent == null) {
            return null;
        }
        for (Map.Entry<String, C333060Cur> entry : pendantContainerComponent.LJIIIIZZ.entrySet()) {
            C333060Cur value = entry.getValue();
            if (value != null) {
                str = value.LIZJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, pendantId)) {
                C333060Cur value2 = entry.getValue();
                if (value2 == null) {
                    return null;
                }
                return value2.LIZ;
            }
        }
        return null;
    }

    @Override // X.InterfaceC328330CnE
    public final void LJI(String str) {
        Object objCreateFailure;
        IECLiveHybridComponent iECLiveHybridComponent;
        PendantContainerComponent pendantContainerComponent = this.c;
        if (pendantContainerComponent != null && pendantContainerComponent.LJIIJ != null && str != null) {
            try {
                if (!Intrinsics.areEqual(pendantContainerComponent.LJIIIZ, str)) {
                    Iterator<Map.Entry<String, C333060Cur>> it = pendantContainerComponent.LJIIIIZZ.entrySet().iterator();
                    while (it.hasNext()) {
                        C333060Cur value = it.next().getValue();
                        if (value != null && (iECLiveHybridComponent = value.LIZIZ) != null) {
                            JSONObject jSONObject = new JSONObject();
                            KtSafeMethodExtensionKt.safePut(jSONObject, "identifier", pendantContainerComponent.LJFF);
                            KtSafeMethodExtensionKt.safePut(jSONObject, "current_section", str);
                            iECLiveHybridComponent.sendJsEvent("pdp_page_scroll", jSONObject);
                        }
                    }
                    pendantContainerComponent.LJIIIZ = str;
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.flo7.pen2.pen3", "senscr1e", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
        }
    }

    @Override // X.InterfaceC328330CnE
    public final void LJIJJ(int i, int i2) {
        Object objCreateFailure;
        LynxView lynxView;
        IECLiveHybridComponent iECLiveHybridComponent;
        PendantContainerComponent pendantContainerComponent = this.c;
        if (pendantContainerComponent != null && pendantContainerComponent.LJIIJ != null) {
            try {
                Iterator<Map.Entry<String, C333060Cur>> it = pendantContainerComponent.LJIIIIZZ.entrySet().iterator();
                while (it.hasNext()) {
                    C333060Cur value = it.next().getValue();
                    View implView = null;
                    if (value != null && (iECLiveHybridComponent = value.LIZIZ) != null) {
                        implView = iECLiveHybridComponent.getImplView();
                    }
                    if ((implView instanceof LynxView) && (lynxView = (LynxView) implView) != null) {
                        lynxView.updateScreenMetrics(i, i2);
                    }
                }
                pendantContainerComponent.LJI();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.flo7.pen2.pen3", "nocon22cha1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
        }
    }

    public C333020Cun(Context context, ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3, ViewGroup viewGroup4, AnchorV4VM anchorV4VM, SlcContext slcContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.c = new PendantContainerComponent(context, viewGroup, viewGroup2, viewGroup3, viewGroup4, anchorV4VM.c, slcContext, anchorV4VM);
        if (viewGroup2 != null) {
            viewGroup2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0CvE
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    PendantContainerComponent pendantContainerComponent = this.a.c;
                    if (pendantContainerComponent != null) {
                        pendantContainerComponent.LIZLLL();
                    }
                }
            });
        }
    }
}
