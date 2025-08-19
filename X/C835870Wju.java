package X;

import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835870Wju {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(ContextProviderFactory providerFactory, List bridgeProviders) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(bridgeProviders, "bridgeProviders");
        ArrayList arrayList = new ArrayList();
        Iterator it = bridgeProviders.iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((IBridgeMethodProvider) it.next()).createBridges(providerFactory).iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
        return arrayList;
    }
}
