package X;

import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.bullet.api.IBulletHostProxy;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pHu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509990pHu implements IBridgeMethodProvider {
    public final /* synthetic */ IBulletHostProxy LIZ;

    public C1509990pHu(IBulletHostProxy iBulletHostProxy) {
        this.LIZ = iBulletHostProxy;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        List<IBridgeMethod> listCreateBridges = this.LIZ.createBridges(providerFactory);
        Intrinsics.checkNotNull(listCreateBridges, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod>");
        return listCreateBridges;
    }
}
