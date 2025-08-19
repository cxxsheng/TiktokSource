package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408970mey {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final C1DHJ LIZ(C1DHL config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new C1DHJ(config, CollectionsKt__CollectionsKt.emptyList());
    }

    @JvmStatic
    public static final C1DHJ LIZIZ(C1DHL config, List plugins) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        return new C1DHJ(config, plugins);
    }
}
