package X;

import com.example.ug.explore.api.widget.AppWidgetKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HlF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454500HlF {
    public final AppWidgetKey LIZ;
    public final C1116490f3E LIZIZ;
    public final InterfaceC452340Hhl LIZJ;

    public C454500HlF(C454510HlG builder) {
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
