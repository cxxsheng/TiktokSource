package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.group.GroupChatListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.situation.FastReplySituation;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatPanelApiAdapter;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.model.GreetEmojiList;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ueL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716100ueL extends BaseImComponent implements InterfaceC1725570utc {
    public final GroupSessionInfo g;
    public final GroupChatPanelApiAdapter h;
    public final Conversation i;
    public int j;

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1725570utc
    public final int getPriority() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d6, code lost:
    
        if ((r3 - r1) > (com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupOwnerActiveGuideDaySetting.LIZ() * 86400000)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d8, code lost:
    
        r11.j = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00da, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e3, code lost:
    
        if (com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJI(r11.i) != false) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0173  */
    @Override // X.InterfaceC1725570utc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean yC(X.C09DI r12) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1716100ueL.yC(X.09DI):boolean");
    }

    @Override // X.InterfaceC1725570utc
    public final void Jx0(C09DI params, C09DG callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = this.j;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ChatRoomApiUtil.LIZ(String.valueOf(FastReplySituation.SituationTypeUndefined.ordinal()), new Callback() { // from class: X.0ueN
                        @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                        public final void run(Object obj) {
                            List<Emoji> emojiList;
                            GreetEmojiList greetEmojiList = (GreetEmojiList) obj;
                            if (greetEmojiList != null) {
                                emojiList = greetEmojiList.getEmojiList();
                            } else {
                                emojiList = null;
                            }
                            if (C1748690vUu.LIZIZ(emojiList)) {
                                C1716100ueL c1716100ueL = this.LIZ;
                                Intrinsics.checkNotNull(emojiList);
                                c1716100ueL.LJIJ(emojiList, 100203, 2);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            ChatRoomApiUtil.LIZ(String.valueOf(FastReplySituation.SituationTypeGroupOwnerActiveGuide.ordinal()), new Callback() { // from class: X.0ueP
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    List<Emoji> emojiList;
                    GreetEmojiList greetEmojiList = (GreetEmojiList) obj;
                    if (greetEmojiList != null && (emojiList = greetEmojiList.getEmojiList()) != null && (!emojiList.isEmpty())) {
                        this.LIZ.LJIJ(emojiList, 100202, 1);
                    }
                }
            });
            return;
        }
        ChatRoomApiUtil.LIZIZ(new Callback() { // from class: X.0ueR
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                List<? extends Emoji> list = (List) obj;
                if (list != null && !list.isEmpty()) {
                    this.LIZ.LJIJ(list, 0, 0);
                }
            }
        });
    }

    public C1716100ueL(GroupSessionInfo sessionInfo, GroupChatPanelApiAdapter chatPanelApiAdapter, Conversation conversation) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(chatPanelApiAdapter, "chatPanelApiAdapter");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.g = sessionInfo;
        this.h = chatPanelApiAdapter;
        this.i = conversation;
        this.j = -1;
    }

    public final void LJIJ(List<? extends Emoji> list, int i, int i2) {
        ConversationModelImpl conversationModelImplLIZ;
        Map<String, String> linkedHashMap;
        Map<String, String> ext;
        String str;
        GroupChatListApi groupChatListApi;
        GroupChatListApi groupChatListApi2;
        if (ConversationExtKt.LLILII(this.i)) {
            return;
        }
        SayHelloContent sayHelloContent = new SayHelloContent();
        sayHelloContent.setEmojiList(list);
        sayHelloContent.setType(i);
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(this.i);
        builderLIZ.msgType(1002);
        builderLIZ.content(GsonUtil.LJIIJJI(sayHelloContent));
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(2);
        messageBuild.putLocalCache(-1, Boolean.TRUE);
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    C1754050vdY.LJ().LIZ.storeLong("last_show_online_greet_emoji_time", System.currentTimeMillis());
                    C1754050vdY.LJ().LJJLIL(true);
                    C1754050vdY.LJ().LJZI();
                    GroupChatPanelApiAdapter groupChatPanelApiAdapter = this.h;
                    Intrinsics.checkNotNull(messageBuild);
                    groupChatPanelApiAdapter.getClass();
                    Context context = groupChatPanelApiAdapter.LIZ;
                    if (context != null && (groupChatListApi2 = (GroupChatListApi) RipsDslKt.getRipsService(context, GroupChatListApi.class, RipsScene.ChatRoom)) != null) {
                        groupChatListApi2.setGroupChatGreetEmoji(messageBuild);
                        return;
                    }
                    return;
                }
                return;
            }
            GroupChatPanelApiAdapter groupChatPanelApiAdapter2 = this.h;
            Intrinsics.checkNotNull(messageBuild);
            groupChatPanelApiAdapter2.getClass();
            Context context2 = groupChatPanelApiAdapter2.LIZ;
            if (context2 != null && (groupChatListApi = (GroupChatListApi) RipsDslKt.getRipsService(context2, GroupChatListApi.class, RipsScene.ChatRoom)) != null) {
                groupChatListApi.setGroupChatGreetEmoji(messageBuild);
            }
            if (this.g.getEnterFrom() == 3) {
                ConversationExtKt.LLLFZ(this.i, "a:s_last_remind_group_owner_active", String.valueOf(System.currentTimeMillis()), null);
                String conversationId = this.i.getConversationId();
                if (ConversationExtKt.LJZI(this.i)) {
                    str = "creator_fans";
                } else {
                    str = "fans";
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("conversation_id", conversationId);
                c1849320y7D.LJJIFFI("group_type", str);
                C1866710yZG.LJFF("click_group_owner_active_guide", c1849320y7D.builder());
                return;
            }
            ConversationExtKt.LLLFZ(this.i, "a:s_last_remind_group_owner_active_from_other", String.valueOf(System.currentTimeMillis()), null);
            return;
        }
        Map<String, String> localExt = this.i.getLocalExt();
        if (localExt == null) {
            localExt = new LinkedHashMap<>();
        }
        localExt.put("a:s_awe_greet_msg", ProfileManager.VERSION);
        this.i.setLocalExt(localExt);
        String conversationId2 = this.i.getConversationId();
        if (conversationId2 != null) {
            conversationModelImplLIZ = C1754620veT.LIZ(conversationId2);
            if (conversationModelImplLIZ != null) {
                conversationModelImplLIZ.LJJ(localExt, null);
            }
        } else {
            conversationModelImplLIZ = null;
        }
        ConversationSettingInfo settingInfo = this.i.getSettingInfo();
        if (settingInfo == null || (ext = settingInfo.getExt()) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(ext)) == null || linkedHashMap.isEmpty()) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.put("a:s_awe_greet_msg", ProfileManager.VERSION);
        ConversationSettingInfo settingInfo2 = this.i.getSettingInfo();
        if (settingInfo2 != null) {
            settingInfo2.setExt(linkedHashMap);
        }
        if (conversationModelImplLIZ != null) {
            conversationModelImplLIZ.LJIILLIIL(linkedHashMap, new IRequestListener<Conversation>() { // from class: X.0Jhz
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final /* bridge */ /* synthetic */ void onSuccess(Conversation conversation) {
                }
            });
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LJLJJL(this.i)) {
            return;
        }
        C1736770vBg.LIZ(messageBuild, null, null, null);
    }
}
