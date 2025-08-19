package X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1167660gNl implements InterfaceC1167670gNm {
    public final FragmentActivity LIZ;
    public final BaseDiscoveryAndSearchFragment LIZIZ;
    public final InterfaceC1164330gIO LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public View LJFF;
    public View LJI;
    public SearchEditText LJII;
    public ImageButton LJIIIIZZ;
    public FrameLayout LJIIIZ;
    public DmtTextView LJIIJ;
    public int LJIIJJI;
    public final boolean LJIIL;

    public abstract void LIZJ(int i);

    @Override // X.InterfaceC1167670gNm
    public void unBind() {
    }

    public final C1164630gIs LIZ() {
        return (C1164630gIs) this.LJ.getValue();
    }

    public final SearchIntermediateViewModel LIZIZ() {
        return (SearchIntermediateViewModel) this.LIZLLL.getValue();
    }

    public AbstractC1167660gNl(FragmentActivity activity, BaseDiscoveryAndSearchFragment searchFragment, C1164300gIL c1164300gIL) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(searchFragment, "searchFragment");
        this.LIZ = activity;
        this.LIZIZ = searchFragment;
        this.LIZJ = c1164300gIL;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 949));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 948));
        this.LJIIJJI = -1;
        this.LJIIL = TiktokSkinHelper.isNightMode();
    }
}
