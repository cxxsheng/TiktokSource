package com.bytedance.android.gamecp.business.gamedetail.page.detail;

import X.AbstractC19658911p2;
import X.C19626811jr;
import X.C19656911oi;
import X.C19657011oj;
import X.C19658811p1;
import X.C19664911q0;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameDetailTabPageV4 extends AbstractC19658911p2<C19656911oi> {
    public final C19626811jr LJIIJJI;
    public final List<C19658811p1> LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;

    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r13, int r14, org.json.JSONObject r15) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.page.detail.GameDetailTabPageV4.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameDetailTabPageV4(C19626811jr c19626811jr, List<C19658811p1> list, String tabId, String tabName) {
        super("tab_game_detail");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LJIIJJI = c19626811jr;
        this.LJIIL = list;
        this.LJIILIIL = tabId;
        this.LJIILJJIL = tabName;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19656911oi> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19656911oi>, Unit> function1) {
        return new C19657011oj(this.LJIIJJI, new ALambdaS262S0300000_39(this, c19664911q0, fragmentManager, 12), function1, this.LJIIL);
    }
}
