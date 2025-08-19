package com.bytedance.android.livesdk.interactivity.publicscreen.utils;

import X.AbstractC1590110rN8;
import X.C1589580rMH;
import X.C1589650rMO;
import X.C1589740rMX;
import X.C1589860rMj;
import X.C1589930rMq;
import X.C1589940rMr;
import X.C1590390rNa;
import X.C1594360rTz;
import X.C775740UOj;
import X.C775750UOk;
import X.C775760UOl;
import X.InterfaceC1589700rMT;
import X.InterfaceC1590070rN4;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.PublicScreenHeatState;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.PublicScreenIndividualPriorityState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayDeque;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS29S0600000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class PublicScreenStateHelper implements Handler.Callback {
    public final InterfaceC1589700rMT a;
    public final InterfaceC1590070rN4 b;
    public final C1589860rMj c;
    public final C775760UOl d;
    public final C775740UOj e;
    public final C775750UOk f;
    public final TransmitHandler g;
    public PublicScreenHeatState h;
    public int i;
    public int j;
    public int k;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZ(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    /* loaded from: classes13.dex */
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class HandlerMessage {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ HandlerMessage[] $VALUES;
            public static final HandlerMessage UPDATE_CHAT_MESSAGE_COUNT;
            public static final HandlerMessage UPDATE_COMMENT_MESSAGE_STATE;
            public static final HandlerMessage UPDATE_INDIVIDUAL_PRIORITY_STATE;
            public static final HandlerMessage UPDATE_MESSAGE_HEAT_STATE;

            public static EnumEntries<HandlerMessage> getEntries() {
                return $ENTRIES;
            }

            public static HandlerMessage[] values() {
                return (HandlerMessage[]) $VALUES.clone();
            }

            static {
                HandlerMessage handlerMessage = new HandlerMessage("UPDATE_MESSAGE_HEAT_STATE", 0);
                UPDATE_MESSAGE_HEAT_STATE = handlerMessage;
                HandlerMessage handlerMessage2 = new HandlerMessage("UPDATE_COMMENT_MESSAGE_STATE", 1);
                UPDATE_COMMENT_MESSAGE_STATE = handlerMessage2;
                HandlerMessage handlerMessage3 = new HandlerMessage("UPDATE_INDIVIDUAL_PRIORITY_STATE", 2);
                UPDATE_INDIVIDUAL_PRIORITY_STATE = handlerMessage3;
                HandlerMessage handlerMessage4 = new HandlerMessage("UPDATE_CHAT_MESSAGE_COUNT", 3);
                UPDATE_CHAT_MESSAGE_COUNT = handlerMessage4;
                HandlerMessage[] handlerMessageArr = {handlerMessage, handlerMessage2, handlerMessage3, handlerMessage4};
                $VALUES = handlerMessageArr;
                $ENTRIES = EnumEntriesKt.enumEntries(handlerMessageArr);
            }

            public static HandlerMessage valueOf(String str) {
                return (HandlerMessage) Enum.valueOf(HandlerMessage.class, str);
            }

            public HandlerMessage(String str, int i) {
            }
        }
    }

    public static int LIZIZ(ICommonChatMessage iCommonChatMessage) {
        int length;
        String nickName;
        String chatContent = iCommonChatMessage.getChatContent();
        int length2 = 0;
        if (chatContent != null) {
            length = chatContent.length();
        } else {
            length = 0;
        }
        IBaseUser userInfo = iCommonChatMessage.getUserInfo();
        if (userInfo != null && (nickName = userInfo.getNickName()) != null) {
            length2 = nickName.length();
        }
        return length + length2;
    }

    public final void LIZ(Message msg) {
        PSMessageHeatState state;
        boolean zLIZ;
        String strName;
        PublicScreenIndividualPriorityState publicScreenIndividualPriorityState;
        C1594360rTz c1594360rTz;
        PublicScreenHeatState publicScreenHeatState;
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        Companion.HandlerMessage handlerMessage = Companion.HandlerMessage.UPDATE_MESSAGE_HEAT_STATE;
        if (i == handlerMessage.ordinal()) {
            int i2 = this.i;
            C775760UOl c775760UOl = this.d;
            if (i2 < c775760UOl.LIZIZ) {
                publicScreenHeatState = PublicScreenHeatState.COLD;
            } else if (i2 > c775760UOl.LIZJ) {
                publicScreenHeatState = PublicScreenHeatState.HOT;
            } else {
                publicScreenHeatState = PublicScreenHeatState.DEFAULT;
            }
            this.h = publicScreenHeatState;
            ((C1589930rMq) this.b).LIZ.LJJLJLI(null, publicScreenHeatState, null, null);
            this.i = 0;
            this.g.sendEmptyMessageDelayed(handlerMessage.ordinal(), this.d.LIZ);
            return;
        }
        Companion.HandlerMessage handlerMessage2 = Companion.HandlerMessage.UPDATE_COMMENT_MESSAGE_STATE;
        if (i == handlerMessage2.ordinal()) {
            int iLJIIJJI = this.a.LJIIJJI();
            Ref.IntRef intRef = new Ref.IntRef();
            this.a.LIZJ(new ALambdaS29S0600000_32(intRef, this, new Ref.IntRef(), new Ref.IntRef(), new Ref.IntRef(), new Ref.IntRef(), 3));
            int i3 = intRef.element;
            if (i3 <= 0) {
                c1594360rTz = new C1594360rTz(0);
            } else {
                float f = i3;
                c1594360rTz = new C1594360rTz(iLJIIJJI, i3, r12.element / f, r11.element / f, r10.element / f, r13.element / f);
            }
            ((C1589930rMq) this.b).LIZ.LJJLJLI(null, null, c1594360rTz, null);
            this.g.sendEmptyMessageDelayed(handlerMessage2.ordinal(), this.e.LIZ);
            return;
        }
        Companion.HandlerMessage handlerMessage3 = Companion.HandlerMessage.UPDATE_INDIVIDUAL_PRIORITY_STATE;
        if (i == handlerMessage3.ordinal()) {
            int i4 = this.k;
            C775750UOk c775750UOk = this.f;
            int i5 = c775750UOk.LIZIZ;
            if (i4 >= i5 && i4 >= c775750UOk.LIZJ) {
                publicScreenIndividualPriorityState = PublicScreenIndividualPriorityState.HIT_ALL;
            } else if (i4 >= i5) {
                publicScreenIndividualPriorityState = PublicScreenIndividualPriorityState.HIGH_PROTECT;
            } else if (i4 >= c775750UOk.LIZJ) {
                publicScreenIndividualPriorityState = PublicScreenIndividualPriorityState.LOW_DEGRADE;
            } else {
                publicScreenIndividualPriorityState = PublicScreenIndividualPriorityState.DEFAULT;
            }
            ((C1589930rMq) this.b).LIZ.z.LIZLLL(publicScreenIndividualPriorityState);
            this.k = 0;
            this.g.sendEmptyMessageDelayed(handlerMessage3.ordinal(), this.f.LIZ);
            return;
        }
        if (i != Companion.HandlerMessage.UPDATE_CHAT_MESSAGE_COUNT.ordinal()) {
            return;
        }
        InterfaceC1590070rN4 interfaceC1590070rN4 = this.b;
        int i6 = this.j;
        C1589930rMq c1589930rMq = (C1589930rMq) interfaceC1590070rN4;
        C1589650rMO c1589650rMO = c1589930rMq.LIZ.G;
        if (c1589650rMO != null) {
            ((ArrayDeque) c1589650rMO.LJII).offer(Integer.valueOf(i6));
            c1589650rMO.LIZJ += i6;
            if (((ArrayDeque) c1589650rMO.LJII).size() >= c1589650rMO.LJI) {
                int size = ((ArrayDeque) c1589650rMO.LJII).size() - c1589650rMO.LJI;
                if (size > 0) {
                    int i7 = 0;
                    do {
                        Integer num = (Integer) ((ArrayDeque) c1589650rMO.LJII).poll();
                        if (num != null) {
                            c1589650rMO.LIZJ -= num.intValue();
                        }
                        i7++;
                    } while (i7 < size);
                }
                int i8 = c1589650rMO.LIZJ;
                C1589860rMj c1589860rMj = c1589650rMO.LIZ;
                if (i8 >= c1589860rMj.LJFF) {
                    state = PSMessageHeatState.HOT;
                } else if (i8 < c1589860rMj.LJI) {
                    state = PSMessageHeatState.COLD;
                } else {
                    state = PSMessageHeatState.NORMAL;
                }
                Intrinsics.checkNotNullParameter(state, "state");
                if (c1589650rMO.LJFF) {
                    PSMessageHeatState curState = c1589650rMO.LIZIZ;
                    Intrinsics.checkNotNullParameter(curState, "curState");
                    c1589650rMO.LIZIZ = state;
                    c1589650rMO.LJFF = false;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("first time use chat count, cur chat count: ");
                    sb.append(c1589650rMO.LIZJ);
                    sb.append(", new state: ");
                    sb.append(state);
                    ALogger.i("PS_MESSAGE_HEAT", StringBuilderCache.release(sb));
                } else {
                    PSMessageHeatState pSMessageHeatState = c1589650rMO.LIZIZ;
                    if (state == pSMessageHeatState) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("新状态与当前状态均为");
                        sb2.append(c1589650rMO.LIZIZ.name());
                        sb2.append(", 当前计数为");
                        sb2.append(c1589650rMO.LIZLLL);
                        sb2.append(", 重置为0");
                        String failReason = StringBuilderCache.release(sb2);
                        Intrinsics.checkNotNullParameter(failReason, "failReason");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("new state and old state are both ");
                        sb3.append(c1589650rMO.LIZIZ.name());
                        sb3.append(", reset record status");
                        ALogger.i("PS_MESSAGE_HEAT", StringBuilderCache.release(sb3));
                        c1589650rMO.LIZLLL = 0;
                        c1589650rMO.LJ = null;
                    } else {
                        int i9 = C1589740rMX.LIZ[pSMessageHeatState.ordinal()];
                        if (i9 != 1 && i9 != 2) {
                            if (i9 == 3) {
                                PSMessageHeatState pSMessageHeatState2 = c1589650rMO.LJ;
                                if (pSMessageHeatState2 == null) {
                                    c1589650rMO.LJ = state;
                                    c1589650rMO.LIZLLL++;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("当前状态为中热, 本次计算状态为：");
                                    sb4.append(state.name());
                                    sb4.append(", 计数+1，当前计数为");
                                    sb4.append(c1589650rMO.LIZLLL);
                                    String addReason = StringBuilderCache.release(sb4);
                                    Intrinsics.checkNotNullParameter(addReason, "addReason");
                                } else if (state == pSMessageHeatState2) {
                                    c1589650rMO.LIZLLL++;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("当前状态为中热, 新状态与上次计算状态均为：");
                                    sb5.append(state.name());
                                    sb5.append(", 计数+1，当前计数为");
                                    sb5.append(c1589650rMO.LIZLLL);
                                    String addReason2 = StringBuilderCache.release(sb5);
                                    Intrinsics.checkNotNullParameter(addReason2, "addReason");
                                } else {
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("当前状态为中热，上次计算状态为");
                                    PSMessageHeatState pSMessageHeatState3 = c1589650rMO.LJ;
                                    if (pSMessageHeatState3 != null) {
                                        strName = pSMessageHeatState3.name();
                                    } else {
                                        strName = null;
                                    }
                                    sb6.append(strName);
                                    sb6.append("，新状态为");
                                    sb6.append(state.name());
                                    sb6.append("，计数重置为1");
                                    String addReason3 = StringBuilderCache.release(sb6);
                                    Intrinsics.checkNotNullParameter(addReason3, "addReason");
                                    c1589650rMO.LJ = state;
                                    c1589650rMO.LIZLLL = 1;
                                }
                                zLIZ = c1589650rMO.LIZ(state);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            c1589650rMO.LIZLLL++;
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("本次计算状态：");
                            sb7.append(state.name());
                            sb7.append(",与当前状态：");
                            sb7.append(c1589650rMO.LIZIZ.name());
                            sb7.append("不同，计数+1，当前计数为");
                            sb7.append(c1589650rMO.LIZLLL);
                            String addReason4 = StringBuilderCache.release(sb7);
                            Intrinsics.checkNotNullParameter(addReason4, "addReason");
                            zLIZ = c1589650rMO.LIZ(PSMessageHeatState.NORMAL);
                        }
                        if (zLIZ) {
                        }
                    }
                }
                C1589580rMH c1589580rMH = c1589930rMq.LIZ;
                c1589580rMH.LJJLJLI(null, null, null, c1589580rMH.G.LIZIZ);
            }
        }
        this.j = 0;
        TransmitHandler transmitHandler = this.g;
        int iOrdinal = Companion.HandlerMessage.UPDATE_CHAT_MESSAGE_COUNT.ordinal();
        int i10 = this.c.LJ;
        if (i10 <= 0) {
            i10 = 5;
        }
        transmitHandler.sendEmptyMessageDelayed(iOrdinal, i10 * 1000);
    }

    public PublicScreenStateHelper(AbstractC1590110rN8 delegate, C1589930rMq callback, C1589940rMr c1589940rMr, int i, C1590390rNa priorityConfig, C1589860rMj messageHeatConfig) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(priorityConfig, "priorityConfig");
        Intrinsics.checkNotNullParameter(messageHeatConfig, "messageHeatConfig");
        this.a = delegate;
        this.b = callback;
        this.c = messageHeatConfig;
        if (c1589940rMr != null) {
            i2 = c1589940rMr.LIZ;
        } else {
            i2 = 20;
        }
        long j = i2 * 1000;
        if (c1589940rMr != null) {
            i3 = c1589940rMr.LIZIZ;
        } else {
            i3 = 60;
        }
        this.d = new C775760UOl(j, i3, i);
        this.e = new C775740UOj();
        this.f = new C775750UOk(priorityConfig.LIZ, priorityConfig.LIZJ);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "PublicScreenStateHelper_<init>_handler");
        this.g = transmitHandler;
        this.h = PublicScreenHeatState.DEFAULT;
    }
}
