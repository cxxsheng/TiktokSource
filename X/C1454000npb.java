package X;

import com.bytedance.android.live.broadcast.api.scope.BroadcastInLiveInstanceScope;
import com.bytedance.android.live.broadcast.api.scope.BroadcastInteractionScope;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0npb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454000npb implements InterfaceC1454150npq, InterfaceC1453890npQ {
    public final BroadcastInLiveInstanceScope a;
    public final C1454010npc b;
    public final BroadcastInteractionScope c;

    @Override // X.InterfaceC1453890npQ
    public final <T extends InterfaceC638270Oty> T getService(Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        return (T) this.b.getService(serviceCls);
    }

    public C1454000npb(BroadcastInLiveInstanceScope parentScope, DataCenter dataCenter) {
        C1454010npc c1454010npc = new C1454010npc();
        Intrinsics.checkNotNullParameter(parentScope, "parentScope");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = parentScope;
        this.b = c1454010npc;
        BroadcastInteractionScope.__ScopeImpl __scopeimpl = new BroadcastInteractionScope.__ScopeImpl(parentScope);
        __scopeimpl.setBroadcastInteractionInstance(this);
        __scopeimpl.__buildScope();
        this.c = __scopeimpl;
    }
}
