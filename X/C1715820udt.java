package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.AvatarContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentAndSireContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentBottomContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentLeftContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentTopContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentViewContainerUI;
import java.util.ArrayList;

/* renamed from: X.0udt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715820udt extends AbstractC1705730uNc {
    @Override // X.AbstractC1705730uNc
    public final void LIZ() {
        C1715870udy c1715870udy = new C1715870udy();
        c1715870udy.LIZ(ContentTopContainerUI.class);
        ((ArrayList) this.LIZ).add(c1715870udy);
        C1715850udw c1715850udw = new C1715850udw();
        c1715850udw.LIZ(ContentBottomContainerUI.class);
        ((ArrayList) this.LIZ).add(c1715850udw);
        C1715860udx c1715860udx = new C1715860udx();
        c1715860udx.LIZ(ContentLeftContainerUI.class);
        ((ArrayList) this.LIZ).add(c1715860udx);
        AbstractC1710600uVT<ContentViewContainerUI> abstractC1710600uVT = new AbstractC1710600uVT<ContentViewContainerUI>() { // from class: X.0udz
        };
        abstractC1710600uVT.LIZ(ContentViewContainerUI.class);
        ((ArrayList) this.LIZ).add(abstractC1710600uVT);
        C1706090uOC c1706090uOC = new C1706090uOC();
        c1706090uOC.LIZ(ContentAndSireContainerUI.class);
        ((ArrayList) this.LIZ).add(c1706090uOC);
        C1715840udv c1715840udv = new C1715840udv();
        c1715840udv.LIZ(AvatarContainerUI.class);
        ((ArrayList) this.LIZ).add(c1715840udv);
    }
}
