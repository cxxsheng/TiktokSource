package X;

import androidx.lifecycle.Lifecycle;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AuZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281920AuZ extends AbstractC281970Aue {
    public final Lifecycle.Event LIZIZ;
    public final Map<String, Object> LIZJ;

    @Override // X.AbstractC281970Aue
    public final Map<String, Object> LIZ() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C281920AuZ(Lifecycle.Event lifecycleEvent, String desc) {
        super("windowLifecycleStateChanged");
        Intrinsics.checkNotNullParameter(lifecycleEvent, "lifecycleEvent");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LIZIZ = lifecycleEvent;
        this.LIZJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event", desc));
    }
}
