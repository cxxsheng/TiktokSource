package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.textpushguide.TextPushGuideCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.textpushguide.TextPushGuideCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.textpushguide.TextPushGuideState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MXH, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MXH extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1788O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1788O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MXI
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                TextPushGuideCellLogic textPushGuideCellLogic = new TextPushGuideCellLogic(this.LIZJ.f1788O);
                textPushGuideCellLogic.setClass(TextPushGuideState.class, TextPushGuideCellUI.class);
                ((ArrayList) this.LIZ).add(textPushGuideCellLogic);
                TimeCellLogic timeCellLogic = new TimeCellLogic(this.LIZJ.f1788O);
                timeCellLogic.setClass(TimeState.class, TimeCellUI.class);
                ((ArrayList) this.LIZ).add(timeCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MXH(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1788O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        C1754270vdu.LJFF().LJJIIJ();
        return super.LJJJJZI(message, baseContent);
    }
}
