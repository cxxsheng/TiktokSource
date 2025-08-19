package X;

import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508600pFf implements IBridgeMethodProvider {
    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return C1033090csi.LIZ.LIZ().createJSDownloadMethods(providerFactory);
    }
}
