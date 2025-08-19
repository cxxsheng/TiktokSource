package X;

import android.view.View;
import com.bytedance.android.btm.bridge.IHybridContainerContext;
import com.bytedance.ies.xbridge.model.context.IXContextProvider;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.lynx.tasm.LynxView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pDV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507260pDV implements IHybridContainerContext {
    @Override // com.bytedance.android.btm.bridge.IHybridContainerContext
    public final String getHybridContainerType(XContextProviderFactory contextProvider) {
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        if (contextProvider.has(LynxView.class)) {
            return "lynx";
        }
        return "unkown";
    }

    @Override // com.bytedance.android.btm.bridge.IHybridContainerContext
    public final View obtainView(XContextProviderFactory contextProvider) {
        IXContextProvider provider;
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        if (!contextProvider.has(LynxView.class) || (provider = contextProvider.getProvider(LynxView.class)) == null) {
            return null;
        }
        return (View) provider.provideInstance();
    }

    @Override // com.bytedance.android.btm.bridge.IHybridContainerContext
    public final String getPageUrl(XContextProviderFactory contextProvider) {
        IXContextProvider provider;
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        if (!contextProvider.has(LynxView.class) || (provider = contextProvider.getProvider(LynxView.class)) == null || (lynxView = (LynxView) provider.provideInstance()) == null) {
            return null;
        }
        return lynxView.getTemplateUrl();
    }
}
