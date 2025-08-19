package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSuffixMetaRequester;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ikg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479630Ikg extends AbsSuffixMetaRequester {
    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSuffixMetaRequester
    public final String getQuery_SuffixMeta_Sdkversion() {
        return "16000201";
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSuffixMetaRequester
    public final String getQuery_SuffixMeta_Bdpdeviceid() {
        return HostAppInfoUtil.getInstance().getDeviceId();
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSuffixMetaRequester
    public final String getQuery_SuffixMeta_Bdpdeviceplatform() {
        return HostAppInfoUtil.getInstance().getDevicePlatform();
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSuffixMetaRequester
    public final String getQuery_SuffixMeta_Bdpversioncode() {
        return HostAppInfoUtil.getInstance().getVersionCode();
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSuffixMetaRequester
    public final String getQuery_SuffixMeta_Channel() {
        return HostAppInfoUtil.getInstance().getChannel();
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSuffixMetaRequester
    public final String getQuery_SuffixMeta_Deviceplatform() {
        return HostAppInfoUtil.getInstance().getDevicePlatform();
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSuffixMetaRequester
    public final String getQuery_SuffixMeta_Osversion() {
        return HostAppInfoUtil.getInstance().getOsVersion();
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSuffixMetaRequester
    public final String getQuery_SuffixMeta_Tmajssdkversion() {
        return HostAppInfoUtil.getInstance().getBdpSDKVersion();
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSuffixMetaRequester
    public final String getQuery_SuffixMeta_Version() {
        return ((AbsSuffixMetaRequester) this).appContext.getAppInfo().getVersionType().name();
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSuffixMetaRequester
    public final String getQuery_SuffixMeta_Versioncode() {
        return HostAppInfoUtil.getInstance().getVersionCode();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C479630Ikg(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
