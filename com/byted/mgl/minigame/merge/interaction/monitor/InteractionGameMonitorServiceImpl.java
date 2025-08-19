package com.byted.mgl.minigame.merge.interaction.monitor;

import com.byted.mgl.minigame.merge.interaction.context.InteractionAppContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.interaction.game.api.lifecycle.IGameMonitorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractionGameMonitorServiceImpl implements IGameMonitorService {
    @Override // com.bytedance.interaction.game.api.lifecycle.IGameMonitorService
    public void beforeLoadTemplateWithUrl(String url, String originUrl) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(originUrl);
        if (schemaInfo == null) {
            return;
        }
        BdpAppEvent.Builder builder = BdpAppEvent.builder("mp_download_start", schemaInfo, InteractionAppContext.INSTANCE.getOrCreateAppContext(schemaInfo, schemaInfo.getAppId()).e.getMetaInfo());
        TriggerType triggerType = TriggerType.normal;
        builder.kv("request_type", triggerType);
        builder.kv("pkg_name", "__APP__");
        builder.kv("subpkg_trigger", triggerType);
        builder.flush();
    }

    @Override // com.bytedance.interaction.game.api.lifecycle.IGameMonitorService
    public void onInteractionGameLoadFinish(final String url, final String originUrl, final long j, final boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        BdpPool.execute(new Function0<Unit>() { // from class: com.byted.mgl.minigame.merge.interaction.monitor.InteractionGameMonitorServiceImpl.onInteractionGameLoadFinish.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String str;
                SchemaInfo schemaInfo = SchemaInfo.Companion.parse(originUrl);
                if (schemaInfo != null) {
                    BdpAppEvent.Builder builder = BdpAppEvent.builder("mp_download_result", schemaInfo, InteractionAppContext.INSTANCE.getOrCreateAppContext(schemaInfo, schemaInfo.getAppId()).e.getMetaInfo());
                    TriggerType triggerType = TriggerType.normal;
                    builder.kv("request_type", triggerType);
                    builder.kv("pkg_name", "__APP__");
                    builder.kv("subpkg_type", "main");
                    builder.kv("subpkg_trigger", triggerType);
                    builder.kv("pkg_compress_type", 1);
                    builder.kv("url", url);
                    builder.kv("duration", Long.valueOf(j));
                    if (z) {
                        str = "success";
                    } else {
                        str = "fail";
                    }
                    builder.kv("result_type", str);
                    builder.flush();
                }
                return Unit.INSTANCE;
            }
        });
    }
}
