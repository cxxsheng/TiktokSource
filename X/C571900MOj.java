package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.ArrayList;

/* renamed from: X.0MOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571900MOj extends AbstractC1705740uNd {
    public final /* synthetic */ C1704980uMP<C0MXR<? extends BaseContent>> LIZJ;

    @Override // X.AbstractC1705740uNd
    public final void LIZ() {
        TimeCellLogic timeCellLogic = new TimeCellLogic(this.LIZJ);
        timeCellLogic.setClass(TimeState.class, TimeCellUI.class);
        ((ArrayList) this.LIZ).add(timeCellLogic);
        NoticeCellLogic noticeCellLogic = new NoticeCellLogic(this.LIZJ);
        noticeCellLogic.setClass(NoticeState.class, NoticeCellUI.class);
        ((ArrayList) this.LIZ).add(noticeCellLogic);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C571900MOj(C1704980uMP<? extends C0MXR<? extends BaseContent>> c1704980uMP) {
        this.LIZJ = c1704980uMP;
    }
}
