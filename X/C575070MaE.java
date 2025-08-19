package X;

import android.content.Context;
import android.util.LruCache;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.TopMessageModel;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleAddExposure;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.internal.IGroupService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MaE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C575070MaE implements InterfaceC1709500uTh {
    public final Context LIZ;
    public final Message LIZIZ;
    public final BaseContent LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final Set<Integer> LJI;
    public final Set<Integer> LJII;
    public final SessionInfo LJIIIIZZ;

    @Override // X.InterfaceC1709500uTh
    public boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LIZLLL() {
        return !(this instanceof C575080MaF);
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJI() {
        return !(this instanceof C575090MaG);
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJII() {
        return !(this instanceof C575090MaG);
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIIIZ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJIIJJI() {
        return this instanceof C573830MVu;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJIIL() {
        return !(this instanceof C570260MIb);
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJIILIIL() {
        return this instanceof C0MFT;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJIILJJIL() {
        return true;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIILL() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJIILLIIL() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIIZILJ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIJ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJIJI() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJIJJ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJIJJLI() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJJ() {
        return true;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJJI() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJJIFFI() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean x0() {
        return C574420MYb.LIZ(this);
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJFF() {
        return !this.LJI.contains(Integer.valueOf(this.LIZIZ.getMsgType()));
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJIIJ() {
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        Message message = this.LIZIZ;
        if (message == null) {
            return false;
        }
        if (message.isSelf() && IMMsgBubbleAddExposure.LIZ()) {
            return ChatBubbleHelper.LIZJ(message, true);
        }
        return ChatBubbleHelper.LJ(message);
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LIZIZ() {
        Conversation conversationLJII;
        if (!C575160MaN.LIZIZ(this.LIZIZ.getConversationId()) || (conversationLJII = C1723450uqC.LIZ().LJII(this.LIZIZ.getConversationId())) == null || conversationLJII.isConsultChat() || conversationLJII.isThreadChat() || C1729600v07.LJJIJIIJIL(this.LIZIZ)) {
            return false;
        }
        List<TopMessageModel> topMessageModels = conversationLJII.getTopMessageModels();
        if (topMessageModels != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(topMessageModels, 10));
            Iterator<T> it = topMessageModels.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((TopMessageModel) it.next()).getTopMessageId()));
            }
            if (arrayList.contains(Long.valueOf(this.LIZIZ.getMsgId()))) {
                return false;
            }
        }
        return C1729600v07.LIZIZ(this.LIZIZ);
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJIIIIZZ() {
        if (C575160MaN.LIZIZ(this.LIZIZ.getConversationId())) {
            Message message = this.LIZIZ;
            Intrinsics.checkNotNullParameter(message, "<this>");
            if (C1729600v07.LIZIZ(message)) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
                if (conversationLJII == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cid: ");
                    sb.append(message.getConversationId());
                    sb.append(", conversation is null");
                    IMLog.i(StringBuilderCache.release(sb));
                    return false;
                }
                List<TopMessageModel> topMessageModels = conversationLJII.getTopMessageModels();
                if (topMessageModels == null) {
                    return false;
                }
                Iterator<T> it = topMessageModels.iterator();
                while (it.hasNext()) {
                    if (((TopMessageModel) it.next()).getTopMessageId() == message.getMsgId()) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public boolean LJIL() {
        Conversation conversationLJIJ;
        int value;
        ThreadSessionInfo threadSessionInfo;
        if (this.LJIIIIZZ == null) {
            return false;
        }
        if ((this.LIZIZ.getMsgStatus() != 2 && this.LIZIZ.getMsgStatus() != 5) || this.LJ) {
            return false;
        }
        BaseContent baseContent = this.LIZJ;
        if (baseContent != null && baseContent.getType() == 704) {
            return false;
        }
        BaseContent baseContent2 = this.LIZJ;
        if (baseContent2 != null && baseContent2.getType() == 705) {
            return false;
        }
        String attachedConversationId = null;
        if (this.LJIIIIZZ.isThreadChat()) {
            IGroupService iGroupServiceLIZLLL = C1754270vdu.LIZLLL();
            SessionInfo sessionInfo = this.LJIIIIZZ;
            if ((sessionInfo instanceof ThreadSessionInfo) && (threadSessionInfo = (ThreadSessionInfo) sessionInfo) != null) {
                attachedConversationId = threadSessionInfo.getAttachedConversationId();
            }
            conversationLJIJ = iGroupServiceLIZLLL.LJIJ(attachedConversationId);
        } else {
            if (this.LJIIIIZZ.isGroupChat()) {
                conversationLJIJ = C1754270vdu.LIZLLL().LJIJ(this.LJIIIIZZ.getConversationId());
            }
            return this.LJFF;
        }
        if (conversationLJIJ != null && ConversationExtKt.LJLLILLLL(conversationLJIJ)) {
            Member member = conversationLJIJ.getMember();
            if (member != null) {
                value = member.getRole();
            } else {
                value = GroupRole.ORDINARY.getValue();
            }
            String conversationId = conversationLJIJ.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            int iLIZIZ = C397250Fb6.LIZIZ(conversationId, String.valueOf(this.LIZIZ.getSender()));
            if (!this.LJFF) {
                if (C397250Fb6.LIZJ(value) - C397250Fb6.LIZJ(iLIZIZ) <= 0) {
                    return false;
                }
                if (ConversationExtKt.LLLIIIIL(conversationLJIJ) && !ConversationExtKt.LLILZ(conversationLJIJ)) {
                    return false;
                }
            }
            return true;
        }
        return this.LJFF;
    }

    public C575070MaE(Context context, Message currentMsg, BaseContent baseContent, boolean z) {
        TextContent textContent;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
        this.LIZ = context;
        this.LIZIZ = currentMsg;
        this.LIZJ = baseContent;
        this.LIZLLL = z;
        if (baseContent instanceof TextContent) {
            textContent = (TextContent) baseContent;
        } else {
            textContent = null;
        }
        if (textContent != null && textContent.isDefault()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJ = z2;
        this.LJFF = z;
        this.LJI = SetsKt__SetsKt.setOf((Object[]) new Integer[]{84, 81, 85, 22, 25});
        this.LJII = SetsKt__SetsKt.setOf((Object[]) new Integer[]{91, 92, 104});
        this.LJIIIIZZ = (SessionInfo) InjectionViewModelKt.LIZIZ(context, "sessionInfo");
    }
}
