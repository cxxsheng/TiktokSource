package X;

import Y.AConsumerS105S0100000_18;
import Y.AObjectS288S0100000_18;
import Y.AObjectS352S0200000_18;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0T6C, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T6C extends LogicComponent<InterfaceC729130Sc8> implements InterfaceC729130Sc8, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final CreationData c;
    public final InfiniProjectData d;
    public final CompositeDisposable e;
    public boolean f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0T6C.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        if (!this.f) {
            CreativeMonitorExperiment.LJII("tool_performance_cover_first_frame", new ALambdaS902S0100000_18(this, 493));
            this.f = true;
        }
        this.e.clear();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = g;
        ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).Yh().observe(this, new AObjectS352S0200000_18(this, publishSubjectCreate, 0));
        ((InfiniWindowsPreviewApi) this.b.getValue(this, kPropertyArr[0])).az0().observe(this, new AObjectS288S0100000_18(this, 45));
        this.e.add(publishSubjectCreate.timeout(20000L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 491), 56), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 492), 56)));
    }

    public C0T6C(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        CreationData creationData = (CreationData) diContainer.LJII(null, CreationData.class);
        this.c = creationData;
        this.d = creationData.getEditorData();
        this.e = new CompositeDisposable();
    }
}
