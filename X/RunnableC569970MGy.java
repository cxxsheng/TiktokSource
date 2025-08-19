package X;

import Y.AConsumerS100S0100000_13;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.group.api.exp.AbIMMixPhotoFinishNoticePushSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.ImShootTogetherSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S2000100_8;

/* renamed from: X.0MGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC569970MGy implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ List<Message> a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ReceiveMsgExtra c;

    public RunnableC569970MGy(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra) {
        this.a = list;
        this.b = i;
        this.c = receiveMsgExtra;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String schema;
        long jLongValue;
        Long lLJIILLIIL;
        BaseContent baseContent;
        BaseContent baseContent2;
        List<Message> list = this.a;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Message message = (Message) obj;
                if ((message.getMsgType() == 1 && (baseContent2 = (BaseContent) CommonExtKt.LJJJZ(message, SystemContent.class, true)) != null && baseContent2.getType() == 249) || (message.getMsgType() == 1 && (baseContent = (BaseContent) CommonExtKt.LJJJZ(message, SystemContent.class, true)) != null && baseContent.getType() == 196)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    final Message message2 = (Message) it.next();
                    IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receiveAIShootTogetherCompleteNotice, msg = ");
                    sb.append(message2);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    try {
                        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(message2.getConversationId());
                        SystemContent systemContent = (SystemContent) CommonExtKt.LJJJZ(message2, SystemContent.class, true);
                        if (systemContent != null) {
                            schema = systemContent.getSchema();
                        } else {
                            schema = null;
                        }
                        Uri uri = Uri.parse(schema);
                        final String queryParameter = uri.getQueryParameter("cid");
                        final String queryParameter2 = uri.getQueryParameter("message_id");
                        if (queryParameter2 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("noitce_id=");
                            sb2.append(message2.getMsgId());
                            sb2.append(", stCard=");
                            sb2.append(queryParameter2);
                            sb2.append(", convId=");
                            sb2.append(queryParameter);
                            final String strRelease = StringBuilderCache.release(sb2);
                            if (conversationLJII == null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("receiveAIShootTogetherCompleteNotice, conversation=");
                                sb3.append(conversationLJII);
                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                            } else {
                                C0MGZ c0mgzLIZJ = ImShootTogetherSetting.LIZIZ().LIZJ();
                                if (c0mgzLIZJ != null && (lLJIILLIIL = c0mgzLIZJ.LJIILLIIL()) != null) {
                                    jLongValue = lLJIILLIIL.longValue();
                                    if (jLongValue < 0) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("receiveAIShootTogetherCompleteNotice, delayTime=");
                                        sb4.append(jLongValue);
                                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
                                    } else {
                                        ImTask.postWorkHandlerDelay(new Runnable() { // from class: X.0MGe
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() throws NumberFormatException {
                                                MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                                                long j = Long.parseLong(queryParameter2);
                                                final Conversation conversation = conversationLJII;
                                                final Message message3 = message2;
                                                final String str = queryParameter;
                                                final String str2 = strRelease;
                                                messageOperatorImplLIZ.LJFF(j, conversation, new IRequestListener<Message>() { // from class: X.0MGd
                                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                    public final void onFailure(IMError iMError) {
                                                        IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append("receiveAIShootTogetherCompleteNotice, error=");
                                                        sb5.append(iMError);
                                                        IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb5));
                                                    }

                                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                    public final void onSuccess(Message message4) {
                                                        Message message5 = message4;
                                                        if (message5 != null) {
                                                            if (message5.getMsgType() == 141 || message5.getMsgType() == 153) {
                                                                String loraTaskId = null;
                                                                if (C0G0H.LIZ(message3.getExtValue("a:mix_photo_generate_status")) == 3) {
                                                                    IMLog2.LJIIJ(IMModuleTag.SHOOT_TOGETHER, "receiveAIShootTogetherCompleteNotice, dont need sync", null);
                                                                    return;
                                                                }
                                                                NewShootTogetherContent newShootTogetherContent = (NewShootTogetherContent) CommonExtKt.LJJJZ(message5, NewShootTogetherContent.class, true);
                                                                if (newShootTogetherContent != null) {
                                                                    NewShootTogetherContent.Companion.parseContentFromMsg(message5, newShootTogetherContent);
                                                                } else {
                                                                    newShootTogetherContent = null;
                                                                }
                                                                Conversation conversation2 = conversation;
                                                                if (conversation2 == null) {
                                                                    return;
                                                                }
                                                                String str3 = str;
                                                                String str4 = str2;
                                                                long jCurrentTimeMillis = System.currentTimeMillis();
                                                                IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                                                                StringBuilder sb5 = StringBuilderCache.get();
                                                                sb5.append("receiveAIShootTogetherCompleteNotice, result=");
                                                                sb5.append(message5.getMsgId());
                                                                sb5.append(", conversation=");
                                                                sb5.append(conversation2.getConversationId());
                                                                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb5), null);
                                                                Long lValueOf = Long.valueOf(conversation2.getConversationShortId());
                                                                if (newShootTogetherContent != null) {
                                                                    loraTaskId = newShootTogetherContent.getLoraTaskId();
                                                                }
                                                                CommonNetApiUtil.LIZ.asyncMixPhoto(lValueOf, loraTaskId, Long.valueOf(message5.getMsgId()), null, null, null).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS1S2000100_8(jCurrentTimeMillis, str3, str4, 0), 80), new AConsumerS100S0100000_13((Function1) new ALambdaS1S2000100_8(jCurrentTimeMillis, str3, str4, 1), 80));
                                                            }
                                                        }
                                                    }
                                                });
                                            }
                                        }, jLongValue);
                                    }
                                } else {
                                    jLongValue = 800;
                                    ImTask.postWorkHandlerDelay(new Runnable() { // from class: X.0MGe
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() throws NumberFormatException {
                                            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                                            long j = Long.parseLong(queryParameter2);
                                            final Conversation conversation = conversationLJII;
                                            final Message message3 = message2;
                                            final String str = queryParameter;
                                            final String str2 = strRelease;
                                            messageOperatorImplLIZ.LJFF(j, conversation, new IRequestListener<Message>() { // from class: X.0MGd
                                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                public final void onFailure(IMError iMError) {
                                                    IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                                                    StringBuilder sb5 = StringBuilderCache.get();
                                                    sb5.append("receiveAIShootTogetherCompleteNotice, error=");
                                                    sb5.append(iMError);
                                                    IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb5));
                                                }

                                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                public final void onSuccess(Message message4) {
                                                    Message message5 = message4;
                                                    if (message5 != null) {
                                                        if (message5.getMsgType() == 141 || message5.getMsgType() == 153) {
                                                            String loraTaskId = null;
                                                            if (C0G0H.LIZ(message3.getExtValue("a:mix_photo_generate_status")) == 3) {
                                                                IMLog2.LJIIJ(IMModuleTag.SHOOT_TOGETHER, "receiveAIShootTogetherCompleteNotice, dont need sync", null);
                                                                return;
                                                            }
                                                            NewShootTogetherContent newShootTogetherContent = (NewShootTogetherContent) CommonExtKt.LJJJZ(message5, NewShootTogetherContent.class, true);
                                                            if (newShootTogetherContent != null) {
                                                                NewShootTogetherContent.Companion.parseContentFromMsg(message5, newShootTogetherContent);
                                                            } else {
                                                                newShootTogetherContent = null;
                                                            }
                                                            Conversation conversation2 = conversation;
                                                            if (conversation2 == null) {
                                                                return;
                                                            }
                                                            String str3 = str;
                                                            String str4 = str2;
                                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                                            IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                                                            StringBuilder sb5 = StringBuilderCache.get();
                                                            sb5.append("receiveAIShootTogetherCompleteNotice, result=");
                                                            sb5.append(message5.getMsgId());
                                                            sb5.append(", conversation=");
                                                            sb5.append(conversation2.getConversationId());
                                                            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb5), null);
                                                            Long lValueOf = Long.valueOf(conversation2.getConversationShortId());
                                                            if (newShootTogetherContent != null) {
                                                                loraTaskId = newShootTogetherContent.getLoraTaskId();
                                                            }
                                                            CommonNetApiUtil.LIZ.asyncMixPhoto(lValueOf, loraTaskId, Long.valueOf(message5.getMsgId()), null, null, null).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS1S2000100_8(jCurrentTimeMillis, str3, str4, 0), 80), new AConsumerS100S0100000_13((Function1) new ALambdaS1S2000100_8(jCurrentTimeMillis, str3, str4, 1), 80));
                                                        }
                                                    }
                                                }
                                            });
                                        }
                                    }, jLongValue);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.stn.stn1", "rec1aisho4togcom10not", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog2.LIZJ(IMModuleTag.SHOOT_TOGETHER, e.toString());
                    }
                }
                if (((Number) AbIMMixPhotoFinishNoticePushSetting.LIZ.getValue()).intValue() == 1) {
                    InterfaceC569980MGz shoot = PlatformAbility.LIZIZ.getShoot();
                    List<Message> list2 = this.a;
                    int i = this.b;
                    ReceiveMsgExtra receiveMsgExtra = this.c;
                    if (receiveMsgExtra == null) {
                        receiveMsgExtra = new ReceiveMsgExtra();
                    }
                    shoot.LIZ(list2, i, receiveMsgExtra);
                }
            }
        }
    }
}
