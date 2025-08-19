package com.bytedance.android.livesdk.interactivity.barrage.utils;

import X.C0IRE;
import X.C1578090r3k;
import X.C1598390raU;
import X.C1598600rap;
import X.C961520b1H;
import X.InterfaceC1162204Zt;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1594020rTR;
import X.InterfaceC1598720rb1;
import X.InterfaceC1599400rc7;
import X.InterfaceC1702406ep;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DanmakuStateHelper implements Handler.Callback {
    public final C1598390raU a;
    public final InterfaceC1598720rb1 b;
    public final C0IRE c;
    public final TransmitHandler d;
    public C961520b1H e;
    public int f;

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

    /* loaded from: classes4.dex */
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* loaded from: classes13.dex */
        public static final class HandlerMessage {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ HandlerMessage[] $VALUES;
            public static final HandlerMessage UPDATE_COMMENT_MESSAGE_STATE;

            public static EnumEntries<HandlerMessage> getEntries() {
                return $ENTRIES;
            }

            public static HandlerMessage[] values() {
                return (HandlerMessage[]) $VALUES.clone();
            }

            static {
                HandlerMessage handlerMessage = new HandlerMessage();
                UPDATE_COMMENT_MESSAGE_STATE = handlerMessage;
                HandlerMessage[] handlerMessageArr = {handlerMessage};
                $VALUES = handlerMessageArr;
                $ENTRIES = EnumEntriesKt.enumEntries(handlerMessageArr);
            }

            public static HandlerMessage valueOf(String str) {
                return (HandlerMessage) Enum.valueOf(HandlerMessage.class, str);
            }
        }
    }

    public final void LIZ(Message msg) {
        C961520b1H c961520b1H;
        InterfaceC1702406ep<InterfaceC1599400rc7> interfaceC1702406epU00;
        InterfaceC1599400rc7 value;
        InterfaceC1162204Zt<C961520b1H> interfaceC1162204ZtS3;
        InterfaceC1702406ep<InterfaceC1599400rc7> interfaceC1702406epU002;
        InterfaceC1599400rc7 value2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtTV;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == Companion.HandlerMessage.UPDATE_COMMENT_MESSAGE_STATE.ordinal()) {
            Iterator<InterfaceC1594020rTR> it = this.a.LIZJ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (it.hasNext()) {
                i2++;
                if (it.next().isHot()) {
                    i3++;
                }
            }
            if (i2 <= 0) {
                c961520b1H = new C961520b1H(0);
            } else {
                c961520b1H = new C961520b1H(i2, i3 / i2);
            }
            this.e = c961520b1H;
            if (i2 < 0 || i2 > this.b.LIZLLL() * 2) {
                int iLIZLLL = (this.b.LIZLLL() * 2) + 1;
                if ((i2 <= this.b.LIZLLL() * 5 && iLIZLLL <= i2) || i2 <= this.b.LIZLLL() * 5) {
                    i = 1;
                } else {
                    i = 2;
                }
            }
            if (this.f != i) {
                InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
                if (interfaceC1583400rCJLJ != null && (interfaceC1702406epU002 = interfaceC1583400rCJLJ.U00()) != null && (value2 = interfaceC1702406epU002.getValue()) != null && (interfaceC1162204ZtTV = value2.tV()) != null) {
                    interfaceC1162204ZtTV.setValue(Integer.valueOf(i));
                }
                this.f = i;
            }
            InterfaceC1583400rCJ interfaceC1583400rCJLJ2 = C1578090r3k.LJ();
            if (interfaceC1583400rCJLJ2 != null && (interfaceC1702406epU00 = interfaceC1583400rCJLJ2.U00()) != null && (value = interfaceC1702406epU00.getValue()) != null && (interfaceC1162204ZtS3 = value.S3()) != null) {
                interfaceC1162204ZtS3.setValue(this.e);
            }
            this.d.sendEmptyMessageDelayed(Companion.HandlerMessage.UPDATE_COMMENT_MESSAGE_STATE.ordinal(), this.c.LIZ);
        }
    }

    public DanmakuStateHelper(C1598390raU delegate, C1598600rap heatController) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(heatController, "heatController");
        this.a = delegate;
        this.b = heatController;
        this.c = new C0IRE();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "DanmakuStateHelper_<init>_handler");
        this.d = transmitHandler;
        this.e = new C961520b1H(0);
    }
}
