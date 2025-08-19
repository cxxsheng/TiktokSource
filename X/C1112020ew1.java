package X;

import android.os.Bundle;
import com.example.ug.explore.api.widget.AppWidgetKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ew1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1112020ew1 {
    public final AppWidgetKey LIZ;
    public final InterfaceC1111910evq LIZIZ;
    public final Bundle LIZJ;

    public C1112020ew1(C1112030ew2 builder) {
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
