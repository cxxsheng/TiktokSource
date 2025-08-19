package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Auk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282030Auk extends AbstractC281970Aue {
    public final String LIZIZ;

    @Override // X.AbstractC281970Aue
    public final Map<String, Object> LIZ() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("current", this.LIZIZ));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C282030Auk(String current) {
        super("windowTabSwitch");
        Intrinsics.checkNotNullParameter(current, "current");
        this.LIZIZ = current;
    }
}
