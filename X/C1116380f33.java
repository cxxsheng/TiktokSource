package X;

import com.example.ug.explore.api.widget.AppWidgetKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f33, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116380f33 {
    public AppWidgetKey LIZ;
    public C1116740f3d LIZIZ;
    public InterfaceC1116770f3g LIZLLL;
    public int LIZJ = 118;
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";

    public final void LIZ(AppWidgetKey appWidgetKey) {
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        this.LIZ = appWidgetKey;
    }

    public final void LIZIZ(String title, String description, String positiveButtonDesc, String negativeButtonDesc) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(positiveButtonDesc, "positiveButtonDesc");
        Intrinsics.checkNotNullParameter(negativeButtonDesc, "negativeButtonDesc");
        this.LJFF = title;
        this.LJI = description;
        this.LJII = positiveButtonDesc;
        this.LJIIIIZZ = negativeButtonDesc;
    }
}
