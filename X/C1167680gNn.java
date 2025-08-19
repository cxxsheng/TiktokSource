package X;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBarStyleExperiment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gNn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167680gNn extends AbstractC1167660gNl {
    public final String LJIILIIL;
    public SearchBarStyleExperiment.Config LJIILJJIL;
    public View LJIILL;
    public View LJIILLIIL;
    public ImageView LJIIZILJ;
    public View LJIJ;
    public ConstraintLayout LJIJI;

    @Override // X.AbstractC1167660gNl
    public final void LIZJ(int i) {
        SearchBarStyleExperiment.Config configLJII;
        if (this.LJIIJJI == i) {
            return;
        }
        this.LJIIJJI = i;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    return;
                }
                List<String> list = C1167710gNq.LIZ;
                configLJII = C1167710gNq.LJIIIZ();
            } else {
                List<String> list2 = C1167710gNq.LIZ;
                configLJII = C1167710gNq.LJI();
            }
        } else {
            List<String> list3 = C1167710gNq.LIZ;
            configLJII = C1167710gNq.LJII();
        }
        if (configLJII == null) {
            return;
        }
        LJ(configLJII);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e6  */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.view.View r8) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1167680gNn.LIZLLL(android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0185  */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.Integer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.search.abtest.experiment.SearchBarStyleExperiment.Config r13) {
        /*
            Method dump skipped, instructions count: 877
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1167680gNn.LJ(com.ss.android.ugc.aweme.search.abtest.experiment.SearchBarStyleExperiment$Config):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1167680gNn(FragmentActivity activity, BaseDiscoveryAndSearchFragment searchFragment, C1164300gIL c1164300gIL) {
        super(activity, searchFragment, c1164300gIL);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(searchFragment, "searchFragment");
        this.LJIILIIL = "SearchBarComponent";
    }
}
