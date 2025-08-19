package X;

import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0TEJ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TEJ extends UISlotComponent<C0TEM, C0QV0, C0TEL, C0TEK> implements C0TEM, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final Function0<C0TEL> b;
    public final Function0<C0TEK> c;
    public final String d;
    public final C680150QfK e;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0TEL> getDefaultStates() {
        return this.b;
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

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0TEK> getSceneActions() {
        return this.c;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0TEJ.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws UnsupportedBranchException {
        super.onCreate();
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = f;
        PublishData publishData = ((PublishPageParams) c680150QfK.getValue(this, kPropertyArr[0])).a;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                UploadSaveModel saveModel = ((CreationDataPublishData) publishData).getCreationData().getPublishModel().getSaveModel();
                if (saveModel != null) {
                    saveModel.setWatermarkStrategy(((PublishPageParams) this.e.getValue(this, kPropertyArr[0])).d ? 1 : 0);
                    return;
                }
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0TEJ(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = AFLambdaS316S0000000_18.get$arr$(459);
        this.c = AFLambdaS316S0000000_18.get$arr$(460);
        this.d = "BottomReminderComponent";
        this.e = C680170QfM.LIZ(diContainer, PublishPageParams.class);
    }
}
