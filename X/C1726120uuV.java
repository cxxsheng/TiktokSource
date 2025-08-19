package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatPanelApiAdapter;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupAVCallServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImBindGroupPanelSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.aweme.im.sdk.chat.banner.IMGroupVoipRoomInfoManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0uuV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726120uuV implements InterfaceC1722600uop, InterfaceC1726140uuX {
    public final LifecycleOwner LIZ;
    public final GroupChatPanelApiAdapter LIZIZ;
    public final IMGroupVoipRoomInfoManager LIZJ;

    @Override // X.InterfaceC1726140uuX
    public final void LJFF() {
    }

    @Override // X.InterfaceC1722600uop
    public final void LIZLLL() {
        IMGroupVoipRoomInfoManager iMGroupVoipRoomInfoManager = this.LIZJ;
        if (iMGroupVoipRoomInfoManager != null) {
            iMGroupVoipRoomInfoManager.LIZ(iMGroupVoipRoomInfoManager.LIZLLL, false);
        }
    }

    @Override // X.InterfaceC1722600uop
    public final void LIZ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        final IMGroupVoipRoomInfoManager iMGroupVoipRoomInfoManager = this.LIZJ;
        if (iMGroupVoipRoomInfoManager != null) {
            IMLog.LIZIZ("IMGroupVoipRoomInfoManager", "registerConversation hasRegisteredConversation");
            if (!iMGroupVoipRoomInfoManager.LJ && Intrinsics.areEqual(conversationId, iMGroupVoipRoomInfoManager.LIZ)) {
                iMGroupVoipRoomInfoManager.LJ = true;
                ConversationModelImpl conversationModelImpl = iMGroupVoipRoomInfoManager.LIZIZ;
                if (conversationModelImpl != null) {
                    conversationModelImpl.LJFF(new InterfaceC1710110uUg() { // from class: X.0uuW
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
                        public final /* synthetic */ void onLoadMember2(String str, List list) {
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
                            String str;
                            Intrinsics.checkNotNullParameter(conversation, "conversation");
                            if (conversation.isMember() && !C1838840xqJ.LIZIZ.LIZJ().LJII(conversation)) {
                                ConversationCoreInfo coreInfo = conversation.getCoreInfo();
                                Long longOrNull = null;
                                if (coreInfo != null && (str = coreInfo.getExt().get("a:voip_room_id")) != null) {
                                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onUpdateConversation roomIdUpdate mostRecentRoomId: ");
                                sb.append(iMGroupVoipRoomInfoManager.LIZLLL);
                                sb.append(", roomId: ");
                                sb.append(longOrNull);
                                IMLog.LIZIZ("IMGroupVoipRoomInfoManager", StringBuilderCache.release(sb));
                                if (longOrNull == null) {
                                    iMGroupVoipRoomInfoManager.LIZIZ();
                                    return;
                                }
                                Long l = iMGroupVoipRoomInfoManager.LIZLLL;
                                if (l != null && Intrinsics.areEqual(longOrNull, l)) {
                                    return;
                                }
                                iMGroupVoipRoomInfoManager.LIZ(longOrNull, !Intrinsics.areEqual(longOrNull, r1.LIZLLL));
                                iMGroupVoipRoomInfoManager.LIZLLL = longOrNull;
                                return;
                            }
                            iMGroupVoipRoomInfoManager.LIZIZ();
                        }
                    });
                }
            }
        }
    }

    @Override // X.InterfaceC1722600uop
    public final void LIZIZ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        IMGroupVoipRoomInfoManager iMGroupVoipRoomInfoManager = this.LIZJ;
        if (iMGroupVoipRoomInfoManager != null) {
            IMLog.LIZIZ("IMGroupVoipRoomInfoManager", "unRegisterConversation hasRegisteredConversation");
            if (Intrinsics.areEqual(conversationId, iMGroupVoipRoomInfoManager.LIZ) && iMGroupVoipRoomInfoManager.LJ) {
                iMGroupVoipRoomInfoManager.LIZIZ();
                iMGroupVoipRoomInfoManager.LIZJ = null;
                ConversationModelImpl conversationModelImpl = iMGroupVoipRoomInfoManager.LIZIZ;
                if (conversationModelImpl != null) {
                    conversationModelImpl.LJIIL();
                }
                iMGroupVoipRoomInfoManager.LJ = false;
            }
        }
    }

    @Override // X.InterfaceC1726140uuX
    public final void LIZJ(List imUidList, List secUidList) {
        Intrinsics.checkNotNullParameter(imUidList, "imUidList");
        Intrinsics.checkNotNullParameter(secUidList, "secUidList");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0ujZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GroupAVCallServiceLogic groupAVCallServiceLogicInvoke;
                GroupChatPanelApiAdapter groupChatPanelApiAdapter = this.a.LIZIZ;
                if (groupChatPanelApiAdapter != null) {
                    if (((Boolean) ImBindGroupPanelSetting.LIZ.getValue()).booleanValue()) {
                        Function0<GroupAVCallServiceLogic> function0 = groupChatPanelApiAdapter.LJ;
                        if (function0 != null && (groupAVCallServiceLogicInvoke = function0.invoke()) != null) {
                            groupAVCallServiceLogicInvoke.LJIILLIIL();
                            return;
                        }
                        return;
                    }
                    GroupAVCallServiceLogic groupAVCallServiceLogic = groupChatPanelApiAdapter.LIZLLL;
                    if (groupAVCallServiceLogic == null) {
                        return;
                    }
                    groupAVCallServiceLogic.LJIILLIIL();
                }
            }
        });
    }

    public C1726120uuV(String conversationId, FragmentActivity activity, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = null;
        if (ImEnterChatFragmentExp.LIZIZ()) {
            new C558890LpE(activity, lifecycleOwner);
        } else {
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            new C558890LpE(activity, activity);
        }
        IMGroupVoipRoomInfoManager iMGroupVoipRoomInfoManager = new IMGroupVoipRoomInfoManager(conversationId);
        this.LIZJ = iMGroupVoipRoomInfoManager;
        iMGroupVoipRoomInfoManager.LIZJ = this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005f, code lost:
    
        if (r2.LJIIIZ(r0) == true) goto L16;
     */
    @Override // X.InterfaceC1722600uop
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.String r16, java.lang.String r17, boolean r18) throws android.content.res.Resources.NotFoundException {
        /*
            r15 = this;
            java.lang.String r0 = "enterFrom"
            r10 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "clickFrom"
            r11 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.banner.IMGroupVoipRoomInfoManager r4 = r15.LIZJ
            if (r4 == 0) goto Lb3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onJoinCall mostRecentRoomId: "
            r1.append(r0)
            java.lang.Long r0 = r4.LIZLLL
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "IMGroupVoipRoomInfoManager"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZIZ(r0, r1)
            java.lang.Long r0 = r4.LIZLLL
            if (r0 == 0) goto Lb3
            long r7 = r0.longValue()
            int r1 = r4.LJI
            int r0 = r4.LJII
            r5 = 1
            int r0 = r0 - r5
            r3 = 0
            if (r1 <= r0) goto L61
            java.lang.String r0 = r4.LIZ
            long r0 = java.lang.Long.parseLong(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r6 = 0
            if (r0 == 0) goto Lb4
            long r0 = r0.longValue()
            com.ss.android.ugc.aweme.im.internal.IAccessService r2 = X.C1754270vdu.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r2 = r2.getProxy()
            if (r2 == 0) goto Lb4
            com.ss.android.ugc.aweme.im.service.IIMXRtcProxy r2 = r2.getXrtcProxy()
            if (r2 == 0) goto Lb4
            boolean r0 = r2.LJIIIZ(r0)
            if (r0 != r5) goto Lb4
        L61:
            com.bd.im.model.xr.XrMobParams r9 = new com.bd.im.model.xr.XrMobParams
            com.bd.im.model.xr.XrMobEnterFrom r0 = com.bd.im.model.xr.XrMobEnterFrom.CHAT
            java.lang.String r1 = r0.getValue()
            com.bd.im.model.xr.XrMobEnterMethod r0 = com.bd.im.model.xr.XrMobEnterMethod.JOIN_BANNER
            java.lang.String r0 = r0.getValue()
            r9.<init>(r1, r0, r3, r3)
            r0 = 71
            kotlin.jvm.internal.AFLambdaS417S0000000_4 r14 = kotlin.jvm.internal.AFLambdaS417S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS417S0000000_4 r14 = (kotlin.jvm.internal.AFLambdaS417S0000000_4) r14
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "joinChatCallMulti: callId: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", enterFrom: "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "RtcChatCallHelper"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0, r1)
            com.ss.android.ugc.aweme.im.internal.IAccessService r0 = X.C1754270vdu.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getProxy()
            if (r0 == 0) goto Lb3
            com.ss.android.ugc.aweme.im.service.IIMXRtcProxy r5 = r0.getXrtcProxy()
            if (r5 == 0) goto Lb3
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r6 = r0.getApplicationContext()
            r12 = 0
            r13 = r18
            r5.LJJJJLI(r6, r7, r9, r10, r11, r12, r13, r14)
        Lb3:
            return
        Lb4:
            android.app.Activity r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            android.content.res.Resources r2 = r0.getResources()
            if (r2 == 0) goto Lcf
            java.lang.Object[] r1 = new java.lang.Object[r5]
            int r0 = r4.LJII
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1[r6] = r0
            r0 = 2131868304(0x7f11ba90, float:1.9370675E38)
            java.lang.String r3 = r2.getString(r0, r1)
        Lcf:
            android.app.Activity r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r0, r3)
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1726120uuV.LJ(java.lang.String, java.lang.String, boolean):void");
    }
}
