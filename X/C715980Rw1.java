package X;

import Y.AObjectS155S0100000_17;
import Y.AObjectS287S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Rw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715980Rw1 extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] y;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2103m;
    public final LifecycleOwner n;
    public final C680160QfL o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final C680160QfL r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f2104t;
    public final AObjectS155S0100000_17 u;
    public final AObjectS155S0100000_17 v;
    public final AObjectS287S0100000_17 w;
    public final AObjectS287S0100000_17 x;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f110827;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f08332c;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f110827;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.VOICE;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2103m;
    }

    public final InfiniWindowsPreviewApi LJJJJ() {
        return (InfiniWindowsPreviewApi) this.q.getValue(this, y[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C715980Rw1.class, "infiniAudioEffectApi", "getInfiniAudioEffectApi()Lcom/ss/android/ugc/aweme/tools/infini/audioeffect/InfiniAudioEffectApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C715980Rw1.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C715980Rw1.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C715980Rw1.class, "advanceEditorComponent", "getAdvanceEditorComponent()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C692300Qyv c692300QyvY6;
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.VOICE;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.f2104t);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.u);
        }
        LJJJJ().Yh().observe(this.n, this.w);
        LJJJJ().Ec().observe(this.n, this.v);
        C0SPH c0sph = (C0SPH) this.r.getValue(this, y[3]);
        if (c0sph != null && (c692300QyvY6 = c0sph.Y6()) != null) {
            c692300QyvY6.observe(this.n, this.x);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (!this.s || CreationReviewerExtKt.F0((CreationData) this.p.getValue(this, y[1]))) {
            return false;
        }
        List<InterfaceC732090Sgu> listLLJ = LJJJJ().r5().getEditor().LJIIJ().LLJ();
        if (!(listLLJ instanceof Collection) || !listLLJ.isEmpty()) {
            Iterator<T> it = listLLJ.iterator();
            while (it.hasNext()) {
                if (((InterfaceC732090Sgu) it.next()).LJIILLIIL().hasChangeSpeed()) {
                    return false;
                }
            }
        }
        if (CreationReviewerExtKt.LLIFFJFJJ(LJJJJ().Ae().getCreationData())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        C680160QfL c680160QfL = this.o;
        KProperty<?>[] kPropertyArr = y;
        InterfaceC715990Rw2 interfaceC715990Rw2 = (InterfaceC715990Rw2) c680160QfL.getValue(this, kPropertyArr[0]);
        if (interfaceC715990Rw2 != null) {
            interfaceC715990Rw2.IN();
        }
        InfiniEditPageMobKt.LIZIZ(C2268221DjV.LIZ().LJJIIJ().LJJJI(null, (CreationData) this.p.getValue(this, kPropertyArr[1])));
    }

    public C715980Rw1(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2103m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC715990Rw2.class);
        this.p = C680170QfM.LIZ(diContainer, CreationData.class);
        this.q = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.r = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.f2104t = new AObjectS155S0100000_17(this, 87);
        this.u = new AObjectS155S0100000_17(this, 91);
        this.v = new AObjectS155S0100000_17(this, 88);
        this.w = new AObjectS287S0100000_17(this, 151);
        this.x = new AObjectS287S0100000_17(this, 150);
    }
}
