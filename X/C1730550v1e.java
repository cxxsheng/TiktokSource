package X;

import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.SpecificMsgListViewModel;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730550v1e implements InterfaceC1730600v1j {
    public final C1731880v3n LIZIZ;
    public final InterfaceC534120KqN LIZJ;
    public InterfaceC534120KqN LIZLLL;
    public final C1728570uyS LJ;
    public boolean LJFF;
    public boolean LJI;

    @Override // X.InterfaceC1730600v1j
    public final void LIZ() {
        this.LIZIZ.LJIIIIZZ();
    }

    @Override // X.InterfaceC1730600v1j
    public final List<Message> LIZJ() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // X.InterfaceC1730600v1j
    public final List<Message> getMessageList() {
        List<Message> listLJIJJ = this.LIZIZ.LJI().LJIJJ();
        Intrinsics.checkNotNullExpressionValue(listLJIJJ, "getMessageListSync(...)");
        return listLJIJJ;
    }

    @Override // X.InterfaceC1730600v1j
    public final void unBind() {
        this.LIZLLL = null;
        this.LIZIZ.LJFF();
    }

    @Override // X.InterfaceC1730600v1j
    public final void LIZIZ(SpecificMsgListViewModel observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL = observer;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0uyS] */
    public C1730550v1e(String conversationId, int i) {
        int[] intArray;
        Message lastMessage;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (i != 2) {
            if (i != 3) {
                intArray = C575280MaZ.LIZJ;
            } else {
                intArray = CollectionsKt___CollectionsKt.toIntArray(C575280MaZ.LIZ);
            }
        } else {
            intArray = CollectionsKt___CollectionsKt.toIntArray(C575280MaZ.LIZIZ);
        }
        C1731880v3n c1731880v3nLIZ = C1730580v1h.LIZ(20, conversationId, intArray);
        this.LIZIZ = c1731880v3nLIZ;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null) {
            lastMessage = conversationLJII.getLastMessage();
        } else {
            lastMessage = null;
        }
        if (c1731880v3nLIZ.LIZIZ().isEmpty() && lastMessage != null) {
            c1731880v3nLIZ.LIZIZ().add(lastMessage);
        }
        this.LJ = new InterfaceC534120KqN() { // from class: X.0uyS
            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LIZ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
                C529980Kjh.LIZIZ(this, str, str2, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onAddMessage(int i2, Message message) {
                C529980Kjh.LIZJ(this, i2, message);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onClearMessage(String str, boolean z) {
                C529980Kjh.LIZLLL(this, str, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onDelMessage(Message message) {
                C529980Kjh.LJ(this, message);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i2, ReceiveMsgExtra receiveMsgExtra) {
                IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i2, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onGetMessage(List list, int i2, ReceiveMsgExtra receiveMsgExtra) {
                C529980Kjh.LJFF(this, list, i2, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
                C529980Kjh.LJI(this, message, map, map2);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadFrom(String str) {
                IMessageObserver.CC.$default$onLoadFrom(this, str);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
                IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadNewer(List list, boolean z) {
                C529980Kjh.LJII(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoadOlder(List list) {
                C529980Kjh.LJIIIIZZ(this, list);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoading() {
                C529980Kjh.LJIIJ(this);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onMinIndexUpdated() {
                IMessageObserver.CC.$default$onMinIndexUpdated(this);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
                C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onQueryMessage(List list, int i2, String str) {
                C529980Kjh.LJIIL(this, list, i2, str);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onRecallMessage(Message message) {
                C529980Kjh.LJIILIIL(this, message);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onRegisterStickObserver(List list) {
                C529980Kjh.LJIILJJIL(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessage(int i2, Message message, SendMsgMetrics sendMsgMetrics) {
                C529980Kjh.LJIILL(this, i2, message, sendMsgMetrics);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                C529980Kjh.LJIILLIIL(this, message, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onSendModifyPropertyMsg(int i2, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
                C529980Kjh.LJIIZILJ(this, i2, modifyMsgPropertyMsg);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onUpdateMessage(List list, int i2) {
                C529980Kjh.LJIJ(this, list, i2);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
                C529980Kjh.LJIJI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LJIJJ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
                C529980Kjh.LJIJJLI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onLoadOlder(List<Message> list, boolean z) {
                C1730550v1e c1730550v1e = this.a;
                c1730550v1e.LJI = true;
                if (z && c1730550v1e.LJFF) {
                    List<Message> listLJIJJ = c1730550v1e.LIZIZ.LJI().LJIJJ();
                    Intrinsics.checkNotNullExpressionValue(listLJIJJ, "getMessageListSync(...)");
                    if (!listLJIJJ.isEmpty() && listLJIJJ.size() < 40) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listLJIJJ) {
                            Message message = (Message) obj;
                            if ((message.getMsgType() != 111 && message.getMsgType() != 116) || CommonExtKt.LJIILIIL(message)) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.size() < 5) {
                            this.a.LIZIZ.LJIIIIZZ();
                        }
                    }
                }
            }
        };
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(C1728570uyS.class.getClassLoader(), new Class[]{InterfaceC534120KqN.class}, new InvocationHandler() { // from class: X.0v1g
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                InterfaceC534120KqN interfaceC534120KqN = this.a.LIZLLL;
                if (interfaceC534120KqN != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, interfaceC534120KqN, Arrays.copyOf(objArr, objArr.length));
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a.LJ, Arrays.copyOf(objArr, objArr.length));
            }
        });
        Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance, "null cannot be cast to non-null type com.bytedance.ies.im.core.api.client.calback.IMessageObserver");
        InterfaceC534120KqN interfaceC534120KqN = (InterfaceC534120KqN) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
        this.LIZJ = interfaceC534120KqN;
        c1731880v3nLIZ.LIZ(interfaceC534120KqN);
    }
}
