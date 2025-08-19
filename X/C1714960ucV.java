package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ucV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1714960ucV implements InterfaceC1747350vSk {
    public final /* synthetic */ ChatListLogic LIZ;

    public C1714960ucV(ChatListLogic chatListLogic) {
        this.LIZ = chatListLogic;
    }

    @Override // X.InterfaceC1747350vSk
    public final void LIZIZ(InterfaceC1702760uIp interfaceC1702760uIp) {
        this.LIZ.setOnInserMessageAllSceneBeforeNotify(interfaceC1702760uIp);
    }

    @Override // X.InterfaceC1747350vSk
    public final void LIZ(List list, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ.refresh(list, 1, from);
    }
}
