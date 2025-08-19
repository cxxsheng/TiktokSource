package X;

import com.example.ug.explore.api.widget.AppWidgetKey;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f2V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116040f2V {
    public final AppWidgetKey LIZ;
    public final boolean LIZIZ;
    public final List<C1116760f3f> LIZJ;
    public final int LIZLLL;
    public InterfaceC288470BCg LJ;

    public C1116040f2V(C1116050f2W builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        AppWidgetKey appWidgetKey = builder.LIZ;
        if (appWidgetKey == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appWidgetKey");
            appWidgetKey = null;
        }
        this.LIZ = appWidgetKey;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZJ;
        this.LJ = builder.LJ;
        this.LIZLLL = builder.LIZLLL;
    }
}
