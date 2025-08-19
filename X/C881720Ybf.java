package X;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ybf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881720Ybf extends SearchScrollStateManager {
    public int LJIILIIL;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0
    public final boolean LIZLLL() {
        boolean z = C222200mf.LIZ;
        return C222200mf.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0
    public final int LJIIIIZZ() {
        int i = C222000md.LIZ;
        return C222000md.LIZ;
    }

    public C881720Ybf(boolean z, AppBarLayout appBarLayout, RecyclerView recyclerView) {
        super(recyclerView, null, null);
        if (z && appBarLayout != null) {
            appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.0Ybk
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                    C881720Ybf c881720Ybf = this.a;
                    int i2 = c881720Ybf.LJIILIIL - i;
                    c881720Ybf.LJIILIIL = i;
                    Intrinsics.checkNotNull(appBarLayout2);
                    if (!C881880Ybv.LIZ(appBarLayout2) && i2 > 0) {
                        this.a.LJIIZILJ(0, i2);
                    }
                }
            });
        }
    }
}
