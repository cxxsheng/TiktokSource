package X;

import com.google.android.material.appbar.AppBarLayout;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZEU, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZEU {
    public final CachalotContext LIZ;
    public final AppBarLayout LIZIZ;
    public final List<FeedStructModel> LIZJ;
    public final C900540ZEj LIZLLL;
    public final C900460ZEb LJ;

    public C0ZEU(CachalotContext cachalotContext, AppBarLayout appBarLayout) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        this.LIZ = cachalotContext;
        this.LIZIZ = appBarLayout;
        this.LIZJ = new ArrayList();
        C900540ZEj c900540ZEj = new C900540ZEj();
        this.LIZLLL = c900540ZEj;
        this.LJ = new C900460ZEb(c900540ZEj);
    }
}
