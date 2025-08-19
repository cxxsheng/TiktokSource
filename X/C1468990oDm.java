package X;

import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oDm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1468990oDm {
    public static final C1333790khi LIZJ(MiniAppChooseScope miniAppChooseScope) {
        InterfaceC1469000oDn root;
        if (miniAppChooseScope != null && (root = miniAppChooseScope.getRoot()) != null) {
            return root.getStartParameter();
        }
        return null;
    }

    public static final boolean LIZLLL(MiniAppChooseScope miniAppChooseScope) {
        InterfaceC1469380oEP miniAppAnchorService;
        OpenPlatformContext openPlatformContextLIZ;
        if (miniAppChooseScope != null && (miniAppAnchorService = miniAppChooseScope.getMiniAppAnchorService()) != null && (openPlatformContextLIZ = miniAppAnchorService.LIZ()) != null) {
            return openPlatformContextLIZ.LJ();
        }
        return false;
    }

    public static final C1469180oE5 LIZ(InterfaceC1530005s7 interfaceC1530005s7) {
        ScopeManager scopeManager = ScopeManager.LIZ;
        if (interfaceC1530005s7 == null) {
            scopeManager.getClass();
            interfaceC1530005s7 = ScopeManager.LJ;
        }
        scopeManager.getClass();
        InterfaceC1530005s7 interfaceC1530005s7LIZJ = ScopeManager.LIZJ(interfaceC1530005s7, MiniAppChooseScope.class);
        if (interfaceC1530005s7LIZJ != null) {
            scopeManager.getClass();
            return (C1469180oE5) ScopeManager.LJFF(interfaceC1530005s7LIZJ, C1469180oE5.class);
        }
        return null;
    }

    public static final <T extends AbstractC1465370o7w> T LIZIZ(MiniAppChooseScope miniAppChooseScope, Class<T> cls) {
        InterfaceC1469380oEP miniAppAnchorService;
        OpenPlatformContext openPlatformContextLIZ;
        Intrinsics.checkNotNullParameter(cls, "cls");
        if (miniAppChooseScope != null && (miniAppAnchorService = miniAppChooseScope.getMiniAppAnchorService()) != null && (openPlatformContextLIZ = miniAppAnchorService.LIZ()) != null) {
            return (T) openPlatformContextLIZ.LIZIZ(cls);
        }
        return null;
    }
}
