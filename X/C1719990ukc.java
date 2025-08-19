package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsUI;
import com.ss.android.ugc.aweme.im.chatroomdelegate.ChatRoomSingleDelegate;
import com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate;
import com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ukc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719990ukc implements IChatRoomSingleDelegate {
    public static final C1719990ukc LIZIZ = new C1719990ukc();
    public final /* synthetic */ IChatRoomSingleDelegate LIZ;

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LIZ(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.LIZ.LIZ(nestedRipsUI, ripsContext);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final InterfaceC1703370uJo LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LIZJ(Context context, SessionInfo sessionInfo, String uid, String secUid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.LIZ.LIZJ(context, sessionInfo, uid, secUid);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LIZLLL(SessionInfo sessionInfo, List<Message> messageList) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        this.LIZ.LIZLLL(sessionInfo, messageList);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJ(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.LIZ.LJ(nestedRipsUI, ripsContext);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJFF(NestedRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.LIZ.LJFF(nestedRipsUI, ripsContext);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJI(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.LIZ.LJI(nestedRipsUI, ripsContext);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJII(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.LIZ.LJII(nestedRipsUI, ripsContext);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJIIIIZZ(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.LIZ.LJIIIIZZ(nestedRipsUI, ripsContext);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final boolean LJIIIZ(Message message, SessionInfo sessionInfo) {
        return this.LIZ.LJIIIZ(message, sessionInfo);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJIIJ(IdleTipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.LIZ.LJIIJ(nestedRipsUI, ripsContext);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJIIJJI(NestedRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.LIZ.LJIIJJI(nestedRipsUI, ripsContext);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJIIL(IdleTipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.LIZ.LJIIL(nestedRipsUI, ripsContext, displayTiming);
    }

    public C1719990ukc() {
        IChatRoomSingleDelegate iChatRoomSingleDelegateLJIILIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IChatRoomSingleDelegate.class, false);
        if (serviceFromMap != null) {
            iChatRoomSingleDelegateLJIILIIL = (IChatRoomSingleDelegate) serviceFromMap;
        } else {
            iChatRoomSingleDelegateLJIILIIL = ChatRoomSingleDelegate.LJIILIIL();
        }
        this.LIZ = iChatRoomSingleDelegateLJIILIIL;
    }
}
