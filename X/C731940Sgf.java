package X;

import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.BeautyArchitectureTransformation;
import com.ss.android.ugc.aweme.property.EditPageAddBeauty;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMobHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Sgf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731940Sgf extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] u;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2222m;
    public final LifecycleOwner n;
    public boolean o;
    public final C680160QfL p;
    public final C680150QfK q;
    public final C680150QfK r;
    public final AObjectS155S0100000_17 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f2223t;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f110cf5;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f08340b;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f110cf5;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.BEAUTY_EFFECT;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2222m;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C731940Sgf.class, "beautyPanelApi", "getBeautyPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/beauty/InfiniBeautyPanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C731940Sgf.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C731940Sgf.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.BEAUTY_EFFECT;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.s);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.f2223t);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJJ() {
        InterfaceC1391570mCu interfaceC1391570mCuBM0;
        if (BeautyArchitectureTransformation.LIZ()) {
            InterfaceC691070Qww interfaceC691070Qww = (InterfaceC691070Qww) this.p.getValue(this, u[0]);
            if (interfaceC691070Qww != null && (interfaceC1391570mCuBM0 = interfaceC691070Qww.bM0()) != null) {
                interfaceC1391570mCuBM0.LJFF();
                return;
            }
            return;
        }
        InfiniBeautyMobHelper.LJIIJJI((CreationData) this.q.getValue(this, u[1]));
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (!this.o || !EditPageAddBeauty.LIZ()) {
            return false;
        }
        if (EditPageAddBeauty.LIZIZ().LIZIZ()) {
            C680150QfK c680150QfK = this.r;
            KProperty<?>[] kPropertyArr = u;
            if (!InfiniPackDataReviewerExtKt.LJJLIIIIJ(((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[2])).r5().getData()) || ((InfiniWindowsPreviewApi) this.r.getValue(this, kPropertyArr[2])).r5().getData().getOriginDataList().size() != 1) {
                return false;
            }
        }
        if (C760300TlJ.LIZIZ(((InfiniWindowsPreviewApi) this.r.getValue(this, u[2])).r5().getData())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        InterfaceC1391570mCu interfaceC1391570mCuBM0;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        C680160QfL c680160QfL = this.p;
        KProperty<?>[] kPropertyArr = u;
        InterfaceC691070Qww interfaceC691070Qww = (InterfaceC691070Qww) c680160QfL.getValue(this, kPropertyArr[0]);
        if (interfaceC691070Qww != null) {
            interfaceC691070Qww.Z01(true);
        }
        if (BeautyArchitectureTransformation.LIZ()) {
            InterfaceC691070Qww interfaceC691070Qww2 = (InterfaceC691070Qww) this.p.getValue(this, kPropertyArr[0]);
            if (interfaceC691070Qww2 != null && (interfaceC1391570mCuBM0 = interfaceC691070Qww2.bM0()) != null) {
                interfaceC1391570mCuBM0.LJIL();
                return;
            }
            return;
        }
        InfiniBeautyMobHelper.LIZJ((CreationData) this.q.getValue(this, kPropertyArr[1]));
    }

    public C731940Sgf(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2222m = diContainer;
        this.n = lifecycleOwner;
        this.o = true;
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC691070Qww.class);
        this.q = C680170QfM.LIZ(diContainer, CreationData.class);
        this.r = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.s = new AObjectS155S0100000_17(this, 77);
        this.f2223t = new AObjectS155S0100000_17(this, 79);
    }
}
