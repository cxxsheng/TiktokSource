package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.scope.LiveRoomScope;
import com.bytedance.android.live.multilink.external.api.core.scope.MultiLinkRoomScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oh1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487120oh1 implements C07VH, C17W3 {
    public final LiveRoomScope a;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C17W3
    public final void LJIILL() {
        ALogger.e("MultiLinkScopeProvider", "onRoomReady: ");
    }

    @Override // X.C07VH
    public final void onStart() {
        ALogger.e("MultiLinkScopeProvider", "onStart: ");
        LiveRoomScope parent = this.a;
        Intrinsics.checkNotNullParameter(parent, "parent");
        MultiLinkRoomScope.__ScopeImpl __scopeimpl = new MultiLinkRoomScope.__ScopeImpl(parent);
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
    }

    public C1487120oh1(LiveRoomScope instScope) {
        Intrinsics.checkNotNullParameter(instScope, "instScope");
        this.a = instScope;
    }
}
