package X;

import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pNr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513680pNr implements InterfaceC1512600pM7 {
    public final /* synthetic */ IBridgeMethodProvider LIZ;

    public C1513680pNr(IBridgeMethodProvider iBridgeMethodProvider) {
        this.LIZ = iBridgeMethodProvider;
    }

    @Override // X.InterfaceC1512600pM7
    public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return this.LIZ.createBridges(providerFactory);
    }
}
