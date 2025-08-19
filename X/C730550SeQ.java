package X;

import Y.AObjectS155S0100000_17;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editframe.InfiniEditDisableAutoEnhanceOptimize;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSupportCheck;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SeQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730550SeQ extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] v;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2220m;
    public final LifecycleOwner n;
    public final C680160QfL o;
    public final C680150QfK p;
    public final C680150QfK q;
    public boolean r;
    public final AObjectS155S0100000_17 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f2221t;
    public final AObjectS155S0100000_17 u;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f110760;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.AUTO_ENHANCE;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2220m;
    }

    public final CreationData LJJJJI() {
        return (CreationData) this.p.getValue(this, v[1]);
    }

    public final InterfaceC730560SeR LJJJJIZL() {
        return (InterfaceC730560SeR) this.o.getValue(this, v[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C730550SeQ.class, "enhanceApi", "getEnhanceApi()Lcom/ss/android/ugc/aweme/tools/infini/enhancehdr/InfiniEnhanceHDRApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C730550SeQ.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C730550SeQ.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        Boolean boolValueOf;
        InterfaceC730560SeR interfaceC730560SeRLJJJJIZL = LJJJJIZL();
        if (interfaceC730560SeRLJJJJIZL != null) {
            boolValueOf = Boolean.valueOf(interfaceC730560SeRLJJJJIZL.xs());
        } else {
            boolValueOf = null;
        }
        Object objLIZ = C23659098s.LIZ(boolValueOf, Integer.valueOf(R.string.__res_0x7f110764));
        Integer numValueOf = Integer.valueOf(R.string.__res_0x7f110763);
        if (objLIZ == null) {
            objLIZ = numValueOf;
        }
        return ((Number) objLIZ).intValue();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        Boolean boolValueOf;
        InterfaceC730560SeR interfaceC730560SeRLJJJJIZL = LJJJJIZL();
        if (interfaceC730560SeRLJJJJIZL != null) {
            boolValueOf = Boolean.valueOf(interfaceC730560SeRLJJJJIZL.xs());
        } else {
            boolValueOf = null;
        }
        Object objLIZ = C23659098s.LIZ(boolValueOf, Integer.valueOf(R.drawable.__res_0x7f083315));
        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f083313);
        if (objLIZ == null) {
            objLIZ = numValueOf;
        }
        return ((Number) objLIZ).intValue();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        int i;
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.AUTO_ENHANCE;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.s);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.f2221t);
        }
        MutableLiveData mutableLiveDataSK0 = LJIIJ().SK0(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataSK0 != null) {
            mutableLiveDataSK0.observe(this.n, this.u);
        }
        InterfaceC730560SeR interfaceC730560SeRLJJJJIZL = LJJJJIZL();
        if (interfaceC730560SeRLJJJJIZL != null && interfaceC730560SeRLJJJJIZL.xs()) {
            i = 2;
        } else {
            i = 1;
        }
        LIZJ(i, true);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        InterfaceC730560SeR interfaceC730560SeRLJJJJIZL;
        CreationData creationDataLJJJJI = LJJJJI();
        C680150QfK c680150QfK = this.q;
        KProperty<?>[] kPropertyArr = v;
        if (AIEnhanceSupportCheck.LIZ(creationDataLJJJJI, ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[2])).r5())) {
            return false;
        }
        if (EditorPerfOptSwitch.LIZ().getEditHdrToolBarOpt()) {
            InterfaceC730560SeR interfaceC730560SeRLJJJJIZL2 = LJJJJIZL();
            if (interfaceC730560SeRLJJJJIZL2 == null || !interfaceC730560SeRLJJJJIZL2.xs() || !this.r) {
                return false;
            }
            if ((!CreationReviewerExtKt.LLJJI(LJJJJI()) && !CreationReviewerExtKt.LLJILLL(LJJJJI())) || InfiniEditDisableAutoEnhanceOptimize.LIZ() || LJJJJIZL() == null) {
                return false;
            }
            InterfaceC730560SeR interfaceC730560SeRLJJJJIZL3 = LJJJJIZL();
            Intrinsics.checkNotNull(interfaceC730560SeRLJJJJIZL3);
            if (!interfaceC730560SeRLJJJJIZL3.Zl() || C760300TlJ.LIZIZ(((InfiniWindowsPreviewApi) this.q.getValue(this, kPropertyArr[2])).r5().getData())) {
                return false;
            }
            return true;
        }
        if (InfiniEditDisableAutoEnhanceOptimize.LIZ() || LJJJJIZL() == null) {
            return false;
        }
        InterfaceC730560SeR interfaceC730560SeRLJJJJIZL4 = LJJJJIZL();
        Intrinsics.checkNotNull(interfaceC730560SeRLJJJJIZL4);
        if (!interfaceC730560SeRLJJJJIZL4.Zl() || !this.r) {
            return false;
        }
        if ((!CreationReviewerExtKt.LLJJI(LJJJJI()) && !CreationReviewerExtKt.LLJILLL(LJJJJI())) || (interfaceC730560SeRLJJJJIZL = LJJJJIZL()) == null || !interfaceC730560SeRLJJJJIZL.xs() || C760300TlJ.LIZIZ(((InfiniWindowsPreviewApi) this.q.getValue(this, kPropertyArr[2])).r5().getData())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        int i;
        Integer num;
        super.onClick(view);
        if (LJJJJIZL() != null && (num = (Integer) this.b.getValue()) != null && num.intValue() == 0) {
            return;
        }
        InterfaceC730560SeR interfaceC730560SeRLJJJJIZL = LJJJJIZL();
        Intrinsics.checkNotNull(interfaceC730560SeRLJJJJIZL);
        boolean z = !interfaceC730560SeRLJJJJIZL.xs();
        if (view != null) {
            Context context = view.getContext();
            if (z) {
                i = R.string.__res_0x7f110762;
            } else {
                i = R.string.__res_0x7f110761;
            }
            C1473905j4.LIZ(view, context.getString(i));
        }
        LJJJJ(z, true);
    }

    public final void LJJJJ(boolean z, boolean z2) {
        int i;
        InterfaceC730560SeR interfaceC730560SeRLJJJJIZL = LJJJJIZL();
        if (interfaceC730560SeRLJJJJIZL != null) {
            interfaceC730560SeRLJJJJIZL.Rd(z);
        }
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        LIZJ(i, true);
        if (z2) {
            InfiniEditPageMobKt.LIZJ(C2268221DjV.LIZ().LJJIIJ().LJJJI(null, LJJJJI()), false);
        }
    }

    public C730550SeQ(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2220m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC730560SeR.class);
        this.p = C680170QfM.LIZ(diContainer, CreationData.class);
        this.q = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.r = true;
        this.s = new AObjectS155S0100000_17(this, 71);
        this.f2221t = new AObjectS155S0100000_17(this, 75);
        this.u = new AObjectS155S0100000_17(this, 73);
    }
}
