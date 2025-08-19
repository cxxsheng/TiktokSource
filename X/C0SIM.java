package X;

import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.brush.BrushMobHelpKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SIM, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SIM extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] x;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2165m;
    public final LifecycleOwner n;
    public final C680160QfL o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final C680150QfK r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2166t;
    public final Lazy u;
    public final AObjectS155S0100000_17 v;
    public final AObjectS155S0100000_17 w;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1129d2;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f082673;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1129d2;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.BRUSH;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2165m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.BRUSH;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.v);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.w);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0SIM.class, "brushApi", "getBrushApi()Lcom/ss/android/ugc/aweme/brush/BrushApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0SIM.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0SIM.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0SIM.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C0SIM.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        boolean z;
        boolean z2;
        if (this.n.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("supportFeature: ----brushApi: ");
        C680160QfL c680160QfL = this.o;
        KProperty<?>[] kPropertyArr = x;
        if (c680160QfL.getValue(this, kPropertyArr[0]) == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        boolean zLLLIIIL = CreationReviewerExtKt.LLLIIIL((CreationData) this.p.getValue(this, kPropertyArr[1]));
        boolean zLLLLLLLLLL = CreationReviewerExtKt.LLLLLLLLLL((CreationData) this.p.getValue(this, kPropertyArr[1]));
        if (!zLLLIIIL && !zLLLLLLLLLL) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.f2166t || this.o.getValue(this, kPropertyArr[0]) == null || !((Boolean) this.u.getValue()).booleanValue() || !z2 || C760300TlJ.LIZIZ(((InfiniWindowsPreviewApi) this.r.getValue(this, kPropertyArr[3])).r5().getData())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        Boolean boolValueOf;
        C694510R5y<TaskStatus> c694510R5yEO;
        TaskStatus taskStatusLIZLLL;
        C680160QfL c680160QfL = this.s;
        KProperty<?>[] kPropertyArr = x;
        InterfaceC740260Su5 interfaceC740260Su5 = (InterfaceC740260Su5) c680160QfL.getValue(this, kPropertyArr[4]);
        if (interfaceC740260Su5 != null && (c694510R5yEO = interfaceC740260Su5.eO()) != null && (taskStatusLIZLLL = c694510R5yEO.LIZLLL()) != null) {
            boolValueOf = Boolean.valueOf(taskStatusLIZLLL.isGenericPreprocessing());
        } else {
            boolValueOf = null;
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            CreativeStyleToastFactory.LIZJ(LJI(), "模板应用中，此功能不可使用");
            return;
        }
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        BrushMobHelpKt.LJI(C2268221DjV.LIZ().LJJIIJ().LJJIJ((CreationData) this.p.getValue(this, kPropertyArr[1]), ((InterfaceC756950Tfu) this.q.getValue(this, kPropertyArr[2])).LJJIJLIJ().indexOf(((InfiniWindowsPreviewApi) this.r.getValue(this, kPropertyArr[3])).r5())));
        super.onClick(view);
        InterfaceC717540RyX interfaceC717540RyX = (InterfaceC717540RyX) this.o.getValue(this, kPropertyArr[0]);
        if (interfaceC717540RyX != null) {
            interfaceC717540RyX.F8();
        }
    }

    public C0SIM(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2165m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC717540RyX.class);
        this.p = C680170QfM.LIZ(diContainer, CreationData.class);
        this.q = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.r = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.s = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        this.f2166t = true;
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(344));
        this.v = new AObjectS155S0100000_17(this, 82);
        this.w = new AObjectS155S0100000_17(this, 84);
    }
}
