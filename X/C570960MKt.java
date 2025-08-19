package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerDescriptionCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerDescriptionCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerDescriptionState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerHomePageCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerHomePageCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerHomePageState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerTopAvatarCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerTopAvatarCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerTopAvatarState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570960MKt extends AbstractC570800MKd {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C570970MKu> f1700O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final Integer LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C570970MKu> LJIJ() {
        return this.f1700O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0().LIZJ(new C1705820uNl());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        C1704980uMP<C0MXR<? extends BaseContent>> param = LJIJ();
        Intrinsics.checkNotNullParameter(param, "param");
        return new C571900MOj(param).LIZJ(new AbstractC1705740uNd() { // from class: X.0MKv
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                StrangerTopAvatarCellLogic strangerTopAvatarCellLogic = new StrangerTopAvatarCellLogic(this.LIZJ.f1700O);
                strangerTopAvatarCellLogic.setClass(StrangerTopAvatarState.class, StrangerTopAvatarCellUI.class);
                ((ArrayList) this.LIZ).add(strangerTopAvatarCellLogic);
                IMUser singleChatFromUser = this.LIZJ.LJ(null).getSingleChatFromUser();
                if (singleChatFromUser != null && singleChatFromUser.isBusinessAccount()) {
                    return;
                }
                StrangerDescriptionCellLogic strangerDescriptionCellLogic = new StrangerDescriptionCellLogic(this.LIZJ.f1700O);
                strangerDescriptionCellLogic.setClass(StrangerDescriptionState.class, StrangerDescriptionCellUI.class);
                ((ArrayList) this.LIZ).add(strangerDescriptionCellLogic);
                StrangerHomePageCellLogic strangerHomePageCellLogic = new StrangerHomePageCellLogic(this.LIZJ.f1700O);
                strangerHomePageCellLogic.setClass(StrangerHomePageState.class, StrangerHomePageCellUI.class);
                ((ArrayList) this.LIZ).add(strangerHomePageCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570960MKt(InjectionAware injectionAware, C570970MKu data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1700O = new C1704980uMP<>(injectionAware, data, this);
    }
}
