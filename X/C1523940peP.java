package X;

import android.webkit.WebView;
import com.bytedance.ies.argus.api.ArgusContainerDelegate;
import com.bytedance.ies.argus.api.ArgusWebDelegate;
import com.bytedance.ies.argus.repository.ArgusConfigManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.kit.web.IWebSecureDelegate;
import com.bytedance.ies.bullet.secure.ArgusWebDelegateAdapter;
import com.bytedance.ies.bullet.secure.HybridSecureManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0peP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523940peP {
    public static ArgusWebDelegateAdapter LIZ(InterfaceC1521490paS providerFactory, WebView webView) {
        ArgusContainerDelegate argusContainerDelegate;
        IWebSecureDelegate iWebSecureDelegateLIZ;
        ArgusWebDelegate argusWebDelegate;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        BulletContext context = providerFactory.getContext();
        if (context == null) {
            Lazy<HybridSecureManager> lazy = HybridSecureManager.LIZJ;
            argusContainerDelegate = C1517240pTb.LIZ().LIZIZ();
        } else {
            argusContainerDelegate = context.getArgusContainerDelegate();
        }
        if (argusContainerDelegate != null) {
            Lazy<ArgusConfigManager> lazy2 = ArgusConfigManager.LJIIJJI;
            if (C1522490pc4.LIZ().LIZ) {
                argusWebDelegate = null;
            } else {
                C1522530pc8.LIZ.getClass();
                C1522530pc8.LIZ();
                argusWebDelegate = new ArgusWebDelegate();
                argusWebDelegate.LIZ = argusContainerDelegate;
                argusWebDelegate.LIZ(webView);
            }
            return new ArgusWebDelegateAdapter(argusWebDelegate, null, providerFactory);
        }
        if (Intrinsics.areEqual(providerFactory.LIZJ(), Boolean.TRUE) || (iWebSecureDelegateLIZ = providerFactory.LIZ()) == null) {
            return null;
        }
        return new ArgusWebDelegateAdapter(null, iWebSecureDelegateLIZ, providerFactory);
    }
}
