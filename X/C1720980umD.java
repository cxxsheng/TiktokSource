package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsUI;
import com.ss.android.ugc.aweme.im.chatroomdelegate.ChatRoomGroupDelegate;
import com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomGroupDelegate;
import com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0umD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720980umD implements IChatRoomGroupDelegate {
    public static final C1720980umD LIZIZ = new C1720980umD();
    public final /* synthetic */ IChatRoomGroupDelegate LIZ;

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomGroupDelegate
    public final void LIZ(IdleTipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.LIZ.LIZ(nestedRipsUI, ripsContext, displayTiming);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomGroupDelegate
    public final void LIZIZ(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.LIZ.LIZIZ(nestedRipsUI, ripsContext);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomGroupDelegate
    public final void LIZJ(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.LIZ.LIZJ(nestedRipsUI, ripsContext);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomGroupDelegate
    public final void LIZLLL(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.LIZ.LIZLLL(nestedRipsUI, ripsContext);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomGroupDelegate
    public final void LJ(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.LIZ.LJ(nestedRipsUI, ripsContext);
    }

    public C1720980umD() {
        IChatRoomGroupDelegate iChatRoomGroupDelegateLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IChatRoomGroupDelegate.class, false);
        if (serviceFromMap != null) {
            iChatRoomGroupDelegateLJFF = (IChatRoomGroupDelegate) serviceFromMap;
        } else {
            iChatRoomGroupDelegateLJFF = ChatRoomGroupDelegate.LJFF();
        }
        this.LIZ = iChatRoomGroupDelegateLJFF;
    }
}
