package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ft9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408440Ft9 extends AbstractC281970Aue {
    public final Map<String, Object> LIZIZ;

    @Override // X.AbstractC281970Aue
    public final Map<String, Object> LIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C408440Ft9(int i, String area) {
        super("windowFollowStateChanged");
        Intrinsics.checkNotNullParameter(area, "area");
        this.LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("followed", Integer.valueOf(i)), TuplesKt.to("follow_status", Integer.valueOf(i)), TuplesKt.to("area", area));
    }
}
