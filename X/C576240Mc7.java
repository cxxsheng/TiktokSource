package X;

import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgNameOptHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.ALambdaS589S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mc7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576240Mc7 extends AbstractC576280McB {
    public C576190Mc2 i;
    public boolean j;

    @Override // X.AbstractC576280McB
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.AbstractC576280McB
    public final boolean LJI() {
        return false;
    }

    @Override // X.AbstractC576280McB
    public final int LJIIJ() {
        return 0;
    }

    @Override // X.AbstractC576280McB
    public final int LJIILJJIL(boolean z) {
        return 8388611;
    }

    @Override // X.AbstractC576280McB
    public final int LJIJI(boolean z) {
        return 8388611;
    }

    @Override // X.AbstractC576280McB
    public final boolean LIZLLL() {
        return this.j;
    }

    @Override // X.AbstractC576280McB
    public final int LJIIJJI() {
        InterfaceC576230Mc6.LJIIL.getClass();
        return C576220Mc5.LIZIZ;
    }

    @Override // X.AbstractC576280McB
    public final void LJFF() throws Throwable {
        super.LJFF();
        View view = this.d;
        if (view != null) {
            this.i = new C576190Mc2(view, 0);
        }
    }

    public final void LJIJJ() {
        Message currentMsg;
        RefMsgHint refMsgHint;
        boolean z;
        boolean z2;
        String strLIZ;
        C576190Mc2 c576190Mc2;
        String conversationId;
        String conversationId2;
        SessionInfo sessionInfo;
        Message currentMsg2;
        C581270MkE c581270MkEStyleConfigOverlay;
        C580020MiD c580020MiD;
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 == null || (currentMsg = interfaceC576170Mc0.getCurrentMsg()) == null || (refMsgHint = this.g) == null) {
            return;
        }
        InterfaceC576170Mc0 interfaceC576170Mc02 = this.e;
        if (interfaceC576170Mc02 != null && (c581270MkEStyleConfigOverlay = interfaceC576170Mc02.styleConfigOverlay()) != null && (c580020MiD = c581270MkEStyleConfigOverlay.LIZJ) != null && c580020MiD.LIZLLL.invoke(refMsgHint.getRefMsgUid()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        String refMsgUid = refMsgHint.getRefMsgUid();
        if (refMsgUid != null && refMsgUid.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && !currentMsg.isConsultChat().booleanValue()) {
            if (MessageExtKt.LJI(currentMsg)) {
                currentMsg.getConversationId();
                strLIZ = IMUserExtKt.LIZ(C1729700v0H.LJ(refMsgHint), z);
            } else {
                String refMsgUid2 = refMsgHint.getRefMsgUid();
                String refMsgSecUid = refMsgHint.getRefMsgSecUid();
                boolean zLJI = MessageExtKt.LJI(currentMsg);
                InterfaceC576170Mc0 interfaceC576170Mc03 = this.e;
                if (interfaceC576170Mc03 != null && (currentMsg2 = interfaceC576170Mc03.getCurrentMsg()) != null) {
                    conversationId = currentMsg2.getConversationId();
                } else {
                    conversationId = null;
                }
                strLIZ = IMUserExtKt.LIZJ(conversationId, refMsgUid2, refMsgSecUid, z, zLJI, new ALambdaS138S1100000_13(refMsgUid2, this, 16));
                if (strLIZ == null) {
                    Lazy lazy = RefMsgNameOptHelper.LIZ;
                    InterfaceC576170Mc0 interfaceC576170Mc04 = this.e;
                    if (interfaceC576170Mc04 == null || (sessionInfo = interfaceC576170Mc04.getSessionInfo()) == null || (conversationId2 = sessionInfo.getConversationId()) == null) {
                        conversationId2 = currentMsg.getConversationId();
                    }
                    strLIZ = RefMsgNameOptHelper.LIZ(refMsgHint, this, currentMsg, conversationId2, z, new ALambdaS589S0200000_13(currentMsg, this, 7));
                }
            }
        } else {
            String nickname = refMsgHint.getNickname();
            if (nickname == null) {
                strLIZ = "";
            } else {
                strLIZ = IMUserExtKt.LIZ(nickname, z);
            }
        }
        String content = refMsgHint.getContent();
        if (content == null) {
            content = "";
        }
        if (strLIZ.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append((char) 65306);
            sb.append(content);
            content = StringBuilderCache.release(sb);
        }
        InterfaceC576170Mc0 interfaceC576170Mc05 = this.e;
        if (interfaceC576170Mc05 != null && (c576190Mc2 = this.i) != null) {
            c576190Mc2.LIZIZ(MessageCellStyleHelper.LIZ(interfaceC576170Mc05.isMsgSender()), content, interfaceC576170Mc05);
        }
    }

    @Override // X.AbstractC576280McB
    public final void LJIILLIIL(Boolean bool) {
        Message currentMsg;
        if (!IMMsgSupportBubbleExp.LIZIZ()) {
            return;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            C576190Mc2 c576190Mc2 = this.i;
            if (c576190Mc2 != null) {
                c576190Mc2.LIZ();
                return;
            }
            return;
        }
        Message currentMsg2 = null;
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
            InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
            if (interfaceC576170Mc0 != null) {
                currentMsg = interfaceC576170Mc0.getCurrentMsg();
            } else {
                currentMsg = null;
            }
            if (!IMExtensionsKt.isNonNullOrEmpty(ChatBubbleHelper.LJFF(currentMsg))) {
                return;
            }
        }
        LruCache<Long, C1748140vU1> lruCache2 = ChatBubbleHelper.LIZ;
        InterfaceC576170Mc0 interfaceC576170Mc02 = this.e;
        if (interfaceC576170Mc02 != null) {
            currentMsg2 = interfaceC576170Mc02.getCurrentMsg();
        }
        Integer numLJI = ChatBubbleHelper.LJI(currentMsg2);
        if (numLJI == null) {
            return;
        }
        int iIntValue = numLJI.intValue();
        C576190Mc2 c576190Mc22 = this.i;
        if (c576190Mc22 == null) {
            return;
        }
        c576190Mc22.LIZJ(iIntValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C576240Mc7(ViewGroup parentView, int i) {
        super(parentView, i, R.layout.__res_0x7f0d1c69);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.j = true;
    }

    @Override // X.AbstractC576280McB
    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        this.g = refMsgHint;
        LJIJJ();
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null) {
            if (interfaceC576170Mc0.provideTextContentContainer() != null) {
                this.j = false;
            } else {
                this.j = true;
            }
            C576160Mbz.LJFF(interfaceC576170Mc0);
            C576160Mbz.LIZLLL(interfaceC576170Mc0, null);
        }
    }
}
