package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.livetab.LiveTabViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Czw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252931Czw {
    public final LiveTabViewModel LIZ;
    public final RecyclerView LIZIZ;
    public C2252901Czt LIZJ;

    public final void LIZ() {
        C2252901Czt c2252901Czt = this.LIZJ;
        if (c2252901Czt != null) {
            c2252901Czt.LIZJ.clear();
            c2252901Czt.LIZLLL.clear();
        }
    }

    public C2252931Czw(LiveTabViewModel tabViewModel, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(tabViewModel, "tabViewModel");
        this.LIZ = tabViewModel;
        this.LIZIZ = recyclerView;
    }
}
