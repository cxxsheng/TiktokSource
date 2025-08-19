package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.BubbleContent;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondGuideTipVO;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter.GrouponDiamondGuideTipCardPresenter;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983700bb3 implements InterfaceC983990bbW {
    public final /* synthetic */ GrouponDiamondGuideTipCardPresenter LIZ;
    public final /* synthetic */ DiamondGuideTipVO LIZIZ;

    @Override // X.InterfaceC983990bbW
    public final void LIZIZ(ElementGuideBubbleStruct bubble) {
        String title;
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        ((C984000bbX) this.LIZ.l.getValue()).Zk1(bubble.getTarget());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateHasUndertaken: ");
        BubbleContent content = bubble.getContent();
        if (content != null) {
            title = content.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        CrashlyticsWrapper.log(4, "GuideTipCard", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC983990bbW
    public final void LJ(ElementGuideBubbleStruct bubble) {
        String target;
        AbstractEntranceItem abstractEntranceItemHw0;
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        InterfaceC987320bgt interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(this.LIZ.c.LIZ.getLifecycleOwner());
        if (interfaceC987320bgtLIZ != null && (target = bubble.getTarget()) != null && (abstractEntranceItemHw0 = interfaceC987320bgtLIZ.Hw0(target)) != null) {
            abstractEntranceItemHw0.LJIILIIL(bubble, "c47327.d482502", "bubble");
        }
    }

    @Override // X.InterfaceC983990bbW
    public final void LIZ(ElementGuideBubbleStruct bubble) {
        String title;
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        C979490bUG.LIZ(new C978570bSm("bubble", "element_guide_bubble", true), this.LIZ.c.LIZ.getPageType());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShow: ");
        BubbleContent content = bubble.getContent();
        if (content != null) {
            title = content.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        CrashlyticsWrapper.log(4, "GuideTipCard", StringBuilderCache.release(sb));
        C635702Tg.LIZ(((C984000bbX) this.LIZ.l.getValue()).e, new Pair(bubble, Boolean.TRUE));
    }

    @Override // X.InterfaceC983990bbW
    public final void LIZLLL(ElementGuideBubbleStruct bubble) {
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        InterfaceC983710bb4 interfaceC983710bb4LIZJ = C988970bjY.LIZIZ.LIZJ(this.LIZ.c.LIZ);
        String title = null;
        if (interfaceC983710bb4LIZJ != null) {
            interfaceC983710bb4LIZJ.lh0(Integer.valueOf(this.LIZIZ.getCardType()), null);
        }
        GrouponDiamondGuideTipCardPresenter grouponDiamondGuideTipCardPresenter = this.LIZ;
        grouponDiamondGuideTipCardPresenter.k = null;
        C635702Tg.LIZ(((C984000bbX) grouponDiamondGuideTipCardPresenter.l.getValue()).e, new Pair(bubble, Boolean.FALSE));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDismiss: ");
        BubbleContent content = bubble.getContent();
        if (content != null) {
            title = content.getTitle();
        }
        sb.append(title);
        CrashlyticsWrapper.log(4, "GuideTipCard", StringBuilderCache.release(sb));
    }

    public C983700bb3(GrouponDiamondGuideTipCardPresenter grouponDiamondGuideTipCardPresenter, DiamondGuideTipVO diamondGuideTipVO) {
        this.LIZ = grouponDiamondGuideTipCardPresenter;
        this.LIZIZ = diamondGuideTipVO;
    }

    @Override // X.InterfaceC983990bbW
    public final void LIZJ(ElementGuideBubbleStruct elementGuideBubbleStruct, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C983970bbU.LJFF(this.LIZ.c.LIZ.getPageType(), elementGuideBubbleStruct, reason);
    }
}
