package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282010Aui {
    public static final C282000Auh LIZ;
    public static final C282000Auh LIZIZ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Auh] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Auh] */
    static {
        final String str = "click";
        LIZ = new AbstractC281970Aue(str) { // from class: X.0Auh
            public final Map<String, String> LIZIZ;

            @Override // X.AbstractC281970Aue
            public final Map<String, Object> LIZ() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("windowBack");
                Intrinsics.checkNotNullParameter(str, "type");
                this.LIZIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", str));
            }
        };
        final String str2 = "system";
        LIZIZ = new AbstractC281970Aue(str2) { // from class: X.0Auh
            public final Map<String, String> LIZIZ;

            @Override // X.AbstractC281970Aue
            public final Map<String, Object> LIZ() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("windowBack");
                Intrinsics.checkNotNullParameter(str2, "type");
                this.LIZIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", str2));
            }
        };
    }
}
