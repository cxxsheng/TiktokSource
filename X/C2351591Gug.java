package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.experiment.MiniAppPreloadCheckAB;
import com.ss.android.ugc.aweme.experiment.MiniAppPreloadDelayAB;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;

/* renamed from: X.1Gug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2351591Gug {
    public static void LIZ(final int i, final String str, final Map map) {
        SchemaInfo.Host host;
        SchemaInfo schemaInfoBuild;
        if (!TextUtils.equals(str, C2351631Guk.LIZ) && C1267810izI.LIZ) {
            Lazy lazy = MiniAppPreloadCheckAB.LIZ;
            if (((Number) lazy.getValue()).intValue() != 1) {
                if (((Number) lazy.getValue()).intValue() == 2) {
                    int iIntValue = ((Number) MiniAppPreloadDelayAB.LIZ.getValue()).intValue();
                    if (iIntValue > 0) {
                        C2351631Guk.LIZ = str;
                        ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.1Gui
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C2351591Gug.LIZ(i, str, map);
                            }
                        }, iIntValue, TimeUnit.MILLISECONDS);
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (i == 2 && !NetworkUtils.LJFF(AppContextManager.INSTANCE.getApplicationContext())) {
            return;
        }
        ISettingsDepend settingsDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getSettingsDepend();
        if (settingsDepend.enablePreloadMini()) {
            if (BdpApiUtils.isBdpPreloadType(i) && !settingsDepend.enablePreloadLynxMini()) {
                return;
            }
            if (i == 3) {
                i = 1;
            }
            if (map == null || (schemaInfoBuild = SchemaInfo.parse((String) map.get("schema"))) == null) {
                if (i == 1) {
                    host = SchemaInfo.Host.MICROAPP;
                } else {
                    host = SchemaInfo.Host.MICROGAME;
                }
                SchemaInfo.Builder builder = new SchemaInfo.Builder();
                builder.appId(str);
                builder.host(host);
                builder.customField("tech_type", String.valueOf(i));
                schemaInfoBuild = builder.build();
                if (schemaInfoBuild == null) {
                    return;
                }
            }
            final BdpAppPreloadEntity bdpAppPreloadEntity = new BdpAppPreloadEntity(schemaInfoBuild, 0);
            BdpPool.runOnAsyncIfMain(new Runnable() { // from class: X.0IcU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).preload(bdpAppPreloadEntity, map, null);
                }
            });
        }
    }
}
