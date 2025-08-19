package Y;

import X.C1FFE;
import X.C1FO8;
import X.C1FS0;
import X.C1G4Z;
import X.C2324421Frx;
import X.ViewOnClickListenerC2330451G4a;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.tag.widget.pagerview.SelectProductTagContainerView;
import com.ss.android.ugc.aweme.tag.widget.pagerview.SelectUserTagContainerView;
import com.ss.android.ugc.tools.view.style.StyleEditText;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes47.dex */
public class ASListenerS36S0100000_50 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
            case 2:
            case 7:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 1:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 7:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 8:
                onScrolled$3(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS36S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$5(ASListenerS36S0100000_50 aSListenerS36S0100000_50, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            ((C2324421Frx) aSListenerS36S0100000_50.l0).LIZLLL.LIZ();
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS36S0100000_50 aSListenerS36S0100000_50, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i != 1 && i != 2) {
                return;
            }
            C1FS0 c1fs0 = (C1FS0) aSListenerS36S0100000_50.l0;
            if (c1fs0.LIZIZ) {
                return;
            }
            c1fs0.LIZ.start();
            ((C1FS0) aSListenerS36S0100000_50.l0).LIZIZ = true;
            return;
        }
        ((C1FS0) aSListenerS36S0100000_50.l0).LIZ.stop();
        ((C1FS0) aSListenerS36S0100000_50.l0).LIZIZ = false;
    }

    public static final void onScrollStateChanged$1(ASListenerS36S0100000_50 aSListenerS36S0100000_50, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (((SelectProductTagContainerView) aSListenerS36S0100000_50.l0).LIZ(R.id.zzc).hasFocus()) {
            ((SelectProductTagContainerView) aSListenerS36S0100000_50.l0).LIZLLL();
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS36S0100000_50 aSListenerS36S0100000_50, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (((SelectUserTagContainerView) aSListenerS36S0100000_50.l0).LIZ(R.id.zzc).hasFocus()) {
            ((SelectUserTagContainerView) aSListenerS36S0100000_50.l0).LIZLLL();
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS36S0100000_50 aSListenerS36S0100000_50, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        StyleEditText styleEditText = ((C1G4Z) aSListenerS36S0100000_50.l0).i;
        if (styleEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            styleEditText = null;
        }
        if (styleEditText.hasFocus()) {
            ((C1G4Z) aSListenerS36S0100000_50.l0).LIZJ();
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS36S0100000_50 aSListenerS36S0100000_50, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        StyleEditText styleEditText = ((ViewOnClickListenerC2330451G4a) aSListenerS36S0100000_50.l0).j;
        if (styleEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            styleEditText = null;
        }
        if (styleEditText.hasFocus()) {
            ((ViewOnClickListenerC2330451G4a) aSListenerS36S0100000_50.l0).LIZJ();
        }
    }

    public static final void onScrolled$2(ASListenerS36S0100000_50 aSListenerS36S0100000_50, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C1FFE) aSListenerS36S0100000_50.l0).Yk1();
    }

    public static final void onScrolled$0(ASListenerS36S0100000_50 aSListenerS36S0100000_50, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C1FO8) aSListenerS36S0100000_50.l0).LIZ(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
    }

    public static final void onScrolled$3(ASListenerS36S0100000_50 aSListenerS36S0100000_50, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C2324421Frx c2324421Frx = (C2324421Frx) aSListenerS36S0100000_50.l0;
        int i3 = c2324421Frx.LJIIIZ - i2;
        c2324421Frx.LJIIIZ = i3;
        boolean z = false;
        c2324421Frx.LJIIIZ = RangesKt___RangesKt.coerceAtLeast(i3, 0);
        C2324421Frx c2324421Frx2 = (C2324421Frx) aSListenerS36S0100000_50.l0;
        if (c2324421Frx2.LJIIIZ > ((Number) c2324421Frx2.LJIIIIZZ.getValue()).intValue()) {
            z = true;
        }
        c2324421Frx2.LJIILL(z);
    }

    public static final void onScrolled$1(ASListenerS36S0100000_50 aSListenerS36S0100000_50, RecyclerView recyclerView, int i, int i2) {
        Object tag;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i > 0 && i > 25.0f) {
            View view = ((EditSlideScene) aSListenerS36S0100000_50.l0).p1;
            if (view != null && view.getVisibility() == 0) {
                return;
            }
            EditSlideScene editSlideScene = (EditSlideScene) aSListenerS36S0100000_50.l0;
            editSlideScene.getClass();
            View viewFindSnapView = ((SnapHelper) editSlideScene.x1.getValue()).findSnapView(recyclerView.getLayoutManager());
            if (viewFindSnapView == null || (tag = viewFindSnapView.getTag()) == null || !(tag instanceof SlipEffect) || !(tag instanceof SlipEffect)) {
                return;
            }
            editSlideScene.LLLLLLLLL(editSlideScene.LLLII().LLLLL((SlipEffect) tag, true) + 1);
        }
    }
}
