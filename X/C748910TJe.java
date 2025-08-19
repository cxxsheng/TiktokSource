package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0TJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748910TJe extends LogicComponent<C0TJZ> implements C0TJZ, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final HashSet<InterfaceC748880TJb> c;
    public final String d;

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

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C748910TJe.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() throws com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException {
        /*
            r4 = this;
            super.onDestroy()
            java.util.HashSet<X.0TJb> r0 = r4.c
            boolean r0 = r0.isEmpty()
            r3 = 0
            if (r0 != 0) goto L18
            java.util.HashSet<X.0TJb> r1 = r4.c
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L3f
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L3f
        L18:
            X.0TiT r2 = X.C758540TiT.LIZ
            X.0QfK r1 = r4.b
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C748910TJe.e
            r0 = r0[r3]
            java.lang.Object r0 = r1.getValue(r4, r0)
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams r0 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams) r0
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r1 = r0.a
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData
            if (r0 != 0) goto L59
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData r1 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData) r1
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r1.getCreationData()
            r2.LIZ(r0)
        L39:
            java.util.HashSet<X.0TJb> r0 = r4.c
            r0.clear()
            return
        L3f:
            java.util.Iterator r1 = r1.iterator()
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r1.next()
            X.0TJb r0 = (X.InterfaceC748880TJb) r0
            r0.intercept()
            goto L39
        L53:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L59:
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData r1 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData) r1
            r1.getEditModel()
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException r0 = new com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C748910TJe.onDestroy():void");
    }

    @Override // X.C0TJZ
    public final void e90(C748870TJa interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.c.add(interceptor);
    }

    public C748910TJe(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = new HashSet<>();
        this.d = "DataPrefetchComponent";
    }
}
