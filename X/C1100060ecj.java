package X;

import Y.ARunnableS361S0100000_25;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.api.IMMember;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.monitor.TrackInfoHelper;
import com.ss.android.ecom.pigeon.base.utils.PigeonUtils;
import com.ss.android.ecom.pigeon.base.utils.ThreadUtilsKt;
import com.ss.android.ecom.pigeon.conv.channel.IScopedPigeonMessageObserver;
import com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelGroup;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.conv.model.impl.PigeonGroupConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReadInfoUpdateListener;
import com.ss.android.ecom.pigeon.message.datasource.MessageDataSourceConfig;
import com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import com.ss.android.ecom.pigeon.message.model.impl.PigeonGroupMessage;
import com.ss.android.ecom.pigeon.user.dto.PigeonMember;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;

/* renamed from: X.0ecj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100060ecj extends AbsMessageDataSource<PigeonGroupConversation, PigeonGroupMessage> {
    public final C1100050eci LJIIL;

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource, com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void release() {
        this.LIZIZ.removeGlobal(this.LJIIL);
        super.release();
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    /* renamed from: LJIILLIIL, reason: merged with bridge method [inline-methods] */
    public final PigeonGroupConversation getCurrentConversation() {
        PigeonGroupConversation pigeonGroupConversation;
        IMProxyConversation conversation = LIZLLL().getConversation();
        if (conversation == null || (pigeonGroupConversation = (PigeonGroupConversation) this.LIZ.mapConversation(conversation)) == null) {
            return (PigeonGroupConversation) this.LIZ.mapConversation(LIZJ());
        }
        return pigeonGroupConversation;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final IMessageModel LIZ() {
        IMProxyMessage iMProxyMessageBuild = this.LIZIZ.createMsgBuilder().conversation(LIZJ()).msgType(1000).content("").build();
        PigeonGroupConversation pigeonGroupConversationLJFF = LJFF();
        if (pigeonGroupConversationLJFF != null) {
            String originExtValue = pigeonGroupConversationLJFF.getOriginExtValue("is_one_to_one");
            String originExtValue2 = pigeonGroupConversationLJFF.getOriginExtValue("group_chat_idempotent_id");
            PigeonGroupMessage pigeonGroupMessage = (PigeonGroupMessage) this.LIZ.mapMessage(iMProxyMessageBuild);
            pigeonGroupMessage.LJ(pigeonGroupConversationLJFF.getBizConversationId());
            pigeonGroupMessage.setPigeonBizType(pigeonGroupConversationLJFF.getPigeonBizType());
            pigeonGroupMessage.setOriginExtValue("group_chat_idempotent_id", originExtValue2);
            if (originExtValue.length() > 0) {
                pigeonGroupMessage.setOriginExtValue("is_one_to_one", originExtValue);
            }
            return pigeonGroupMessage;
        }
        return null;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final void LJIILIIL(List<PigeonGroupMessage> messageList) {
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver = this.LJI;
        if (iScopedPigeonMessageObserver != 0) {
            iScopedPigeonMessageObserver.onLoadHistoryMessage(messageList, true);
        }
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource, com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void start(MessageDataSourceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ.registerGlobal(this.LJIIL);
        LIZLLL().setUpMsgReadStatus(true);
        super.start(config);
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final void LJIIL(IConversationModel iConversationModel, final List members) {
        Long longOrNull;
        String conversationIdIMCloud;
        final PigeonGroupConversation conversation = (PigeonGroupConversation) iConversationModel;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(members, "members");
        String uid = this.LIZ.getUid();
        if (uid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
            final long jLongValue = longOrNull.longValue();
            String conversationIdIMCloud2 = conversation.getConversationIdIMCloud();
            PigeonGroupConversation currentConversation = getCurrentConversation();
            if (currentConversation != null) {
                conversationIdIMCloud = currentConversation.getConversationIdIMCloud();
            } else {
                conversationIdIMCloud = null;
            }
            if (Intrinsics.areEqual(conversationIdIMCloud2, conversationIdIMCloud)) {
                ThreadUtilsKt.runOnUIThread$default(new Runnable() { // from class: X.0edP
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        C1100060ecj this$0 = this.a;
                        PigeonGroupConversation conversation2 = conversation;
                        List<IMMember> members2 = members;
                        long j = jLongValue;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(conversation2, "$conversation");
                        Intrinsics.checkNotNullParameter(members2, "$members");
                        IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver = this$0.LJI;
                        if (iScopedPigeonMessageObserver != 0) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(members2, 10));
                            for (IMMember iMMember : members2) {
                                long uid2 = iMMember.getUid();
                                String alias = iMMember.getAlias();
                                int roleId = iMMember.getRoleId();
                                String bizRole = iMMember.getBizRole();
                                String groupSymbol = iMMember.getGroupSymbol();
                                int conversationType = iMMember.getConversationType();
                                String conversationId = iMMember.getConversationId();
                                if (j == iMMember.getUid()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                arrayList.add(new PigeonMember(alias, bizRole, roleId, uid2, groupSymbol, conversationType, z, conversationId));
                            }
                            iScopedPigeonMessageObserver.onAddMembers(conversation2, arrayList);
                        }
                    }
                }, false, 2, null);
            }
        }
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final void LJIILJJIL(IMessageModel iMessageModel, final C1100090ecm callback) throws JSONException {
        final boolean z;
        final PigeonGroupMessage msg = (PigeonGroupMessage) iMessageModel;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            IMProxyMessage iMProxyMessage = msg.LIZIZ;
            try {
                iMProxyMessage.setContent(msg.getContent());
                PigeonGroupConversation pigeonGroupConversationLJFF = LJFF();
                if (pigeonGroupConversationLJFF != null) {
                    LJIILL(msg, iMProxyMessage, pigeonGroupConversationLJFF);
                    if (Unit.INSTANCE != null) {
                        if (msg.getRiskControlledContent().length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        TrackInfoHelper.INSTANCE.getClass();
                        TrackInfoHelper.LIZJ(iMProxyMessage);
                        TrackInfoHelper.LIZ(iMProxyMessage, this.LIZ);
                        this.LIZIZ.sendMessage(iMProxyMessage, new IMProxyCallback<IMProxyMessage>() { // from class: X.0ecQ
                            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
                            public final void onFailure(IMProxyError error) {
                                Intrinsics.checkNotNullParameter(error, "error");
                                PigeonError.Companion.getClass();
                                final PigeonError pigeonErrorLIZJ = PigeonError.Companion.LIZJ(error);
                                this.LIZ.getClass();
                                String strLJI = AbsMessageDataSource.LJI(error);
                                if (strLJI.length() > 0) {
                                    msg.setLocalExtValue("p:local_notice_text", strLJI);
                                    IMessageModel iMessageModel2 = msg;
                                    final IOperationCallback<PigeonGroupMessage> iOperationCallback = callback;
                                    iMessageModel2.saveLocalExt(new IOperationCallback<IMessageModel>() { // from class: X.0ecK
                                        @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                                        public final void onFail(PigeonError saveError) {
                                            Intrinsics.checkNotNullParameter(saveError, "saveError");
                                            iOperationCallback.onFail(pigeonErrorLIZJ);
                                        }

                                        @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                                        public final void onSuccess(IMessageModel data) {
                                            Intrinsics.checkNotNullParameter(data, "data");
                                            iOperationCallback.onFail(pigeonErrorLIZJ);
                                        }
                                    });
                                    return;
                                }
                                callback.onFail(pigeonErrorLIZJ);
                            }

                            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
                            public final void onSuccess(IMProxyMessage iMProxyMessage2) {
                                IMProxyMessage result = iMProxyMessage2;
                                Intrinsics.checkNotNullParameter(result, "result");
                                final PigeonGroupMessage pigeonGroupMessage = (PigeonGroupMessage) this.LIZ.LIZ.mapMessage(result);
                                if (z) {
                                    pigeonGroupMessage.setLocalExtValue("p:local_notice_text", "");
                                    final IOperationCallback<PigeonGroupMessage> iOperationCallback = callback;
                                    pigeonGroupMessage.saveLocalExt(new IOperationCallback<IMessageModel>() { // from class: X.0ecL
                                        @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                                        public final void onFail(PigeonError error) {
                                            Intrinsics.checkNotNullParameter(error, "error");
                                            iOperationCallback.onSuccess(pigeonGroupMessage);
                                        }

                                        @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                                        public final void onSuccess(IMessageModel data) {
                                            Intrinsics.checkNotNullParameter(data, "data");
                                            iOperationCallback.onSuccess(pigeonGroupMessage);
                                        }
                                    });
                                    return;
                                }
                                callback.onSuccess(pigeonGroupMessage);
                            }
                        });
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.mes.dat3.im.GroupMessageDataSource", "realSendMessage", "java/lang/Exception", ProfileManager.VERSION);
                PigeonError.Companion.getClass();
                callback.onFail(PigeonError.Companion.LIZIZ(e));
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.eco.pig.mes.dat3.im.GroupMessageDataSource", "realSendMessage", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fail to cast conversation ");
            sb.append(msg);
            PigeonLogger.ee("MessageServiceImpl#sendMessageInternal", StringBuilderCache.release(sb), e2);
            callback.onFail(PigeonError.Companion.createFromErrorMsg$default(PigeonError.Companion, 10501, "消息实现转化错误", null, 4, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0eci] */
    public C1100060ecj(PigeonChannelGroup pigeonChannelMsg, IMProxyClient proxyClient, final IMProxyConversation imProxyConversation) {
        super(pigeonChannelMsg, proxyClient, imProxyConversation);
        Intrinsics.checkNotNullParameter(pigeonChannelMsg, "pigeonChannelMsg");
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(imProxyConversation, "imProxyConversation");
        this.LJIIL = new IMProxyReadInfoUpdateListener() { // from class: X.0eci
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReadInfoUpdateListener
            public final void onQueryRadInfo() {
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReadInfoUpdateListener
            public final void onConReadInfoUpdate(List<String> cid) {
                Intrinsics.checkNotNullParameter(cid, "cid");
                if (cid.contains(imProxyConversation.getConversationId())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("need update read status with conversationId ");
                    sb.append(imProxyConversation.getConversationId());
                    PigeonLogger.ii("GroupMessageDataSource#readInfoListener", StringBuilderCache.release(sb));
                    ThreadUtilsKt.runOnUIThread$default(new ARunnableS361S0100000_25(this, 13), false, 2, null);
                }
            }
        };
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void recallMessage(IMessageModel iMessageModel, String pigeonCommerceEntityId, IOperationCallback callback) {
        PigeonGroupMessage msg = (PigeonGroupMessage) iMessageModel;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(pigeonCommerceEntityId, "pigeonCommerceEntityId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        PigeonGroupConversation pigeonGroupConversationLJFF = LJFF();
        if (pigeonGroupConversationLJFF == null) {
            callback.onFail(PigeonError.Companion.createFromErrorMsg$default(PigeonError.Companion, 10501, "conversation is null", null, 4, null));
        } else {
            this.LIZ.getPaasInternalContext().LIZJ.LIZIZ().LJII(msg.getPigeonBizType(), String.valueOf(msg.getServerMessageId()), pigeonGroupConversationLJFF.getBizConversationId(), pigeonCommerceEntityId, pigeonCommerceEntityId, callback);
        }
    }

    public final void LJIILL(PigeonGroupMessage pigeonGroupMessage, IMProxyMessage iMProxyMessage, PigeonGroupConversation pigeonGroupConversation) {
        PigeonUtils pigeonUtils = PigeonUtils.INSTANCE;
        String clientMsgId = pigeonGroupMessage.getClientMsgId();
        pigeonUtils.getClass();
        HashMap map = (HashMap) PigeonUtils.LIZ(0L, clientMsgId);
        map.put("type", pigeonGroupMessage.getPigeonMsgType());
        for (Map.Entry entry : map.entrySet()) {
            if (!iMProxyMessage.getExt().containsKey(entry.getKey())) {
                iMProxyMessage.addExt((String) entry.getKey(), (String) entry.getValue());
            }
        }
        pigeonGroupMessage.LJI();
        iMProxyMessage.addExt("PIGEON_BIZ_TYPE", pigeonGroupMessage.getPigeonBizType());
        iMProxyMessage.addExt("biz_conversation_id", pigeonGroupConversation.getBizConversationId());
        iMProxyMessage.addLocalExt("local_ext_source", "merchant_app");
        String str = this.LIZ.getPigeonOptions().LJJII;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        iMProxyMessage.addExt("channel", str);
        String str3 = this.LIZ.getPigeonOptions().LJJIFFI;
        if (str3 == null) {
            str3 = "";
        }
        iMProxyMessage.addExt("uaid", str3);
        String str4 = this.LIZ.getPigeonOptions().LJJI;
        if (str4 != null) {
            str2 = str4;
        }
        iMProxyMessage.addExt("user_agent", str2);
    }
}
