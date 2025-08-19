package X;

import androidx.compose.runtime.snapshots.SnapshotKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0FOC, reason: invalid class name */
/* loaded from: classes54.dex */
public final /* synthetic */ class C0FOC implements C0FOB {
    public final /* synthetic */ Function2 LIZ;

    public /* synthetic */ C0FOC(Function2 function2) {
        this.LIZ = function2;
    }

    @Override // X.C0FOB
    public final void dispose() {
        Function2 function2 = this.LIZ;
        synchronized (SnapshotKt.LIZJ) {
            SnapshotKt.LJII = CollectionsKt___CollectionsKt.minus(SnapshotKt.LJII, function2);
        }
    }
}
