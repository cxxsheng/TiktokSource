package X;

import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0krx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340140krx<R> implements InterfaceC1341230kti<C1335420kkL, R> {
    @Override // X.InterfaceC1341230kti
    public final void LIZJ(Class downgradeType, String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(downgradeType, "downgradeType");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC1341230kti
    public final void LJFF(String tag, InterfaceC1340790kt0 collectData) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
    }

    @Override // X.InterfaceC1341230kti
    public final void LIZ(String tag, InterfaceC1340790kt0 collectData, int i) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
    }

    @Override // X.InterfaceC1341230kti
    public final void LIZIZ(String tag, InterfaceC1340790kt0 collectData, String from) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // X.InterfaceC1341230kti
    public final void LJII(InterfaceC1340790kt0 collectData, String tag, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
    }

    @Override // X.InterfaceC1341230kti
    public final void LIZLLL(String tag, InterfaceC1340790kt0 collectData, boolean z, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
    }

    @Override // X.InterfaceC1341230kti
    public final void LJ(String tag, InterfaceC1340790kt0 collectData, boolean z, Exception ex) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(ex, "ex");
    }

    @Override // X.InterfaceC1341230kti
    public final void LJI(String tag, InterfaceC1340790kt0 collectData, boolean z, ICollectEventManager.CollectEventReason reason, String from) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(from, "from");
    }
}
