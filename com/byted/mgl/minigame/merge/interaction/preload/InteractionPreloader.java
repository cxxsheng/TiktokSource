package com.byted.mgl.minigame.merge.interaction.preload;

import com.GlobalProxyLancet;
import com.byted.mgl.minigame.merge.interaction.view.InteractionLaunchViewManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.preload.AbsBdpAppPreloadListener;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.interaction.game.api.preload.IGamePreloadService;
import com.bytedance.interaction.game.api.service.InteractionServiceManager;
import com.bytedance.interaction.game.api.settings.IInteractiveGameSettings;
import com.bytedance.interaction.game.api.settings.IInteractiveSettingsService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS109S1000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractionPreloader implements IGamePreloadService {
    public static final InteractionPreloader INSTANCE = new InteractionPreloader();
    public static AtomicBoolean hasPreloadExcute = new AtomicBoolean(false);
    public static final InteractionPreloader$preloadListener$1 preloadListener = new AbsBdpAppPreloadListener() { // from class: com.byted.mgl.minigame.merge.interaction.preload.InteractionPreloader$preloadListener$1
        @Override // com.bytedance.bdp.bdpbase.core.preload.AbsBdpAppPreloadListener, com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener
        public void onPreloadFinish(int i, String msg, JSONObject jSONObject) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            Intrinsics.checkNotNullParameter(msg, "msg");
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload social game meta finish code: ");
            sb.append(i);
            sb.append(" msg: ");
            sb.append(msg);
            sb.append(" extra: ");
            if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            sb.append("!!!");
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.i("InteractionPreloader", objArr);
        }
    };

    @Override // com.bytedance.interaction.game.api.preload.IGamePreloadService
    public void preloadTmgRuntime() {
    }

    @Override // com.bytedance.interaction.game.api.preload.IGamePreloadService
    public void preloadSocialGameMetas() {
        IInteractiveGameSettings iInteractiveGameSettings;
        List<String> socialGamePreloadMetaConfig;
        if (hasPreloadExcute.get()) {
            BdpLogger.e("InteractionPreloader", "has preload social game meta");
            return;
        }
        hasPreloadExcute.set(true);
        IInteractiveSettingsService iInteractiveSettingsService = (IInteractiveSettingsService) InteractionServiceManager.INSTANCE.getService(IInteractiveSettingsService.class);
        if (iInteractiveSettingsService != null && (iInteractiveGameSettings = (IInteractiveGameSettings) iInteractiveSettingsService.getSettings(IInteractiveGameSettings.class)) != null && (socialGamePreloadMetaConfig = iInteractiveGameSettings.getSocialGamePreloadMetaConfig()) != null) {
            BdpLogger.i("InteractionPreloader", "preload social game meta start!!!");
            for (String str : socialGamePreloadMetaConfig) {
                SchemaInfo.Builder builder = new SchemaInfo.Builder();
                builder.appId(str);
                builder.host(SchemaInfo.Host.MICROGAME);
                builder.customField("tech_type", "17");
                SchemaInfo schemaInfoBuild = builder.build();
                if (schemaInfoBuild != null) {
                    INSTANCE.preloadMeta(schemaInfoBuild.toSchema());
                }
            }
        }
    }

    @Override // com.bytedance.interaction.game.api.preload.IGamePreloadService
    public void preloadLoadingView(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        InteractionLaunchViewManager.INSTANCE.preloadLoadingView(schema);
    }

    @Override // com.bytedance.interaction.game.api.preload.IGamePreloadService
    public void preloadMeta(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        BdpPool.runOnAsyncIfMain(new ALambdaS109S1000000_11(schema, 0));
    }
}
