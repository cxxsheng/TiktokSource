package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.UrgeInfoViewModel;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.edit.ImAbMessageModifyCodeSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ubx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1714620ubx extends AbstractC1714170ubE<C1713660uaP> {
    @Override // X.AbstractC1714550ubq
    public final C1713620uaL<C1713660uaP> LJIIJ() {
        MessageEditManager messageEditManagerLJIILLIIL;
        ChatListLogic chatListLogic;
        MutableLiveData<C1715350ud8> mutableLiveData;
        Message message;
        MessageEditManager messageEditManagerLJIILLIIL2;
        ChatListLogic chatListLogic2;
        MutableLiveData<C1715350ud8> mutableLiveData2;
        MessageEditManager messageEditManagerLJIILLIIL3;
        ChatListLogic chatListLogic3;
        MutableLiveData<C1715350ud8> mutableLiveData3;
        MessageEditManager messageEditManagerLJIILLIIL4;
        ChatListLogic chatListLogic4;
        MutableLiveData<C1715350ud8> mutableLiveData4;
        MessageEditManager messageEditManagerLJIILLIIL5;
        ChatListLogic chatListLogic5;
        MutableLiveData<C1715350ud8> mutableLiveData5;
        int i = LJII().LIZIZ;
        if (i != 3) {
            if (i == 6 && (message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) LJII().LIZ)) != null) {
                CopyOnWriteArrayList<C1713660uaP> copyOnWriteArrayListLJIIIIZZ = LJIIIIZZ();
                ArrayList arrayList = new ArrayList();
                Iterator<C1713660uaP> it = copyOnWriteArrayListLJIIIIZZ.iterator();
                while (it.hasNext()) {
                    C1713660uaP next = it.next();
                    if (next instanceof C1714240ubL) {
                        arrayList.add(next);
                    }
                }
                C1713660uaP c1713660uaP = (C1713660uaP) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList);
                if (c1713660uaP != null) {
                    int i2 = ((C1714240ubL) c1713660uaP).LIZ;
                    if (i2 != 0) {
                        if (i2 == 1 && CommonExtKt.LJJJLL(message)) {
                            if (ImInputDrawerExp.LIZ(Integer.valueOf(LJIILL().getChatType()))) {
                                ListLogicApi listLogicApiLIZIZ = LJI().LIZIZ();
                                if ((listLogicApiLIZIZ instanceof ChatListLogic) && (chatListLogic5 = (ChatListLogic) listLogicApiLIZIZ) != null && (mutableLiveData5 = chatListLogic5.get_messageChanged()) != null) {
                                    mutableLiveData5.setValue(new C1715350ud8(2, message, "该消息不合规"));
                                }
                            } else {
                                InputApi inputApiLIZ = LJI().LIZ();
                                if (inputApiLIZ != null) {
                                    inputApiLIZ.onMsgCreaking(message);
                                }
                            }
                            MsgEditServiceLogic msgEditServiceLogicLIZLLL = LJI().LIZLLL();
                            if (msgEditServiceLogicLIZLLL != null && (messageEditManagerLJIILLIIL5 = msgEditServiceLogicLIZLLL.LJIILLIIL()) != null) {
                                messageEditManagerLJIILLIIL5.LJIIIIZZ(message);
                            }
                            LJI().v.handleMsgSelected(false, message);
                        }
                    } else if (message.isRecalled()) {
                        if (ImInputDrawerExp.LIZ(Integer.valueOf(LJIILL().getChatType()))) {
                            ListLogicApi listLogicApiLIZIZ2 = LJI().LIZIZ();
                            if ((listLogicApiLIZIZ2 instanceof ChatListLogic) && (chatListLogic4 = (ChatListLogic) listLogicApiLIZIZ2) != null && (mutableLiveData4 = chatListLogic4.get_messageChanged()) != null) {
                                mutableLiveData4.setValue(new C1715350ud8(3, message, "该消息已撤回"));
                            }
                        } else {
                            InputApi inputApiLIZ2 = LJI().LIZ();
                            if (inputApiLIZ2 != null) {
                                inputApiLIZ2.onMsgReCalled(message);
                            }
                        }
                        MsgEditServiceLogic msgEditServiceLogicLIZLLL2 = LJI().LIZLLL();
                        if (msgEditServiceLogicLIZLLL2 != null && (messageEditManagerLJIILLIIL4 = msgEditServiceLogicLIZLLL2.LJIILLIIL()) != null) {
                            messageEditManagerLJIILLIIL4.LJIIIIZZ(message);
                        }
                        if (message.getMsgType() == 85) {
                            if (LJI().P == null) {
                                LJI().P = C1705480uND.LIZ(LJI().h);
                            }
                            UrgeInfoViewModel urgeInfoViewModel = LJI().P;
                            if (urgeInfoViewModel != null) {
                                urgeInfoViewModel.el1(message);
                            }
                        } else if (message.getMsgType() == 87) {
                            EventBusWrapper.post(new C785180UkL(message));
                        } else if (ArraysKt___ArraysKt.contains(C575280MaZ.LIZLLL, message.getMsgType())) {
                            String uuid = message.getUuid();
                            Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
                            EventBusWrapper.post(new C0LRC(uuid, message.getIndex()));
                        } else if (message.getMsgType() == 104) {
                            EventBusWrapper.post(new C571780MNx(message));
                        }
                        LJI().v.handleMsgSelected(false, message);
                    } else if (C1731290v2q.LJIIL(message)) {
                        if (ImInputDrawerExp.LIZ(Integer.valueOf(LJIILL().getChatType()))) {
                            ListLogicApi listLogicApiLIZIZ3 = LJI().LIZIZ();
                            if ((listLogicApiLIZIZ3 instanceof ChatListLogic) && (chatListLogic3 = (ChatListLogic) listLogicApiLIZIZ3) != null && (mutableLiveData3 = chatListLogic3.get_messageChanged()) != null) {
                                mutableLiveData3.setValue(new C1715350ud8(4, message, "该消息不合规"));
                            }
                        } else {
                            InputApi inputApiLIZ3 = LJI().LIZ();
                            if (inputApiLIZ3 != null) {
                                inputApiLIZ3.onMsgHidden(message);
                            }
                        }
                        MsgEditServiceLogic msgEditServiceLogicLIZLLL3 = LJI().LIZLLL();
                        if (msgEditServiceLogicLIZLLL3 != null && (messageEditManagerLJIILLIIL3 = msgEditServiceLogicLIZLLL3.LJIILLIIL()) != null) {
                            messageEditManagerLJIILLIIL3.LJIIIIZZ(message);
                        }
                    } else if (C1729600v07.LJJJJL(message)) {
                        message.addLocalExt("is_recovered_from_hiding", ProfileManager.VERSION);
                    } else if (C1710350uV4.LIZIZ(message)) {
                        C1710350uV4.LIZJ(message);
                        if (ImAbMessageModifyCodeSettings.LIZ()) {
                            if (ImInputDrawerExp.LIZ(Integer.valueOf(LJIILL().getChatType()))) {
                                ListLogicApi listLogicApiLIZIZ4 = LJI().LIZIZ();
                                if ((listLogicApiLIZIZ4 instanceof ChatListLogic) && (chatListLogic2 = (ChatListLogic) listLogicApiLIZIZ4) != null && (mutableLiveData2 = chatListLogic2.get_messageChanged()) != null) {
                                    mutableLiveData2.setValue(new C1715350ud8(5, message, "该消息已编辑"));
                                }
                            } else {
                                InputApi inputApiLIZ4 = LJI().LIZ();
                                if (inputApiLIZ4 != null) {
                                    inputApiLIZ4.onMsgEdited(message);
                                }
                            }
                            MsgEditServiceLogic msgEditServiceLogicLIZLLL4 = LJI().LIZLLL();
                            if (msgEditServiceLogicLIZLLL4 != null && (messageEditManagerLJIILLIIL2 = msgEditServiceLogicLIZLLL4.LJIILLIIL()) != null) {
                                messageEditManagerLJIILLIIL2.LJIIIIZZ(message);
                            }
                        }
                        LJI().v.handleMsgSelected(false, message);
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getPrevStepData is null, check your code, class = ");
                    sb.append(C1714240ubL.class.getSimpleName());
                    sb.append(", size = ");
                    sb.append(LJIIIIZZ().size());
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            }
        } else {
            Message message2 = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) LJII().LIZ);
            if (message2 != null) {
                if (ImInputDrawerExp.LIZ(Integer.valueOf(LJIILL().getChatType()))) {
                    ListLogicApi listLogicApiLIZIZ5 = LJI().LIZIZ();
                    if ((listLogicApiLIZIZ5 instanceof ChatListLogic) && (chatListLogic = (ChatListLogic) listLogicApiLIZIZ5) != null && (mutableLiveData = chatListLogic.get_messageChanged()) != null) {
                        mutableLiveData.setValue(new C1715350ud8(1, message2, "该消息已删除"));
                    }
                } else {
                    InputApi inputApiLIZ5 = LJI().LIZ();
                    if (inputApiLIZ5 != null) {
                        inputApiLIZ5.onMsgDeleted(message2);
                    }
                }
                MsgEditServiceLogic msgEditServiceLogicLIZLLL5 = LJI().LIZLLL();
                if (msgEditServiceLogicLIZLLL5 != null && (messageEditManagerLJIILLIIL = msgEditServiceLogicLIZLLL5.LJIILLIIL()) != null) {
                    messageEditManagerLJIILLIIL.LJIIIIZZ(message2);
                }
                if (message2.getMsgType() == 85) {
                    if (LJI().P == null) {
                        LJI().P = C1705480uND.LIZ(LJI().h);
                    }
                    UrgeInfoViewModel urgeInfoViewModel2 = LJI().P;
                    if (urgeInfoViewModel2 != null) {
                        urgeInfoViewModel2.el1(message2);
                    }
                } else if (message2.getMsgType() == 87) {
                    EventBusWrapper.post(new C785180UkL(message2));
                }
                LJI().v.handleMsgSelected(false, message2);
            }
        }
        return new C1713620uaL<>(null, false, 3);
    }
}
