package X;

import X.C20367614g3;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.internal.link.handler.CommandMessageHandler;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationStartIndexUtils;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.UpdateMinIndexMessage;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.14fX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20364414fX implements ITaskRunnable {
    public final /* synthetic */ CommandMessageHandler a;
    public final /* synthetic */ MessageBody b;

    public /* synthetic */ C20364414fX(CommandMessageHandler commandMessageHandler, MessageBody messageBody) {
        this.a = commandMessageHandler;
        this.b = messageBody;
    }

    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
    public final Object LJLJLLL() {
        boolean zUpdateConversationMinIndex;
        boolean z;
        boolean z2;
        final CommandMessageHandler commandMessageHandler = this.a;
        MessageBody messageBody = this.b;
        commandMessageHandler.getClass();
        try {
            commandMessageHandler.logi("handleUpdateMinIndexCmd ");
            final UpdateMinIndexMessage updateMinIndexMessage = (UpdateMinIndexMessage) GsonUtil.getGson().fromJson(messageBody.content, UpdateMinIndexMessage.class);
            if (!updateMinIndexMessage.LIZLLL()) {
                commandMessageHandler.loge("the update minIndex cmd msg is in valid");
            }
            final String strLIZ = updateMinIndexMessage.LIZ();
            long jLIZJ = updateMinIndexMessage.LIZJ();
            zUpdateConversationMinIndex = true;
            if (!commandMessageHandler.imSdkContext.isPigeon()) {
                z = true;
            } else {
                z = false;
            }
            final Conversation conversationH3 = commandMessageHandler.getIMConversationDaoReadDelegate().h3(strLIZ, "Command_deleteConversation", z);
            if (conversationH3 == null) {
                commandMessageHandler.loge("the conversation is null when handle update min index");
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("the minIndex2Update is ");
                sb.append(jLIZJ);
                commandMessageHandler.logi(StringBuilderCache.release(sb));
                conversationH3.setMinIndexWithOutCheck(jLIZJ, "handleUpdateMinIndexCmd");
                commandMessageHandler.getSPUtils().K4(jLIZJ, conversationH3.getConversationId());
                DbExePriority dbExePriority = DbExePriority.NORMAL;
                String str = (String) commandMessageHandler.queryKvDBSync("handleUpdateMinIndexCmd", dbExePriority, "", new ITaskRunnable() { // from class: X.14fB
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        CommandMessageHandler commandMessageHandler2 = commandMessageHandler;
                        return commandMessageHandler2.getIMConversationKvDaoDelegate().get(strLIZ, "a:soft_deleted");
                    }
                });
                if (z && !TextUtils.isEmpty(str)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                final Map<String, String> localExt = conversationH3.getLocalExt();
                try {
                    if (z) {
                        long maxOrderIndex = commandMessageHandler.getIMMsgDaoDelegate().getMaxOrderIndex(strLIZ, jLIZJ);
                        if (maxOrderIndex > 0) {
                            commandMessageHandler.getSPUtils().G4(maxOrderIndex, strLIZ);
                            localExt.put("a:local_visible_min_order_index", String.valueOf(maxOrderIndex));
                        } else {
                            if (commandMessageHandler.getSPUtils().B3(strLIZ) > 0) {
                                commandMessageHandler.getSPUtils().G4(-1L, strLIZ);
                            }
                            localExt.remove("a:local_visible_min_order_index");
                        }
                        conversationH3.setLocalExt(localExt);
                        commandMessageHandler.writeKvDB("handleUpdateMinIndexCmdInner", dbExePriority, new ITaskRunnable() { // from class: X.14eL
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                CommandMessageHandler commandMessageHandler2 = commandMessageHandler;
                                return Boolean.valueOf(commandMessageHandler2.getIMConversationKvDaoDelegate().delete(strLIZ, "a:soft_deleted"));
                            }
                        });
                        zUpdateConversationMinIndex = commandMessageHandler.getIMConversationDaoDelegate().updateConversationMinIndexAndLocalExt(conversationH3);
                    } else {
                        zUpdateConversationMinIndex = commandMessageHandler.getIMConversationDaoDelegate().updateConversationMinIndex(updateMinIndexMessage.LIZ(), jLIZJ, conversationH3.getMinIndexV2());
                    }
                    ((ConversationStartIndexUtils) commandMessageHandler.getInstance(ConversationStartIndexUtils.class)).i3(0L, conversationH3);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateConversationMinIndex  result ");
                    sb2.append(zUpdateConversationMinIndex);
                    commandMessageHandler.logi(StringBuilderCache.release(sb2));
                    if (z2) {
                        commandMessageHandler.getIMPerfMonitor().m3(strLIZ, String.valueOf(commandMessageHandler.getConversationModelMultiInstanceExt().getUidFromConversationId(strLIZ)), zUpdateConversationMinIndex);
                    }
                    if (zUpdateConversationMinIndex) {
                        final int iIntValue = messageBody.message_type.intValue();
                        final boolean z3 = z;
                        commandMessageHandler.getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.1
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ UpdateMinIndexMessage a;
                            public final /* synthetic */ Conversation b;
                            public final /* synthetic */ Map c;
                            public final /* synthetic */ int d;
                            public final /* synthetic */ boolean e;
                            public final /* synthetic */ String f;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Conversation conversation = CommandMessageHandler.this.getConversationListModel().getConversation(updateMinIndexMessage.LIZ());
                                if (conversation == null) {
                                    conversation = conversation;
                                } else {
                                    conversation.setMinIndexWithOutCheck(conversation.getMinIndex(), "handleUpdateMinIndexCmd");
                                    conversation.setMinIndexV2(conversation.getMinIndexV2());
                                    conversation.setLocalExt(map);
                                }
                                CommandMessageHandler.this.getLeakMsgRepairedRangeStore().LLIIZ(conversation.getConversationId(), new ITaskCallback<Boolean>() { // from class: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.1.1
                                    public C00911() {
                                    }

                                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                                    public final void LLIIJI(Boolean bool) {
                                        if (bool.booleanValue()) {
                                            CommandMessageHandler commandMessageHandler2 = CommandMessageHandler.this;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("triggerRepair ");
                                            sb3.append(conversation.getConversationId());
                                            commandMessageHandler2.logi(StringBuilderCache.release(sb3));
                                            CommandMessageHandler.this.getLeakMsgRepairManager().LJ(i, conversation.getConversationId());
                                        }
                                    }
                                });
                                if (z) {
                                    ObserverUtils observerUtils = CommandMessageHandler.this.getObserverUtils();
                                    String str2 = str;
                                    observerUtils.getClass();
                                    if (!TextUtils.isEmpty(str2)) {
                                        observerUtils.j3(str2, new C20367614g3());
                                    }
                                }
                                ConversationListModel conversationListModel = CommandMessageHandler.this.getConversationListModel();
                                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                builder.withConversation(conversation);
                                builder.withOldReason(2);
                                builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                                builder.from("updateConversationMinIndex");
                                conversationListModel.k1(builder.build());
                            }

                            /* renamed from: com.bytedance.im.core.internal.link.handler.CommandMessageHandler$1$1 */
                            public class C00911 implements ITaskCallback<Boolean> {
                                public C00911() {
                                }

                                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                                public final void LLIIJI(Boolean bool) {
                                    if (bool.booleanValue()) {
                                        CommandMessageHandler commandMessageHandler2 = CommandMessageHandler.this;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("triggerRepair ");
                                        sb3.append(conversation.getConversationId());
                                        commandMessageHandler2.logi(StringBuilderCache.release(sb3));
                                        CommandMessageHandler.this.getLeakMsgRepairManager().LJ(i, conversation.getConversationId());
                                    }
                                }
                            }

                            public AnonymousClass1(final UpdateMinIndexMessage updateMinIndexMessage2, final Conversation conversationH32, final Map localExt2, final int iIntValue2, final boolean z32, final String strLIZ2) {
                                updateMinIndexMessage = updateMinIndexMessage2;
                                conversation = conversationH32;
                                map = localExt2;
                                i = iIntValue2;
                                z = z32;
                                str = strLIZ2;
                            }
                        });
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("CommandMessageHandler handleUpdateMinIndexCmd result ");
                    sb3.append(zUpdateConversationMinIndex);
                    commandMessageHandler.logi(StringBuilderCache.release(sb3));
                    if (!zUpdateConversationMinIndex) {
                        if (commandMessageHandler.getIMConversationDaoDelegate().getConversation(strLIZ2) == null) {
                            zUpdateConversationMinIndex = true;
                        } else {
                            zUpdateConversationMinIndex = false;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("CommandMessageHandler handleUpdateMinIndexCmd reprocess result ");
                        sb4.append(zUpdateConversationMinIndex);
                        commandMessageHandler.logi(StringBuilderCache.release(sb4));
                    }
                } catch (JsonSyntaxException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.CommandMessageHandler", "handleUpdateMinIndexCmdInner", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("the json syntax exception is e");
                    sb5.append(e.getMessage());
                    commandMessageHandler.loge(StringBuilderCache.release(sb5));
                    zUpdateConversationMinIndex = false;
                    return Boolean.valueOf(zUpdateConversationMinIndex);
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.CommandMessageHandler", "handleUpdateMinIndexCmdInner", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("the exception is e");
                    sb6.append(e.getMessage());
                    commandMessageHandler.loge(StringBuilderCache.release(sb6));
                    zUpdateConversationMinIndex = false;
                    return Boolean.valueOf(zUpdateConversationMinIndex);
                }
            }
        } catch (JsonSyntaxException e3) {
            e = e3;
        } catch (Exception e4) {
            e = e4;
        }
        return Boolean.valueOf(zUpdateConversationMinIndex);
    }
}
