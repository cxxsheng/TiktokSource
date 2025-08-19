package X;

import android.content.Context;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.util.textcorrection.EditorContentCorrectionManager;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0T9A, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T9A extends LogicComponent<C0T9B> implements C0T9B, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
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
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0T9A.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0T9A.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680160QfL c680160QfL = this.c;
        KProperty<?>[] kPropertyArr = e;
        C0TMB c0tmb = (C0TMB) c680160QfL.getValue(this, kPropertyArr[1]);
        if (c0tmb != null) {
            Context contextLJFF = C2274291DtI.LJFF(this);
            ArrayList arrayList = new ArrayList();
            if (C0T54.LIZLLL(((PublishPageParams) this.b.getValue(this, kPropertyArr[0])).a)) {
                arrayList.add(c0tmb.N40());
            }
            arrayList.add(c0tmb.C21());
            new EditorContentCorrectionManager(contextLJFF, this, arrayList, ((PublishPageParams) this.b.getValue(this, kPropertyArr[0])).a.getCreationId());
        }
    }

    public C0T9A(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = C680170QfM.LIZIZ(diContainer, C0TMB.class);
        this.d = "TitleErrorCorrection";
    }
}
