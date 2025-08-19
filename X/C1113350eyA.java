package X;

import com.example.ug.explore.api.widget.AppWidgetKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113350eyA {
    public final AppWidgetKey LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final InterfaceC1117050f48 LIZLLL;

    public C1113350eyA(C1112940exV builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        AppWidgetKey appWidgetKey = builder.LIZ;
        if (appWidgetKey == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appWidgetKey");
            appWidgetKey = null;
        }
        this.LIZ = appWidgetKey;
        this.LIZIZ = 3;
        this.LIZJ = 200L;
        this.LIZLLL = builder.LIZIZ;
    }
}
