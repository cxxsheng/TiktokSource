package com.bytedance.android.ec.sdk.plugin;

import X.C616590O0g;
import com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PluginHybridConfig implements IECBridgeProvider {
    public static final PluginHybridConfig INSTANCE = new PluginHybridConfig();
    public static final List<C616590O0g> BRIDGES = CollectionsKt__CollectionsKt.listOf((Object[]) new C616590O0g[]{new C616590O0g("openNativeSKU"), new C616590O0g("ecGallery"), new C616590O0g("getCjInfo"), new C616590O0g("ecomShowTaskBanner")});

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider
    public List<IECBridgeMethod> createBulletBridges() {
        ArrayList arrayList = new ArrayList();
        for (C616590O0g c616590O0g : BRIDGES) {
            if (INSTANCE.checkBulletBridge(c616590O0g)) {
                arrayList.add(new PluginBridgeMethod(c616590O0g.LIZ, "bullet"));
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider
    public List<IECBridgeMethod> createHostBridges() {
        ArrayList arrayList = new ArrayList();
        for (C616590O0g c616590O0g : BRIDGES) {
            if (INSTANCE.checkHostBridge(c616590O0g)) {
                arrayList.add(new PluginBridgeMethod(c616590O0g.LIZ, "host"));
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider
    public List<IECBridgeMethod> createLiveBridges() {
        ArrayList arrayList = new ArrayList();
        for (C616590O0g c616590O0g : BRIDGES) {
            if (INSTANCE.checkLiveBridge(c616590O0g)) {
                arrayList.add(new PluginBridgeMethod(c616590O0g.LIZ, "live"));
            }
        }
        return arrayList;
    }

    private final boolean checkBulletBridge(C616590O0g c616590O0g) {
        if (c616590O0g.LIZIZ.length() > 0 && !Intrinsics.areEqual(c616590O0g.LIZIZ, "bullet")) {
            return false;
        }
        return checkFlavorForBridge(c616590O0g);
    }

    private final boolean checkHostBridge(C616590O0g c616590O0g) {
        if (c616590O0g.LIZIZ.length() > 0 && !Intrinsics.areEqual(c616590O0g.LIZIZ, "host")) {
            return false;
        }
        return checkFlavorForBridge(c616590O0g);
    }

    private final boolean checkLiveBridge(C616590O0g c616590O0g) {
        if (c616590O0g.LIZIZ.length() > 0 && !Intrinsics.areEqual(c616590O0g.LIZIZ, "live")) {
            return false;
        }
        return checkFlavorForBridge(c616590O0g);
    }

    private final boolean checkFlavorForBridge(C616590O0g c616590O0g) {
        if (c616590O0g.LIZJ.length() == 0) {
            return true;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isHuoshan() && Intrinsics.areEqual(c616590O0g.LIZJ, "hotsson")) {
            return true;
        }
        if (!eCAppInfoService.isDyLite() || !Intrinsics.areEqual(c616590O0g.LIZJ, "dylite")) {
            return false;
        }
        return true;
    }
}
