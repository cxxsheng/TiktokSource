package X;

import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355560Dq3 {
    public final RecyclerView LIZ;
    public final Map<String, LinearLayout> LIZIZ;
    public final FrameLayout LIZJ;
    public final boolean LIZLLL;
    public final AbstractC356090Dqu LJ;
    public final AbstractC355910Dqc LJFF;
    public final Map<String, AbstractC356380DrN> LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C355560Dq3(RecyclerView yataBodyContainer, Map<String, ? extends LinearLayout> yataCustomContainers, FrameLayout frameLayout, boolean z, AbstractC356090Dqu loadingWidget, AbstractC355910Dqc errorWidget, Map<String, ? extends AbstractC356380DrN> widgets) {
        Intrinsics.checkNotNullParameter(yataBodyContainer, "yataBodyContainer");
        Intrinsics.checkNotNullParameter(yataCustomContainers, "yataCustomContainers");
        Intrinsics.checkNotNullParameter(loadingWidget, "loadingWidget");
        Intrinsics.checkNotNullParameter(errorWidget, "errorWidget");
        Intrinsics.checkNotNullParameter(widgets, "widgets");
        this.LIZ = yataBodyContainer;
        this.LIZIZ = yataCustomContainers;
        this.LIZJ = frameLayout;
        this.LIZLLL = z;
        this.LJ = loadingWidget;
        this.LJFF = errorWidget;
        this.LJI = widgets;
    }
}
