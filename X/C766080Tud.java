package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Tud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766080Tud extends LogicComponent<InterfaceC766090Tue> implements InterfaceC766090Tue, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C766070Tuc c;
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

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        EventCenter.registerJsEventSubscriber("event_user_type_changed", this.c);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        EventCenter.unregisterJsEventSubscriber("event_user_type_changed", this.c);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C766080Tud.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Tuc] */
    public C766080Tud(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = new JsEventSubscriber() { // from class: X.0Tuc
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                Integer num;
                EditContextModel editContextModel;
                BaseShortVideoContext baseShortVideoContextLIZ;
                EditContextModel editContextModel2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null && (map = params.toMap()) != null) {
                    C766080Tud c766080Tud = this.a;
                    Object obj = map.get("activity_video_type");
                    if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                        int iIntValue = num.intValue();
                        C680150QfK c680150QfK = c766080Tud.b;
                        KProperty<?>[] kPropertyArr = C766080Tud.e;
                        BaseShortVideoContext baseShortVideoContextLIZ2 = C718210Rzc.LIZ(((PublishPageParams) c680150QfK.getValue(c766080Tud, kPropertyArr[0])).a);
                        if (baseShortVideoContextLIZ2 != null && (editContextModel = baseShortVideoContextLIZ2.getEditContextModel()) != null && editContextModel.getActivityVideoType() == -1 && (baseShortVideoContextLIZ = C718210Rzc.LIZ(((PublishPageParams) c766080Tud.b.getValue(c766080Tud, kPropertyArr[0])).a)) != null && (editContextModel2 = baseShortVideoContextLIZ.getEditContextModel()) != null) {
                            editContextModel2.setActivityVideoType(iIntValue);
                        }
                    }
                }
            }
        };
        this.d = "ChangeActivityVideoTypeComponent";
    }
}
