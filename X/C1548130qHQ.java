package X;

import com.bytedance.android.ec.core.bullet.ECBulletBridgeProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qHQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548130qHQ implements IBridgeMethodProvider {
    public static final C1548130qHQ LIZ = new C1548130qHQ();

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ECBulletBridgeProvider.LIZ.getValue().getClass();
        return ECBulletBridgeProvider.LIZ(providerFactory);
    }
}
