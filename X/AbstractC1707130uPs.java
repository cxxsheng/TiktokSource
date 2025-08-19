package X;

import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0uPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1707130uPs {
    public final InterfaceC1702430uII LIZ;
    public Message LIZIZ;
    public Conversation LIZJ;
    public final String LIZLLL;
    public C1707170uPw LJ;
    public boolean LJFF;
    public final ListLogicApi LJI;
    public final ListApi LJII;
    public final GroupMemberServiceLogic LJIIIIZZ;
    public final SessionInfo LJIIIZ;
    public boolean LJIIJ;

    public abstract C0UVH LIZ();

    public abstract void LIZIZ();

    public abstract void LIZJ();

    public abstract boolean LIZLLL(String str);

    public abstract boolean LJ(String str);

    public abstract void LJFF(Message message, RunnableC1707150uPu runnableC1707150uPu);

    public void LJII() {
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public AbstractC1707130uPs(Context context, InterfaceC1702430uII likePresenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(likePresenter, "likePresenter");
        this.LIZ = likePresenter;
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        this.LIZLLL = strLIZ;
        RipsScene ripsScene = RipsScene.ChatRoom;
        ListLogicApi listLogicApi = (ListLogicApi) RipsDslKt.getRipsService(context, ListLogicApi.class, ripsScene);
        this.LJI = listLogicApi;
        this.LJII = (ListApi) RipsDslKt.getRipsService(context, ListApi.class, ripsScene);
        this.LJIIIIZZ = (GroupMemberServiceLogic) RipsDslKt.getRipsService(context, GroupMemberServiceLogic.class, ripsScene);
        this.LJIIIZ = (SessionInfo) RipsDslKt.getRipsValue(context, SessionInfo.class, null, ripsScene);
        InterfaceC1714660uc1 interfaceC1714660uc1 = new InterfaceC1714660uc1() { // from class: X.0uPt
            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onDelMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoadOlderMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onRecallMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String from) {
                Intrinsics.checkNotNullParameter(from, "from");
            }

            @Override // X.InterfaceC1714660uc1
            public final void onUpdateMessage(List<Message> list) {
                String uuid;
                Integer numValueOf;
                Object next;
                Map<String, List<LocalPropertyItem>> propertyItemListMap;
                AbstractC1707130uPs abstractC1707130uPs;
                ListLogicApi listLogicApi2;
                String uuid2;
                Message message = this.a.LIZIZ;
                if (message != null && (uuid = message.getUuid()) != null && list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        numValueOf = null;
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((Message) next).getUuid(), uuid)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Message message2 = (Message) next;
                    if (message2 != null && (propertyItemListMap = message2.getPropertyItemListMap()) != null && !propertyItemListMap.isEmpty() && (listLogicApi2 = (abstractC1707130uPs = this.a).LJI) != null) {
                        Message value = listLogicApi2.getLastMessageLiveData().getValue();
                        if (value != null) {
                            uuid2 = value.getUuid();
                        } else {
                            uuid2 = null;
                        }
                        if (Intrinsics.areEqual(uuid2, message2.getUuid())) {
                            ListApi listApi = abstractC1707130uPs.LJII;
                            if (listApi != null) {
                                numValueOf = Integer.valueOf(listApi.findLastVisibleItemPositionInScreen());
                            }
                            int iSwitchPositionInAdapter = listLogicApi2.switchPositionInAdapter(listLogicApi2.getMessagePositionInAdapter(message2));
                            if (numValueOf != null && iSwitchPositionInAdapter == numValueOf.intValue() && abstractC1707130uPs.LJIIJ) {
                                abstractC1707130uPs.LJIIJ = false;
                                listLogicApi2.scrollToBottom("hades-update", true, null, -1);
                            }
                        }
                    }
                }
            }
        };
        if (listLogicApi != null) {
            listLogicApi.registerMessageListener(interfaceC1714660uc1, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0uPu] */
    public final int LJI(Message message, final BaseContent baseContent, final boolean z) {
        this.LIZIZ = message;
        this.LIZJ = C1754270vdu.LIZLLL().LJIJ(message.getConversationId());
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        LJFF(message, new Runnable() { // from class: X.0uPu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                booleanRef.element = true;
                C0UVH c0uvhLIZ = this.LIZ();
                AbstractC1707130uPs abstractC1707130uPs = this;
                abstractC1707130uPs.LIZ.refreshUI(c0uvhLIZ, abstractC1707130uPs.LJFF, z, baseContent);
                intRef.element = c0uvhLIZ.LIZLLL;
            }
        });
        if (!booleanRef.element) {
            C0UVH c0uvhLIZ = LIZ();
            this.LIZ.refreshUI(c0uvhLIZ, this.LJFF, z, baseContent);
            intRef.element = c0uvhLIZ.LIZLLL;
        }
        return intRef.element;
    }
}
