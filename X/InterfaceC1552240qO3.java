package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import java.util.List;

/* renamed from: X.0qO3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1552240qO3 {
    InterfaceC1553390qPu getDepend();

    List<IBridgeMethod> provideBridges(ContextProviderFactory contextProviderFactory, long j);

    List<IBridgeMethod> providerLegacyBridges(ContextProviderFactory contextProviderFactory, List<String> list);
}
