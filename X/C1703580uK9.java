package X;

import com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic.FormatTopicContainerUI;
import com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic.TopicBgCellLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic.TopicBgCellUI;
import com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic.TopicBgState;
import com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic.TopicContentCellLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic.TopicContentCellUI;
import com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic.TopicContentState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uK9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703580uK9 extends AbstractC570800MKd {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1703660uKH> f3668O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final Integer LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1703660uKH> LJIJ() {
        return this.f3668O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0uJs
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                TopicBgCellLogic topicBgCellLogic = new TopicBgCellLogic(this.LIZJ.f3668O);
                topicBgCellLogic.setClass(TopicBgState.class, TopicBgCellUI.class);
                ((ArrayList) this.LIZ).add(topicBgCellLogic);
                TopicContentCellLogic topicContentCellLogic = new TopicContentCellLogic(this.LIZJ.f3668O);
                topicContentCellLogic.setClass(TopicContentState.class, TopicContentCellUI.class);
                ((ArrayList) this.LIZ).add(topicContentCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new AbstractC1705730uNc() { // from class: X.0uNf
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                AbstractC1710600uVT<FormatTopicContainerUI> abstractC1710600uVT = new AbstractC1710600uVT<FormatTopicContainerUI>() { // from class: X.0uNj
                };
                abstractC1710600uVT.LIZ(FormatTopicContainerUI.class);
                ((ArrayList) this.LIZ).add(abstractC1710600uVT);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703580uK9(InjectionAware injectionAware, C1703660uKH data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3668O = new C1704980uMP<>(injectionAware, data, this);
    }
}
