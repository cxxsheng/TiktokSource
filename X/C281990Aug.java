package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281990Aug {
    public static final C281980Auf LIZ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Auf] */
    static {
        final String str = "header";
        LIZ = new AbstractC281970Aue(str) { // from class: X.0Auf
            public final Map<String, String> LIZIZ;

            @Override // X.AbstractC281970Aue
            public final Map<String, Object> LIZ() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("windowEnterLiveRoom");
                Intrinsics.checkNotNullParameter(str, "action");
                this.LIZIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", str));
            }
        };
        final String str2 = "small_window";
        new AbstractC281970Aue(str2) { // from class: X.0Auf
            public final Map<String, String> LIZIZ;

            @Override // X.AbstractC281970Aue
            public final Map<String, Object> LIZ() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("windowEnterLiveRoom");
                Intrinsics.checkNotNullParameter(str2, "action");
                this.LIZIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", str2));
            }
        };
    }
}
