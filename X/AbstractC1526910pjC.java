package X;

import android.view.View;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.device.PropsUtilsKt;
import com.bytedance.ies.bullet.lynx.init.LynxKitBase;
import com.bytedance.ies.bullet.service.base.IEventHandler;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.Behavior;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pjC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1526910pjC {
    public ILynxKitViewService kitView;
    public final BaseBulletService service;

    public IEventHandler createEventHandler() {
        return null;
    }

    public BulletContext getContext() {
        return null;
    }

    public String getDebugUrl() {
        return null;
    }

    public void injectLynxBuilder(LynxViewBuilder viewBuilder) {
        Intrinsics.checkNotNullParameter(viewBuilder, "viewBuilder");
    }

    public boolean onBackPressed() {
        return false;
    }

    public void onLoadStart(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
    }

    public void onLynxViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public abstract SchemaModelUnion parseSchema(String str, String str2);

    public abstract List<Behavior> provideBehavior();

    public abstract C1526580pif provideLynxInitParams();

    public C1527310pjq provideRenderCallback() {
        return null;
    }

    public TemplateData provideTemplateData() {
        return null;
    }

    public void registerSecureService(AbstractC1526600pih service) {
        Intrinsics.checkNotNullParameter(service, "service");
    }

    public void release(IKitViewService kitViewService) {
        Intrinsics.checkNotNullParameter(kitViewService, "kitViewService");
    }

    public void setDebugInitialData(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final ILynxKitViewService getKitView() {
        return this.kitView;
    }

    public final BaseBulletService getService() {
        return this.service;
    }

    public Map<String, C1527340pjt> createLynxModule() {
        return new LinkedHashMap();
    }

    public Map<String, Object> generateGlobalProps() {
        return new LinkedHashMap();
    }

    public final Map<String, Object> getGlobalProps() {
        Map<String, Object> deviceProps = PropsUtilsKt.getDeviceProps(KitType.LYNX, LynxKitBase.INSTANCE.getContext(), getContext());
        if (deviceProps == null) {
            deviceProps = new LinkedHashMap<>();
        }
        String lynxVersion = LynxEnv.inst().getLynxVersion();
        Intrinsics.checkNotNullExpressionValue(lynxVersion, "inst().lynxVersion");
        deviceProps.put("lynxSdkVersion", lynxVersion);
        deviceProps.putAll(generateGlobalProps());
        return deviceProps;
    }

    public final void setKitView(ILynxKitViewService iLynxKitViewService) {
        this.kitView = iLynxKitViewService;
    }

    public final void bindKitView(ILynxKitViewService kitView) {
        Intrinsics.checkNotNullParameter(kitView, "kitView");
        this.kitView = kitView;
    }

    public AbstractC1526910pjC(BaseBulletService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
    }
}
