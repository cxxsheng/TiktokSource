package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Job;

/* renamed from: X.0SdI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729850SdI extends LogicComponent<InterfaceC729860SdJ> implements InterfaceC729860SdJ, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final String d;
    public Job e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    public final PublishData s0() {
        return ((PublishPageParams) this.b.getValue(this, f[0])).a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job job = this.e;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        C2268221DjV.LIZ().LJIIZILJ().LJJIZ(s0().getCreationId());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C729850SdI.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C729850SdI.class, "recommendHashTagApi", "getRecommendHashTagApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/recommendhashtag/RecommendHashTagApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x017b  */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() throws com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C729850SdI.onCreate():void");
    }

    public C729850SdI(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC747040TBz.class);
        this.d = "JingXuanBasicLogicComponent";
    }
}
