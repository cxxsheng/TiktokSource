package X;

import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.ss.android.ugc.aweme.ad.hybrid.api.settings.RifleJsbListSettings;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qD7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545460qD7 implements IBridgeMethodProvider {
    public final /* synthetic */ C1545650qDQ LIZ;

    public C1545460qD7(C1545650qDQ c1545650qDQ) {
        this.LIZ = c1545650qDQ;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        List<IBridgeMethod> listCreateNonIDLBridges = MainServiceImpl.createIMainServicebyMonsterPlugin(false).createNonIDLBridges(providerFactory);
        Intrinsics.checkNotNullExpressionValue(listCreateNonIDLBridges, "createNonIDLBridges(...)");
        IAdLandPageService.Companion.getClass();
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) listCreateNonIDLBridges, (Iterable) C1550160qKh.LIZ().registerAdLynxBridge(providerFactory)), (Iterable) C1550160qKh.LIZ().registerPlayableBridge(providerFactory)), (Iterable) C1550160qKh.LIZ().registerAdRifleBridge(providerFactory));
        C1545650qDQ c1545650qDQ = this.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPlus) {
            String name = ((IGenericBridgeMethod) obj).getName();
            c1545650qDQ.getClass();
            if (!ArraysKt___ArraysKt.contains((String[]) RifleJsbListSettings.LIZIZ.getValue(), name)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
