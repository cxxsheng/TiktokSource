package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.service.aircompress.AirCompressListener;
import com.bytedance.android.gamecp.host_api.service.aircompress.AirCompressModel;
import com.bytedance.android.gamecp.host_api.service.aircompress.IACPluginListener;
import com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressLogger;
import com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService;
import com.bytedance.android.gamecp_business_api.aircompress.IAirCompressService;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12b2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19826912b2 implements IHostAirCompressService {
    public IAirCompressService a;

    @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
    public final boolean isReady() {
        Hive.INSTANCE.getClass();
        return Hive.LIZJ("com.ss.android.ugc.aweme.bgpatch");
    }

    @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
    public final boolean isCompressFile(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        IAirCompressService iAirCompressService = this.a;
        if (iAirCompressService != null) {
            return iAirCompressService.isCompressFile(filePath);
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
    public final boolean isRestoringTask(String sourceFilePath) {
        Intrinsics.checkNotNullParameter(sourceFilePath, "sourceFilePath");
        IAirCompressService iAirCompressService = this.a;
        if (iAirCompressService != null) {
            return iAirCompressService.isRestoringTask(sourceFilePath);
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
    public final void setAirCompressLogger(IAirCompressLogger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        IAirCompressService iAirCompressService = this.a;
        if (iAirCompressService != null) {
            iAirCompressService.setAirCompressLogger(logger);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
    public final void initPlugin(IACPluginListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Hive.INSTANCE.getClass();
        if (Hive.LIZJ("com.ss.android.ugc.aweme.bgpatch")) {
            return;
        }
        LJI(this, null, listener, 1);
    }

    @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
    public final void airCompress(AirCompressModel airCompressModel) {
        Intrinsics.checkNotNullParameter(airCompressModel, "airCompressModel");
        Hive.INSTANCE.getClass();
        if (Hive.LIZJ("com.ss.android.ugc.aweme.bgpatch")) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().submit(new RunnableC19827112b4(this.a, airCompressModel));
        } else {
            LJI(this, airCompressModel, null, 2);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
    public final void startPatch(AirCompressModel airCompressModel) {
        Intrinsics.checkNotNullParameter(airCompressModel, "airCompressModel");
        Hive.INSTANCE.getClass();
        if (Hive.LIZJ("com.ss.android.ugc.aweme.bgpatch")) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().submit(new RunnableC19827212b5(this.a, airCompressModel));
        } else {
            LJI(this, airCompressModel, null, 2);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
    public final void setTmpSuffixConfig(String tmpSuffix, String replaceSuffix) {
        Intrinsics.checkNotNullParameter(tmpSuffix, "tmpSuffix");
        Intrinsics.checkNotNullParameter(replaceSuffix, "replaceSuffix");
        IAirCompressService iAirCompressService = this.a;
        if (iAirCompressService != null) {
            iAirCompressService.setTmpSuffixConfig(tmpSuffix, replaceSuffix);
        }
    }

    public static void LJI(final C19826912b2 c19826912b2, final AirCompressModel airCompressModel, final IACPluginListener iACPluginListener, int i) {
        if ((i & 1) != 0) {
            airCompressModel = null;
        }
        if ((i & 2) != 0) {
            iACPluginListener = null;
        }
        c19826912b2.getClass();
        C2320431FlW c2320431FlWUi = Hive.INSTANCE.loadService(IAirCompressService.class).ui();
        c2320431FlWUi.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.12b3
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
            public final void onSuccess(Object obj, String str) {
                IAirCompressService iAirCompressService = (IAirCompressService) obj;
                AirCompressModel airCompressModel2 = airCompressModel;
                if (airCompressModel2 == null) {
                    c19826912b2.a = iAirCompressService;
                    IACPluginListener iACPluginListener2 = iACPluginListener;
                    if (iACPluginListener2 != null) {
                        iACPluginListener2.onSuccess();
                        return;
                    }
                    return;
                }
                if (StringExtKt.isNotNullOrEmpty(airCompressModel2.getOldFilePath())) {
                    C19826912b2 c19826912b22 = c19826912b2;
                    AirCompressModel airCompressModel3 = airCompressModel;
                    c19826912b22.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().submit(new RunnableC19827212b5(iAirCompressService, airCompressModel3));
                    return;
                }
                C19826912b2 c19826912b23 = c19826912b2;
                AirCompressModel airCompressModel4 = airCompressModel;
                c19826912b23.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().submit(new RunnableC19827112b4(iAirCompressService, airCompressModel4));
            }
        });
        c2320431FlWUi.addOnFail(new PluginLoadFailCallback() { // from class: X.11VU
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i2) {
                AirCompressModel airCompressModel2 = airCompressModel;
                if (airCompressModel2 != null) {
                    AirCompressListener airCompressListener = airCompressModel2.getAirCompressListener();
                    if (airCompressListener != null) {
                        airCompressListener.onPluginFailed(i2, str);
                        return;
                    }
                    return;
                }
                IACPluginListener iACPluginListener2 = iACPluginListener;
                if (iACPluginListener2 == null) {
                    return;
                }
                iACPluginListener2.onFailed(i2, str);
            }
        });
        c2320431FlWUi.requireByUser("gameDownload");
    }
}
