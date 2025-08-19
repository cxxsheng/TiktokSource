package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.MateChatThemeSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.AchieveFriendAvatarCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.AchieveFriendAvatarState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.AchieveFriendCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.NewStyleContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.SayHelloCellLogical;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.SayHelloCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.SayHelloState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571880MOh extends AbstractC570800MKd {

    /* renamed from: O, reason: collision with root package name */
    public final boolean f1727O;
    public final C1704980uMP<C571820MOb> P;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final Integer LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C571820MOb> LJIJ() {
        return this.P;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJJIL() {
        return C0FDZ.LIZ(16);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJJJ() {
        return C0FDZ.LIZ(16);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        C1704980uMP<C0MXR<? extends BaseContent>> param = LJIJ();
        Intrinsics.checkNotNullParameter(param, "param");
        return new C571900MOj(param).LIZJ(new AbstractC1705740uNd() { // from class: X.0uT1
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                AchieveFriendAvatarCellLogic achieveFriendAvatarCellLogic = new AchieveFriendAvatarCellLogic(this.LIZJ.P);
                achieveFriendAvatarCellLogic.setClass(AchieveFriendAvatarState.class, AchieveFriendCellUI.class);
                ((ArrayList) this.LIZ).add(achieveFriendAvatarCellLogic);
                if (this.LIZJ.f1727O) {
                    SayHelloCellLogical sayHelloCellLogical = new SayHelloCellLogical(this.LIZJ.P);
                    sayHelloCellLogical.setClass(SayHelloState.class, SayHelloCellUI.class);
                    ((ArrayList) this.LIZ).add(sayHelloCellLogical);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        AbstractC1705730uNc c1705820uNl;
        C1704110uL0 c1704110uL0 = new C1704110uL0();
        if (this.f1727O) {
            c1705820uNl = new AbstractC1705730uNc() { // from class: X.0uNp
                @Override // X.AbstractC1705730uNc
                public final void LIZ() {
                    AbstractC1710600uVT<NewStyleContainerUI> abstractC1710600uVT = new AbstractC1710600uVT<NewStyleContainerUI>() { // from class: X.0uNq
                    };
                    abstractC1710600uVT.LIZ(NewStyleContainerUI.class);
                    ((ArrayList) this.LIZ).add(abstractC1710600uVT);
                }
            };
        } else {
            c1705820uNl = new C1705820uNl();
        }
        return c1704110uL0.LIZJ(c1705820uNl);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new C0MYZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C571880MOh(InjectionAware injectionAware, C571820MOb data) {
        SystemContent systemContent;
        String prioritySubTitle;
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        boolean z = false;
        if (C016V.LIZ() && MateChatThemeSetting.LIZ() && (systemContent = (SystemContent) data.LIZIZ) != null && (prioritySubTitle = systemContent.getPrioritySubTitle()) != null && prioritySubTitle.length() > 0) {
            z = true;
        }
        this.f1727O = z;
        this.P = new C1704980uMP<>(injectionAware, data, this);
    }
}
