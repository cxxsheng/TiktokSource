package X;

import com.example.ug.explore.api.widget.AppWidgetKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f39, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116440f39 {
    public final AppWidgetKey LIZ;
    public final C1116370f32 LIZIZ;
    public InterfaceC1112950exW LIZJ;

    public C1116440f39(C1116480f3D builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        AppWidgetKey appWidgetKey = builder.LIZ;
        if (appWidgetKey == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appWidgetKey");
            appWidgetKey = null;
        }
        this.LIZ = appWidgetKey;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZJ;
    }
}
