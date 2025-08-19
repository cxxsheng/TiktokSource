package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pOR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1514040pOR {
    @JvmStatic
    public static final List<IBridgeMethod> LIZ(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1514090pOW(providerFactory));
        arrayList.add(new C533900Kq1(providerFactory));
        arrayList.add(new C1154120g1v(providerFactory));
        arrayList.add(new C1514060pOT(providerFactory));
        arrayList.add(new C1514030pOQ(providerFactory));
        arrayList.add(new C1514020pOP(providerFactory));
        arrayList.add(new C814230Vq6(providerFactory));
        return arrayList;
    }
}
