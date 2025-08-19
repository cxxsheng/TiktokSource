package X;

import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.live.livecontainer.base.ability.BdpLogger;
import com.bytedance.bdp.live.livecontainer.miniapp.MiniAppStartParams;
import com.bytedance.bdp.live.livecontainer.sonicgame.SonicPluginLauncher;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0ogi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486930ogi {
    public InterfaceC343270DRa<InterfaceC1486970ogm> LIZ;
    public InterfaceC343270DRa<InterfaceC1486980ogn> LIZIZ;

    public C1486930ogi(C1486940ogj c1486940ogj) {
        final C1486990ogo c1486990ogo = c1486940ogj.LIZ;
        this.LIZ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1486970ogm>(c1486990ogo) { // from class: X.0ogk
            public final C1486990ogo LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                return new InterfaceC1486970ogm() { // from class: X.0tfJ
                    @Override // X.InterfaceC1486970ogm
                    public final void LIZ(List<String> list, MiniAppStartParams miniAppStartParams) {
                        String schema;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            SchemaInfo.Builder builder = new SchemaInfo.Builder((String) it.next());
                            builder.scene(miniAppStartParams.LIZLLL);
                            builder.bdpLogLaunchFrom(miniAppStartParams.LJ);
                            SchemaInfo schemaInfoBuild = builder.build();
                            Unit unit = null;
                            if (schemaInfoBuild != null) {
                                schema = schemaInfoBuild.toSchema();
                            } else {
                                schema = null;
                            }
                            BdpAppPreloadEntity bdpAppPreloadEntity = new BdpAppPreloadEntity(schema, 0);
                            BdpPlatformService bdpPlatformService = (BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class);
                            if (bdpPlatformService != null) {
                                bdpPlatformService.preload(bdpAppPreloadEntity, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("plugin_name", "com.ss.android.ugc.aweme.miniapp")), null);
                                unit = Unit.INSTANCE;
                            }
                            arrayList.add(unit);
                        }
                    }
                };
            }

            {
                this.LIZ = c1486990ogo;
            }
        });
        final C1487000ogp c1487000ogp = c1486940ogj.LIZIZ;
        this.LIZIZ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1486980ogn>(c1487000ogp) { // from class: X.0ogl
            public final C1487000ogp LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                return new InterfaceC1486980ogn() { // from class: X.0tfw
                    @Override // X.InterfaceC1486980ogn
                    public final SonicPluginLauncher LIZ(String str) {
                        return new SonicPluginLauncher(str);
                    }

                    @Override // X.InterfaceC1486980ogn
                    public final void LIZIZ(String str) {
                        BdpLogger bdpLogger = BdpLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("preload sonic game: ");
                        sb.append(str);
                        bdpLogger.i("SonicGameService", StringBuilderCache.release(sb));
                        BdpAppPreloadEntity bdpAppPreloadEntity = new BdpAppPreloadEntity(str, 0);
                        BdpPlatformService bdpPlatformService = C1678660tfx.LIZ;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("plugin_name", "com.ss.android.ugc.aweme.miniapp");
                        BdpPlatformService bdpPlatformService2 = C1678660tfx.LIZ;
                        if (bdpPlatformService2 != null) {
                            bdpPlatformService2.preload(bdpAppPreloadEntity, linkedHashMap, null);
                        }
                    }
                };
            }

            {
                this.LIZ = c1487000ogp;
            }
        });
    }
}
