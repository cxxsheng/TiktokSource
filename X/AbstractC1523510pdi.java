package X;

import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.ILoadUriListener;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.lynx.tasm.LynxEnv;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pdi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1523510pdi implements ILynxKitViewService {
    public KitType a = KitType.LYNX;
    public InterfaceC895170YxM b;

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final boolean ensureViewCreated() {
        return false;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final AbstractC1523490pdg getKitViewCallback() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void listenPreserveDataChanged(Function1<Object, Unit> callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void load(String url, ILoadUriListener iLoadUriListener) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void load(byte[] templateArray, String str) {
        Intrinsics.checkNotNullParameter(templateArray, "templateArray");
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService, X.InterfaceC1526460piT
    public final void loadUri(String url, IBulletLifeCycle lifeCycle, String sessionId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final boolean onBackPressed() {
        return false;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void reload() {
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void reloadCurrentUrl() {
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void reloadTemplate() {
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void reloadTemplateWithGlobalProps() {
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void reloadTemplateWithGlobalProps(Map<String, ? extends Object> globalProps) {
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void renderSSR(byte[] template, String baseUrl, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void renderSSRHydrate(byte[] templateArray, String baseUrl, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(templateArray, "templateArray");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void resetData() {
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void setKitViewCallback(AbstractC1523490pdg abstractC1523490pdg) {
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void setPreCreate(boolean z) {
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void triggerBlankDetect() {
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void updateGlobalProps(Map<String, ? extends Object> globalprops) {
        Intrinsics.checkNotNullParameter(globalprops, "globalprops");
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void updateScreenMetrics(int i, int i2) {
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final InterfaceC895170YxM getContextProviderFactory() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final KitType getKitType() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final SccConfig.SccLevel getSccLevel() {
        return SccConfig.SccLevel.SAFE;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final String getSdkVersion() {
        String lynxVersion = LynxEnv.inst().getLynxVersion();
        Intrinsics.checkNotNullExpressionValue(lynxVersion, "inst().lynxVersion");
        return lynxVersion;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void setContextProviderFactory(InterfaceC895170YxM interfaceC895170YxM) {
        this.b = interfaceC895170YxM;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService, com.bytedance.ies.bullet.service.base.IKitViewService
    public final boolean ensureViewCreated(String schemaUrl) {
        Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void registerSecureService(AbstractC1526600pih service) {
        Intrinsics.checkNotNullParameter(service, "service");
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void setKitType(KitType kitType) {
        Intrinsics.checkNotNullParameter(kitType, "<set-?>");
        this.a = kitType;
    }
}
