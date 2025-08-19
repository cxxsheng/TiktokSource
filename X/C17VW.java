package X;

import com.bytedance.android.livesdk.room.api.IBackendHandler;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17VW, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17VW implements InterfaceC921420Zyb, C07VH {
    public final List<IBackendHandler> a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC921420Zyb
    public final List<IBackendHandler> getRoomBackendHandlers() {
        return this.a;
    }

    public C17VW(C1277710jFG roomBackendHandlers) {
        Intrinsics.checkNotNullParameter(roomBackendHandlers, "roomBackendHandlers");
        this.a = CollectionsKt___CollectionsKt.toList(roomBackendHandlers);
    }
}
