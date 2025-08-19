package X;

import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u0R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691360u0R extends AbstractC1691340u0P {
    @Override // X.AbstractC1691340u0P
    public final Map<String, String> LIZLLL() {
        return MapsKt__MapsKt.emptyMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1691360u0R(String scene, C1691350u0Q buttonInfo) {
        super(scene, buttonInfo, CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
    }
}
