package X;

import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.api.IPlatformDataProcessor;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.platform.bullet.utils.XBridgeBulletStarter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0pPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1514880pPn {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(ContextProviderFactory contextProviderFactory) {
        IPlatformDataProcessor platformDataProcessor;
        IPlatformDataProcessor platformDataProcessor2;
        InterfaceC1514920pPr interfaceC1514920pPrLIZJ = C1515510pQo.LIZJ();
        if (interfaceC1514920pPrLIZJ != null) {
            interfaceC1514920pPrLIZJ.registerXBridge();
        }
        XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
        xContextProviderFactory.registerWeakHolder(Context.class, contextProviderFactory.provideInstance(Context.class));
        xContextProviderFactory.registerWeakHolder(ContextProviderFactory.class, contextProviderFactory);
        xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0pPp
            @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
            public final String getNameSpace() {
                return "rifle_x_bridge";
            }
        });
        ArrayList arrayList = new ArrayList();
        InterfaceC1526700pir interfaceC1526700pirLIZ = C1515510pQo.LIZ();
        if (interfaceC1526700pirLIZ != null && (platformDataProcessor2 = interfaceC1526700pirLIZ.getPlatformDataProcessor()) != null) {
            arrayList.add(platformDataProcessor2);
        }
        InterfaceC1526670pio interfaceC1526670pioLIZIZ = C1515510pQo.LIZIZ();
        if (interfaceC1526670pioLIZIZ != null && (platformDataProcessor = interfaceC1526670pioLIZIZ.getPlatformDataProcessor()) != null) {
            arrayList.add(platformDataProcessor);
        }
        return XBridgeBulletStarter.registerXBridgeModuleBridge(xContextProviderFactory, contextProviderFactory, arrayList, "rifle_x_bridge");
    }
}
