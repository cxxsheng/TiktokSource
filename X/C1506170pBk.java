package X;

import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pBk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1506170pBk implements IBridgeMethodProvider {
    public final List<IBridgeMethodProvider> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1506170pBk(List<? extends IBridgeMethodProvider> providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.LIZ = providers;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        List<IBridgeMethodProvider> list = this.LIZ;
        ArrayList arrayList = new ArrayList();
        for (IBridgeMethodProvider iBridgeMethodProvider : list) {
            if (iBridgeMethodProvider != null) {
                arrayList.addAll(iBridgeMethodProvider.createBridges(providerFactory));
            }
        }
        return arrayList;
    }
}
