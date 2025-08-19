package X;

import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515620pQz implements IBridgeMethodProvider {
    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = C1033090csi.LIZ.LIZ().LJJIJIIJI(providerFactory).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add(new C814000Vpj(providerFactory));
        arrayList.add(new C814060Vpp(providerFactory));
        arrayList.add(new C1550000qKR(providerFactory));
        return arrayList;
    }
}
