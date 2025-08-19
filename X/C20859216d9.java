package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.16d9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20859216d9 extends AbstractC20859416dB {
    public long d;
    public CompletionBlock<InterfaceC20859916dG> e;
    public final List<Pair<Long, InterfaceC20860116dI>> f = new ArrayList();
    public final List<InterfaceC20860116dI> g = new ArrayList();
    public final List<String> h = new ArrayList();
    public final List<Pair<String, Long>> i = new ArrayList();

    public final void LJFF() {
        ((ArrayList) this.i).clear();
        ((ArrayList) this.h).clear();
        ((ArrayList) this.f).clear();
        ((ArrayList) this.g).clear();
    }

    public final void LJ(InterfaceC20859316dA interfaceC20859316dA, CompletionBlock<InterfaceC20859916dG> completionBlock, String str) {
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, str, null, 4, null);
        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(interfaceC20859316dA.toJSON()), str, null);
        LJFF();
    }

    public final void LIZJ(Long l, String uid, InterfaceC20859316dA params) {
        String string;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(params, "params");
        ((ArrayList) this.i).add(new Pair(uid, l));
        if (((ArrayList) this.i).size() < ((ArrayList) this.h).size()) {
            IMLog iMLog = IMLog.LIZ;
            return;
        }
        IMLog.i("invokeCallback success invoke");
        List<Pair<String, Long>> list = this.i;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            InterfaceC20860016dH interfaceC20860016dH = (InterfaceC20860016dH) XBridgeKTXKt.createXModel(InterfaceC20860016dH.class);
            interfaceC20860016dH.setUid((String) pair.getFirst());
            Long l2 = (Long) pair.getSecond();
            if (l2 == null || (string = l2.toString()) == null) {
                string = "";
            }
            interfaceC20860016dH.setMsgId(string);
            arrayList.add(interfaceC20860016dH);
        }
        CompletionBlock<InterfaceC20859916dG> completionBlock = this.e;
        if (completionBlock != null) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC20859916dG.class);
            ((InterfaceC20859916dG) xBaseModelCreateXModel).setSendResult(arrayList);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        }
        C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), null, null);
        LJFF();
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        Object obj;
        Map map;
        final String data;
        Object obj2;
        Map map2;
        Map<String, String> mutableMap;
        Object obj3;
        Map map3;
        Map<String, String> mutableMap2;
        Object obj4;
        Map map4;
        List<InterfaceC20860116dI> sendConversations;
        List<String> sendUsers;
        InterfaceC20860116dI interfaceC20860116dI;
        String str;
        String data2;
        Object obj5;
        Long l;
        Number type2;
        String data3;
        Number type3;
        String data4;
        List<String> sendUsers2;
        List<InterfaceC20860116dI> sendConversations2;
        BulletContext bulletContext;
        C1526220pi5 lynxContext;
        LynxInitDataWrapper lynxInitDataWrapper;
        Map<String, Object> dataProxy;
        final InterfaceC20859316dA params = (InterfaceC20859316dA) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        this.d = System.currentTimeMillis();
        List<InterfaceC20860116dI> sendConversations3 = params.getSendConversations();
        if (sendConversations3 != null && !sendConversations3.isEmpty() && params.getQuestion().length() != 0 && params.getAnswer().length() != 0) {
            if (!CollectionsKt__CollectionsKt.mutableListOf(3, 2, 1).contains(params.getAction())) {
                LJ(params, callback, "action invalid");
                return;
            }
            ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
            if (contextProviderFactory != null && (bulletContext = (BulletContext) contextProviderFactory.provideInstance(BulletContext.class)) != null && (lynxContext = bulletContext.getLynxContext()) != null && (lynxInitDataWrapper = lynxContext.LIZIZ) != null && (dataProxy = lynxInitDataWrapper.getDataProxy()) != null) {
                obj = dataProxy.get("params");
            } else {
                obj = null;
            }
            if (obj instanceof Map) {
                map = (Map) obj;
            } else {
                map = null;
            }
            IMLog.LIZIZ("ExchangeAnswerSendMethod", "sendMsgImpl");
            String answerUuid = params.getAnswerUuid();
            if (answerUuid != null && answerUuid.length() != 0) {
                this.e = callback;
                if (Intrinsics.areEqual((Object) params.getAction(), (Object) 1)) {
                    if (map != null) {
                        obj4 = map.get("mob_params");
                    } else {
                        obj4 = null;
                    }
                    if (obj4 instanceof Map) {
                        map4 = (Map) obj4;
                    } else {
                        map4 = null;
                    }
                    String answerReqId = params.getAnswerReqId();
                    if (answerReqId != null && answerReqId.length() != 0 && (((sendConversations = params.getSendConversations()) != null && sendConversations.size() == 1) || ((sendUsers = params.getSendUsers()) != null && sendUsers.size() == 1))) {
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) answerReqId, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                        if (listSplit$default.size() != 2) {
                            LJ(params, callback, "sendResponseMsg ,but answerReqId invalid");
                            return;
                        }
                        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(1));
                        if (longOrNull != null) {
                            final long jLongValue = longOrNull.longValue();
                            List<InterfaceC20860116dI> sendConversations4 = params.getSendConversations();
                            if (sendConversations4 != null && sendConversations4.size() >= 1 && (sendConversations2 = params.getSendConversations()) != null) {
                                interfaceC20860116dI = sendConversations2.get(0);
                            } else {
                                interfaceC20860116dI = null;
                            }
                            List<String> sendUsers3 = params.getSendUsers();
                            if (sendUsers3 != null && sendUsers3.size() >= 1 && (sendUsers2 = params.getSendUsers()) != null) {
                                str = sendUsers2.get(0);
                            } else {
                                str = null;
                            }
                            if (interfaceC20860116dI == null) {
                                if (str == null) {
                                    IMLog.e("ExchangeAnswerSendMethod", "sendMsgImpl targetConversationInfo && targetUser is null");
                                    return;
                                }
                                data2 = C1754620veT.LIZJ(str);
                            } else if (Intrinsics.areEqual((Object) interfaceC20860116dI.getType(), (Object) 0)) {
                                data2 = C1754620veT.LIZJ(interfaceC20860116dI.getData());
                            } else {
                                data2 = interfaceC20860116dI.getData();
                            }
                            final Conversation conversationLJII = C1723450uqC.LIZ().LJII(data2);
                            if (conversationLJII == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("sendMsgImpl conversation is null, id=");
                                sb.append(data2);
                                sb.append(", conversationInfo=");
                                if (interfaceC20860116dI != null) {
                                    type2 = interfaceC20860116dI.getType();
                                } else {
                                    type2 = null;
                                }
                                sb.append(type2);
                                sb.append(", ");
                                if (interfaceC20860116dI != null) {
                                    data3 = interfaceC20860116dI.getData();
                                } else {
                                    data3 = null;
                                }
                                sb.append(data3);
                                IMLog.e("ExchangeAnswerSendMethod", StringBuilderCache.release(sb));
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("conversationInfo=");
                                if (interfaceC20860116dI != null) {
                                    type3 = interfaceC20860116dI.getType();
                                } else {
                                    type3 = null;
                                }
                                sb2.append(type3);
                                sb2.append(", ");
                                if (interfaceC20860116dI != null) {
                                    data4 = interfaceC20860116dI.getData();
                                } else {
                                    data4 = null;
                                }
                                sb2.append(data4);
                                sb2.append(" not found conversation");
                                LJ(params, callback, StringBuilderCache.release(sb2));
                                return;
                            }
                            if (interfaceC20860116dI != null) {
                                ((ArrayList) this.g).add(interfaceC20860116dI);
                            } else if (str != null) {
                                ((ArrayList) this.h).add(str);
                            }
                            Map<String, Object> ext = params.getExt();
                            if (ext != null) {
                                obj5 = ext.get("reply_msg_create_time");
                            } else {
                                obj5 = null;
                            }
                            if ((obj5 instanceof Long) && (l = (Long) obj5) != null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("sendResponseMsg, has ext replyMsgSendTime, is ");
                                sb3.append(l);
                                IMLog.LIZIZ("ExchangeAnswerSendMethod", StringBuilderCache.release(sb3));
                                LJI(data2, interfaceC20860116dI, this, str, params, conversationLJII.isGroupChat(), Long.valueOf(jLongValue), l, map4);
                                return;
                            }
                            final Map map5 = map4;
                            final String str2 = data2;
                            final InterfaceC20860116dI interfaceC20860116dI2 = interfaceC20860116dI;
                            final String str3 = str;
                            C1745320vPT.LIZ().LJFF(jLongValue, conversationLJII, new IRequestListener<Message>() { // from class: X.16dC
                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onFailure(IMError iMError) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("sendResponseMsg, queryMsg fail, error=");
                                    sb4.append(iMError);
                                    IMLog.e("ExchangeAnswerSendMethod", StringBuilderCache.release(sb4));
                                    C20859216d9.LJI(str2, interfaceC20860116dI2, this, str3, params, conversationLJII.isGroupChat(), Long.valueOf(jLongValue), null, map5);
                                }

                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onSuccess(Message message) {
                                    Long lValueOf;
                                    Message message2 = message;
                                    if (message2 == null) {
                                        IMLog.e("ExchangeAnswerSendMethod", "sendResponseMsg query reply msg is null");
                                    }
                                    String str4 = str2;
                                    InterfaceC20860116dI interfaceC20860116dI3 = interfaceC20860116dI2;
                                    C20859216d9 c20859216d9 = this;
                                    String str5 = str3;
                                    InterfaceC20859316dA interfaceC20859316dA = params;
                                    boolean zIsGroupChat = conversationLJII.isGroupChat();
                                    Long lValueOf2 = Long.valueOf(jLongValue);
                                    if (message2 != null) {
                                        lValueOf = Long.valueOf(message2.getCreatedAt());
                                    } else {
                                        lValueOf = null;
                                    }
                                    C20859216d9.LJI(str4, interfaceC20860116dI3, c20859216d9, str5, interfaceC20859316dA, zIsGroupChat, lValueOf2, lValueOf, map5);
                                }
                            });
                            return;
                        }
                        LJ(params, callback, "sendResponseMsg, but replyMsgId is invalid");
                        return;
                    }
                    LJ(params, callback, "response action  haven't answerReqId or sendUser.size !=1");
                    return;
                }
                List<String> sendUsers4 = params.getSendUsers();
                if (sendUsers4 != null) {
                    for (final String str4 : sendUsers4) {
                        final String strLIZJ = C1754620veT.LIZJ(str4);
                        if (map != null && Intrinsics.areEqual(strLIZJ, map.get("conversation_id"))) {
                            obj3 = map.get("mob_params");
                        } else {
                            obj3 = null;
                        }
                        if (obj3 instanceof Map) {
                            map3 = (Map) obj3;
                        } else {
                            map3 = null;
                        }
                        if (strLIZJ.length() == 0) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("sendMsgImpl sendUsers, conversation is null, id=");
                            sb4.append(strLIZJ);
                            sb4.append(",uid=");
                            sb4.append(str4);
                            IMLog.e("ExchangeAnswerSendMethod", StringBuilderCache.release(sb4));
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("uid");
                            sb5.append(str4);
                            sb5.append(" not found conversation");
                            LJ(params, callback, StringBuilderCache.release(sb5));
                            return;
                        }
                        ExchangeAnswerContent exchangeAnswerContent = new ExchangeAnswerContent();
                        exchangeAnswerContent.setQuestion(params.getQuestion());
                        exchangeAnswerContent.setAnswer(params.getAnswer());
                        exchangeAnswerContent.setBgId(params.getBgId());
                        exchangeAnswerContent.setBgColor(params.getBgColor());
                        exchangeAnswerContent.setAnswerUUid(answerUuid);
                        if (Intrinsics.areEqual((Object) params.getAction(), (Object) 3) || Intrinsics.areEqual((Object) params.getAction(), (Object) 2)) {
                            exchangeAnswerContent.setType(11800);
                        }
                        C1724620us5 c1724620us5 = new C1724620us5();
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        c1724620us5.LJIILL = string;
                        String enterFrom = params.getEnterFrom();
                        if (Intrinsics.areEqual(enterFrom, "chat")) {
                            enterFrom = "message";
                        }
                        c1724620us5.LIZ = enterFrom;
                        c1724620us5.LIZIZ = params.getEntrance();
                        if (map3 != null) {
                            mutableMap2 = MapsKt__MapsKt.toMutableMap(map3);
                        } else {
                            mutableMap2 = null;
                        }
                        c1724620us5.LJJII = mutableMap2;
                        ((ArrayList) this.h).add(str4);
                        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                        c1743650vMmLIZIZ.LIZ.LIZIZ = strLIZJ;
                        c1743650vMmLIZIZ.LIZ.LJIIIIZZ = c1724620us5;
                        c1743650vMmLIZIZ.LJIIJ(exchangeAnswerContent);
                        c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.16dF
                            @Override // X.InterfaceC1754480veF
                            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                            }

                            @Override // X.InterfaceC1754480veF
                            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                            }

                            @Override // X.InterfaceC1709990uUU
                            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map6) {
                            }

                            @Override // X.InterfaceC1709990uUU
                            public final void LIZ(Conversation conversation, Message message) {
                                Long lValueOf;
                                IMLog.LIZIZ("ExchangeAnswerSendMethod", "onSendSuccess");
                                C20859216d9 c20859216d9 = this;
                                if (message != null) {
                                    lValueOf = Long.valueOf(message.getMsgId());
                                } else {
                                    lValueOf = null;
                                }
                                c20859216d9.LIZJ(lValueOf, str4, params);
                            }

                            @Override // X.InterfaceC1709990uUU
                            public final void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                                Long lValueOf;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("sendMsgImpl onSendFailed, conversationId=");
                                sb6.append(strLIZJ);
                                sb6.append(",error=");
                                sb6.append(iMError);
                                IMLog.e("ExchangeAnswerSendMethod", StringBuilderCache.release(sb6));
                                C20859216d9 c20859216d9 = this;
                                if (message != null) {
                                    lValueOf = Long.valueOf(message.getMsgId());
                                } else {
                                    lValueOf = null;
                                }
                                c20859216d9.LIZJ(lValueOf, str4, params);
                            }
                        });
                    }
                }
                List<InterfaceC20860116dI> sendConversations5 = params.getSendConversations();
                if (sendConversations5 == null) {
                    return;
                }
                for (final InterfaceC20860116dI interfaceC20860116dI3 : sendConversations5) {
                    if (interfaceC20860116dI3.getType().intValue() == 0) {
                        data = C1754620veT.LIZJ(interfaceC20860116dI3.getData());
                    } else {
                        data = interfaceC20860116dI3.getData();
                    }
                    if (map != null && Intrinsics.areEqual(data, map.get("conversation_id"))) {
                        obj2 = map.get("mob_params");
                    } else {
                        obj2 = null;
                    }
                    if (obj2 instanceof Map) {
                        map2 = (Map) obj2;
                    } else {
                        map2 = null;
                    }
                    if (data.length() == 0) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("sendMsgImpl conversation is null, id=");
                        sb6.append(data);
                        sb6.append(", conversationInfo=");
                        sb6.append(interfaceC20860116dI3.getType());
                        sb6.append(", ");
                        sb6.append(interfaceC20860116dI3.getData());
                        IMLog.e("ExchangeAnswerSendMethod", StringBuilderCache.release(sb6));
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("conversationInfo=");
                        sb7.append(interfaceC20860116dI3.getType());
                        sb7.append(", ");
                        sb7.append(interfaceC20860116dI3.getData());
                        sb7.append(" not found conversation");
                        LJ(params, callback, StringBuilderCache.release(sb7));
                        return;
                    }
                    ExchangeAnswerContent exchangeAnswerContent2 = new ExchangeAnswerContent();
                    exchangeAnswerContent2.setQuestion(params.getQuestion());
                    exchangeAnswerContent2.setAnswer(params.getAnswer());
                    exchangeAnswerContent2.setBgId(params.getBgId());
                    exchangeAnswerContent2.setBgColor(params.getBgColor());
                    exchangeAnswerContent2.setAnswerUUid(answerUuid);
                    if (Intrinsics.areEqual((Object) params.getAction(), (Object) 3) || Intrinsics.areEqual((Object) params.getAction(), (Object) 2)) {
                        exchangeAnswerContent2.setType(11800);
                    }
                    C1744080vNT.LIZ(exchangeAnswerContent2, data, LinkScene.CHANGE_ANSWER);
                    C1724620us5 c1724620us52 = new C1724620us5();
                    String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    c1724620us52.LJIILL = string2;
                    String enterFrom2 = params.getEnterFrom();
                    if (Intrinsics.areEqual(enterFrom2, "chat")) {
                        enterFrom2 = "message";
                    }
                    c1724620us52.LIZ = enterFrom2;
                    c1724620us52.LIZIZ = params.getEntrance();
                    c1724620us52.LJJIFFI = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("send_from_share", ProfileManager.VERSION));
                    if (map2 != null) {
                        mutableMap = MapsKt__MapsKt.toMutableMap(map2);
                    } else {
                        mutableMap = null;
                    }
                    c1724620us52.LJJII = mutableMap;
                    ((ArrayList) this.g).add(interfaceC20860116dI3);
                    C1743650vMm c1743650vMmLIZIZ2 = C1743660vMn.LIZIZ(null);
                    c1743650vMmLIZIZ2.LIZ.LIZIZ = data;
                    c1743650vMmLIZIZ2.LIZ.LJIIIIZZ = c1724620us52;
                    c1743650vMmLIZIZ2.LJIIJ(exchangeAnswerContent2);
                    c1743650vMmLIZIZ2.LJFF(new InterfaceC1709990uUU() { // from class: X.16dE
                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                        }

                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final /* synthetic */ void LJ(Conversation conversation, List list, Map map6) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZ(Conversation conversation, Message message) {
                            Long lValueOf;
                            IMLog.LIZIZ("ExchangeAnswerSendMethod", "onSendSuccess");
                            C20859216d9 c20859216d9 = this;
                            String str5 = data;
                            if (message != null) {
                                lValueOf = Long.valueOf(message.getMsgId());
                            } else {
                                lValueOf = null;
                            }
                            InterfaceC20860116dI interfaceC20860116dI4 = interfaceC20860116dI3;
                            if (message != null) {
                                Long.valueOf(message.getMsgId()).getClass();
                            }
                            c20859216d9.LIZLLL(str5, lValueOf, interfaceC20860116dI4, params);
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                            Long lValueOf;
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("sendMsgImpl onSendFailed, conversationId=");
                            sb8.append(data);
                            sb8.append(",error=");
                            sb8.append(iMError);
                            IMLog.e("ExchangeAnswerSendMethod", StringBuilderCache.release(sb8));
                            C20859216d9 c20859216d9 = this;
                            String str5 = data;
                            if (message != null) {
                                lValueOf = Long.valueOf(message.getMsgId());
                            } else {
                                lValueOf = null;
                            }
                            InterfaceC20860116dI interfaceC20860116dI4 = interfaceC20860116dI3;
                            if (message != null) {
                                Long.valueOf(message.getMsgId()).getClass();
                            }
                            c20859216d9.LIZLLL(str5, lValueOf, interfaceC20860116dI4, params);
                        }
                    });
                }
                return;
            }
            LJ(params, callback, "answerUuid is null");
            return;
        }
        LJ(params, callback, "argument invalid");
    }

    public final void LIZLLL(String str, Long l, InterfaceC20860116dI conversationInfo, InterfaceC20859316dA params) {
        String string;
        Intrinsics.checkNotNullParameter(conversationInfo, "conversationInfo");
        Intrinsics.checkNotNullParameter(params, "params");
        ((ArrayList) this.f).add(new Pair(l, conversationInfo));
        if (((ArrayList) this.f).size() < ((ArrayList) this.g).size()) {
            IMLog iMLog = IMLog.LIZ;
            return;
        }
        IMLog.i("invokeCallback success invoke");
        List<Pair<Long, InterfaceC20860116dI>> list = this.f;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            InterfaceC20860016dH interfaceC20860016dH = (InterfaceC20860016dH) XBridgeKTXKt.createXModel(InterfaceC20860016dH.class);
            Long l2 = (Long) pair.getFirst();
            if (l2 == null || (string = l2.toString()) == null) {
                string = "";
            }
            interfaceC20860016dH.setMsgId(string);
            if (Intrinsics.areEqual((Object) ((InterfaceC20860116dI) pair.getSecond()).getType(), (Object) 0)) {
                interfaceC20860016dH.setUid(((InterfaceC20860116dI) pair.getSecond()).getData());
            } else {
                interfaceC20860016dH.setConversationId(((InterfaceC20860116dI) pair.getSecond()).getData());
            }
            arrayList.add(interfaceC20860016dH);
        }
        EventBusWrapper.post(new C574730MZg(str));
        CompletionBlock<InterfaceC20859916dG> completionBlock = this.e;
        if (completionBlock != null) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC20859916dG.class);
            ((InterfaceC20859916dG) xBaseModelCreateXModel).setSendResult(arrayList);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        }
        C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), null, null);
        LJFF();
    }

    public static final void LJI(final String str, final InterfaceC20860116dI interfaceC20860116dI, final C20859216d9 c20859216d9, final String str2, final InterfaceC20859316dA interfaceC20859316dA, boolean z, Long l, Long l2, Map<String, String> map) {
        ExchangeAnswerContent exchangeAnswerContent;
        final String str3;
        Map<String, String> mutableMap;
        List listSplit$default;
        if (z) {
            exchangeAnswerContent = new ExchangeAnswerContent();
            exchangeAnswerContent.setQuestion(interfaceC20859316dA.getQuestion());
            exchangeAnswerContent.setAnswer(interfaceC20859316dA.getAnswer());
            exchangeAnswerContent.setBgId(interfaceC20859316dA.getBgId());
            exchangeAnswerContent.setBgColor(interfaceC20859316dA.getBgColor());
            exchangeAnswerContent.setAnswerUUid(interfaceC20859316dA.getAnswerUuid());
            exchangeAnswerContent.setType(11800);
            exchangeAnswerContent.setAnswerRequestId(interfaceC20859316dA.getAnswerReqId());
            exchangeAnswerContent.setRequestAbility(1);
        } else {
            exchangeAnswerContent = new ExchangeAnswerContent();
            exchangeAnswerContent.setQuestion(interfaceC20859316dA.getQuestion());
            exchangeAnswerContent.setAnswer(interfaceC20859316dA.getAnswer());
            exchangeAnswerContent.setBgId(interfaceC20859316dA.getBgId());
            exchangeAnswerContent.setBgColor(interfaceC20859316dA.getBgColor());
            exchangeAnswerContent.setAnswerUUid(interfaceC20859316dA.getAnswerUuid());
            exchangeAnswerContent.setType(11801);
            exchangeAnswerContent.setAnswerRequestId(interfaceC20859316dA.getAnswerReqId());
        }
        String answerRequestId = exchangeAnswerContent.getAnswerRequestId();
        if (answerRequestId != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) answerRequestId, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null)) != null && listSplit$default.size() >= 2) {
            str3 = (String) listSplit$default.get(1);
        } else {
            str3 = null;
        }
        C1724620us5 c1724620us5 = new C1724620us5();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c1724620us5.LJIILL = string;
        String enterFrom = interfaceC20859316dA.getEnterFrom();
        if (Intrinsics.areEqual(enterFrom, "chat")) {
            enterFrom = "message";
        }
        c1724620us5.LIZ = enterFrom;
        c1724620us5.LIZIZ = interfaceC20859316dA.getEntrance();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("reply_msg_id", String.valueOf(l));
        if (l2 != null) {
            l2.longValue();
            linkedHashMap.put("reply_msg_create_time", l2.toString());
        }
        c1724620us5.LJIJI = linkedHashMap;
        if (map != null) {
            mutableMap = MapsKt__MapsKt.toMutableMap(map);
        } else {
            mutableMap = null;
        }
        c1724620us5.LJJII = mutableMap;
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        c1743650vMmLIZIZ.LIZ.LIZIZ = str;
        c1743650vMmLIZIZ.LIZ.LJIIIIZZ = c1724620us5;
        C1744080vNT.LIZ(exchangeAnswerContent, str, LinkScene.CHANGE_ANSWER);
        c1743650vMmLIZIZ.LJIIJ(exchangeAnswerContent);
        c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU(str, interfaceC20860116dI, c20859216d9, str3, interfaceC20859316dA, str2) { // from class: X.16dD
            public final /* synthetic */ String LIZ;
            public final /* synthetic */ InterfaceC20860116dI LIZIZ;
            public final /* synthetic */ C20859216d9 LIZJ;
            public final /* synthetic */ InterfaceC20859316dA LIZLLL;
            public final /* synthetic */ String LJ;

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map2) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message message) {
                IMLog.LIZIZ("ExchangeAnswerSendMethod", "onSendSuccess");
                Long lValueOf = null;
                if (this.LIZIZ != null) {
                    C20859216d9 c20859216d92 = this.LIZJ;
                    String str4 = this.LIZ;
                    if (message != null) {
                        lValueOf = Long.valueOf(message.getMsgId());
                    }
                    c20859216d92.LIZLLL(str4, lValueOf, this.LIZIZ, this.LIZLLL);
                    return;
                }
                C20859216d9 c20859216d93 = this.LIZJ;
                if (message != null) {
                    lValueOf = Long.valueOf(message.getMsgId());
                }
                String str5 = this.LJ;
                if (str5 == null) {
                    str5 = "";
                }
                c20859216d93.LIZJ(lValueOf, str5, this.LIZLLL);
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendMsgImpl onSendFailed, conversationId=");
                sb.append(this.LIZ);
                sb.append(",error=");
                sb.append(iMError);
                IMLog.e("ExchangeAnswerSendMethod", StringBuilderCache.release(sb));
                Long lValueOf = null;
                if (this.LIZIZ != null) {
                    C20859216d9 c20859216d92 = this.LIZJ;
                    String str4 = this.LIZ;
                    if (message != null) {
                        lValueOf = Long.valueOf(message.getMsgId());
                    }
                    c20859216d92.LIZLLL(str4, lValueOf, this.LIZIZ, this.LIZLLL);
                    return;
                }
                C20859216d9 c20859216d93 = this.LIZJ;
                if (message != null) {
                    lValueOf = Long.valueOf(message.getMsgId());
                }
                String str5 = this.LJ;
                if (str5 == null) {
                    str5 = "";
                }
                c20859216d93.LIZJ(lValueOf, str5, this.LIZLLL);
            }

            {
                this.LIZLLL = interfaceC20859316dA;
                this.LJ = str2;
            }
        });
    }
}
