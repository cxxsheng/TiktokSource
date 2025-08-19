package X;

import Y.ARunnableS361S0100000_25;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant;
import com.ss.android.ecom.pigeon.base.monitor.TrackInfoHelper;
import com.ss.android.ecom.pigeon.base.utils.PigeonUtils;
import com.ss.android.ecom.pigeon.base.utils.ThreadUtilsKt;
import com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelBC;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;

/* renamed from: X.0ece, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1100010ece<CONV_TYPE extends IConversationBCModel, MSG_TYPE extends IMessageBCModel> extends AbstractC1100070eck<CONV_TYPE, MSG_TYPE> implements InterfaceC637040Orz {
    public final PigeonChannelBC<CONV_TYPE, MSG_TYPE> LJIIL;

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    /* renamed from: LJIILLIIL, reason: merged with bridge method [inline-methods] */
    public PigeonChannelBC<CONV_TYPE, MSG_TYPE> LJ() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    /* renamed from: LJIILL, reason: merged with bridge method [inline-methods] */
    public final CONV_TYPE getCurrentConversation() {
        CONV_TYPE conv_type;
        IMProxyConversation conversation = LIZLLL().getConversation();
        if (conversation == null || (conv_type = (CONV_TYPE) LJ().mapConversation(conversation)) == null) {
            return (CONV_TYPE) LJ().mapConversation(LIZJ());
        }
        return conv_type;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final void LJIILJJIL(IMessageModel iMessageModel, final C1100090ecm callback) throws JSONException {
        Object next;
        final boolean z;
        long jLongValue;
        final IMessageBCModel msg = (IMessageBCModel) iMessageModel;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CONV_TYPE conv_typeLJFF = LJFF();
        if (conv_typeLJFF != null) {
            IMProxyMessage internalModel = msg.getInternalModel();
            Iterator<T> it = conv_typeLJFF.getOtherParticipants().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (!Intrinsics.areEqual(((IMParticipant) next).getUid(), LJ().getUid())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IMParticipant iMParticipant = (IMParticipant) next;
            if (iMParticipant == null) {
                callback.onFail(PigeonError.Companion.createFromErrorMsg$default(PigeonError.Companion, 10500, "参与者不存在", null, 4, null));
                return;
            }
            try {
                internalModel.setContent(msg.getContent());
                if (msg.getRiskControlledContent().length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                PigeonUtils pigeonUtils = PigeonUtils.INSTANCE;
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(iMParticipant.getUid());
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                String clientMsgId = msg.getClientMsgId();
                pigeonUtils.getClass();
                HashMap map = (HashMap) PigeonUtils.LIZ(jLongValue, clientMsgId);
                map.put("type", msg.getPigeonMsgType());
                for (Map.Entry entry : map.entrySet()) {
                    if (!internalModel.getExt().containsKey(entry.getKey())) {
                        internalModel.addExt((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                msg.LJI();
                msg.LJII(msg.LIZJ());
                internalModel.addExt("shop_id", conv_typeLJFF.getPigeonShopId());
                internalModel.addExt("PIGEON_BIZ_TYPE", msg.getPigeonBizType());
                internalModel.addExt("biz_conversation_id", conv_typeLJFF.getBizConversationId());
                Map<String, String> ext = internalModel.getExt();
                if (ext == null || !ext.containsKey("sender_role")) {
                    if (LJ().isForCMode()) {
                        internalModel.getExt().put("sender_role", ProfileManager.VERSION);
                    } else {
                        internalModel.getExt().put("sender_role", "2");
                    }
                }
                internalModel.addLocalExt("local_ext_source", "merchant_app");
                String str = LJ().getPigeonOptions().LJJII;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                internalModel.addExt("channel", str);
                String str3 = LJ().getPigeonOptions().LJJIFFI;
                if (str3 == null) {
                    str3 = "";
                }
                internalModel.addExt("uaid", str3);
                String str4 = LJ().getPigeonOptions().LJJI;
                if (str4 != null) {
                    str2 = str4;
                }
                internalModel.addExt("user_agent", str2);
                TrackInfoHelper.INSTANCE.getClass();
                TrackInfoHelper.LIZJ(internalModel);
                TrackInfoHelper.LIZ(internalModel, LJ());
                this.LIZIZ.sendMessage(internalModel, new IMProxyCallback<IMProxyMessage>() { // from class: X.0ecP
                    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
                    public final void onFailure(IMProxyError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        PigeonError.Companion.getClass();
                        final PigeonError pigeonErrorLIZJ = PigeonError.Companion.LIZJ(error);
                        this.LIZ.getClass();
                        String strLJI = AbsMessageDataSource.LJI(error);
                        if (strLJI.length() > 0) {
                            msg.setLocalExtValue("p:local_notice_text", strLJI);
                            IMessageBCModel iMessageBCModel = msg;
                            final IOperationCallback<IMessageBCModel> iOperationCallback = callback;
                            iMessageBCModel.saveLocalExt(new IOperationCallback<IMessageModel>() { // from class: X.0ecJ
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
                    public final void onSuccess(IMProxyMessage iMProxyMessage) {
                        IMProxyMessage result = iMProxyMessage;
                        Intrinsics.checkNotNullParameter(result, "result");
                        final IMessageBCModel iMessageBCModelMapMessage = this.LIZ.LJ().mapMessage(result);
                        if (z) {
                            iMessageBCModelMapMessage.setLocalExtValue("p:local_notice_text", "");
                            final IOperationCallback<IMessageBCModel> iOperationCallback = callback;
                            iMessageBCModelMapMessage.saveLocalExt(new IOperationCallback<IMessageModel>() { // from class: X.0ecN
                                @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                                public final void onFail(PigeonError error) {
                                    Intrinsics.checkNotNullParameter(error, "error");
                                    iOperationCallback.onSuccess(iMessageBCModelMapMessage);
                                }

                                @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                                public final void onSuccess(IMessageModel data) {
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    iOperationCallback.onSuccess(iMessageBCModelMapMessage);
                                }
                            });
                            return;
                        }
                        callback.onSuccess(iMessageBCModelMapMessage);
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.mes.dat3.im.MessageDataSourceSingle", "sendMessageInternal", "java/lang/Exception", ProfileManager.VERSION);
                PigeonError.Companion.getClass();
                callback.onFail(PigeonError.Companion.LIZIZ(e));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1100010ece(PigeonChannelBC<CONV_TYPE, MSG_TYPE> pigeonChannel, IMProxyClient proxyClient, IMProxyConversation imProxyConversation) {
        super(pigeonChannel, proxyClient, imProxyConversation);
        Intrinsics.checkNotNullParameter(pigeonChannel, "pigeonChannel");
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(imProxyConversation, "imProxyConversation");
        this.LJIIL = pigeonChannel;
    }

    @Override // X.InterfaceC637040Orz
    public final void LIZIZ(long j, String str, String pigeonBizType) {
        String bizConversationId;
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        if (!Intrinsics.areEqual(str, LIZJ().getConversationId())) {
            CONV_TYPE conv_typeLJFF = LJFF();
            if (conv_typeLJFF != null) {
                bizConversationId = conv_typeLJFF.getBizConversationId();
            } else {
                bizConversationId = null;
            }
            if (!Intrinsics.areEqual(str, bizConversationId)) {
                return;
            }
        }
        ThreadUtilsKt.runOnUIThread$default(new ARunnableS361S0100000_25(this, 15), false, 2, null);
    }
}
