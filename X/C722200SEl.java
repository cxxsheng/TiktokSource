package X;

import bolts.Task;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.publish.AnchorControlInfoSwitch;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722200SEl extends LogicComponent<InterfaceC383470Ety> implements InterfaceC383470Ety, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final String c;
    public final C722200SEl d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C722200SEl.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        ICommonFeedService.ItemTypeForAnchor itemTypeForAnchor;
        super.onCreate();
        if (AnchorControlInfoSwitch.LIZ()) {
            ExecutorService executorService = Task.BACKGROUND_EXECUTOR;
            final CreationData creationData = (CreationData) this.b.getValue(this, e[0]);
            executorService.execute(new Runnable(creationData) { // from class: X.0SEm
                public CallbackRunnable _d_p;
                public final CreationData a;

                @Override // java.lang.Runnable
                public final void run() {
                    ICommonFeedService.ItemTypeForAnchor itemTypeForAnchor2;
                    ToolsLogUtil.d(C761940Tnx.LIZIZ, "LoadRealTimeAnchorsTask", "run");
                    ICommonFeedService iCommonFeedServiceLIZ = CommonFeedService.LIZ();
                    String creationId = this.a.getEditContextModel().getCreationId();
                    if (creationId == null) {
                        creationId = C500380Jd3.LIZ();
                    }
                    if (C0T54.LIZ(this.a) instanceof C0T4G) {
                        itemTypeForAnchor2 = ICommonFeedService.ItemTypeForAnchor.VIDEO;
                    } else {
                        itemTypeForAnchor2 = ICommonFeedService.ItemTypeForAnchor.IMAGE;
                    }
                    iCommonFeedServiceLIZ.LJI(new ICommonFeedService.ItemSignature(creationId, itemTypeForAnchor2), C0TM1.LIZ(this.a));
                }

                {
                    Intrinsics.checkNotNullParameter(creationData, "creationData");
                    this.a = creationData;
                }
            });
            return;
        }
        ICommonFeedService iCommonFeedServiceLIZ = CommonFeedService.LIZ();
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = e;
        String creationId = ((BaseShortVideoContext) c680150QfK.getValue(this, kPropertyArr[0])).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        if (C0T54.LIZ((CreationData) this.b.getValue(this, kPropertyArr[0])) instanceof C0T4G) {
            itemTypeForAnchor = ICommonFeedService.ItemTypeForAnchor.VIDEO;
        } else {
            itemTypeForAnchor = ICommonFeedService.ItemTypeForAnchor.IMAGE;
        }
        iCommonFeedServiceLIZ.LJI(new ICommonFeedService.ItemSignature(creationId, itemTypeForAnchor), null);
    }

    public C722200SEl(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = "InfiniFeedAnchorComponent";
        this.d = this;
    }
}
