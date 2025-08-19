package X;

import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f38, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116430f38 {
    public final AppWidgetKey LIZ;
    public final C1116450f3A LIZIZ;
    public final int LIZJ;
    public InterfaceC1424405b5 LIZLLL;

    public C1116430f38(C1116460f3B builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZJ = R.style.__res_0x7f120c9b;
        AppWidgetKey appWidgetKey = builder.LIZ;
        if (appWidgetKey == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appWidgetKey");
            appWidgetKey = null;
        }
        this.LIZ = appWidgetKey;
        this.LIZIZ = builder.LIZIZ;
        this.LIZLLL = builder.LIZJ;
    }
}
