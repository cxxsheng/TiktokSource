package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398970Fds {
    public final C1755170vfM LIZ;
    public final InterfaceC398910Fdm<C1755170vfM> LIZIZ;
    public final ConversationModelImpl LIZJ;

    public C398970Fds(C398980Fdt c398980Fdt) {
        FragmentActivity activity = c398980Fdt.LIZ;
        Intrinsics.checkNotNull(activity);
        C1755170vfM c1755170vfM = c398980Fdt.LIZJ;
        c1755170vfM = c1755170vfM == null ? new C1755170vfM() : c1755170vfM;
        this.LIZ = c1755170vfM;
        this.LIZIZ = c398980Fdt.LIZIZ;
        String str = c398980Fdt.LIZLLL;
        str = str == null ? "" : str;
        this.LIZJ = C1754620veT.LIZ(str);
        C396080FYd c396080FYd = new C396080FYd(c1755170vfM, activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        c396080FYd.LIZJ = activity;
        c396080FYd.LIZIZ();
        C1832220xfd c1832220xfdLJIILLIIL = c1755170vfM.LJIILLIIL();
        c1832220xfdLJIILLIIL.LJI("conversation_id", str);
        for (Map.Entry entry : ((LinkedHashMap) c398980Fdt.LJ).entrySet()) {
            c1832220xfdLJIILLIIL.LJI(entry.getKey(), entry.getValue());
        }
        InterfaceC398910Fdm<C1755170vfM> interfaceC398910Fdm = this.LIZIZ;
        if (interfaceC398910Fdm != null) {
            interfaceC398910Fdm.LIZ(this.LIZ);
        }
        this.LIZJ.LJFF(new InterfaceC1710110uUg() { // from class: X.0vfO
            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ int getSortSeq() {
                return 0;
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onAddMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onCreateConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLoadMember2(String str2, List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onPreloadMember(Map map) {
                IConversationObserver.CC.$default$onPreloadMember(this, map);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onRemoveMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
                IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
                IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation, int i) {
                C398970Fds c398970Fds = this.a;
                if (conversation != null) {
                    c398970Fds.LIZ.onUpdateConversation(conversation, i);
                } else {
                    c398970Fds.getClass();
                }
            }
        });
    }
}
