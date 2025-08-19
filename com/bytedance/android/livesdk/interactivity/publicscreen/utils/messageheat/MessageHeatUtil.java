package com.bytedance.android.livesdk.interactivity.publicscreen.utils.messageheat;

import X.AbstractC1587520rIx;
import X.C1587420rIn;
import X.C1588430rKQ;
import X.C1590180rNF;
import X.C1590190rNG;
import X.C1590200rNH;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MessageHeatUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(350));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(349));
    public static final C1590200rNH LIZJ = new C1590200rNH(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 0, 0}));

    public static C1590190rNG LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C1590190rNG) value;
    }

    public static C1590180rNF LIZJ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C1590180rNF) value;
    }

    @JvmStatic
    public static final String LIZIZ(AbstractC1587520rIx<?> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof C1588430rKQ) {
            return ((C1588430rKQ) message).LJJIJIIJI.LJFF().name();
        }
        if (message instanceof C1587420rIn) {
            IRoomMessage iRoomMessage = (IRoomMessage) message.LIZIZ;
            if (iRoomMessage != null) {
                return iRoomMessage.getBizScene();
            }
            return null;
        }
        T t2 = message.LIZIZ;
        if (t2 != 0) {
            return t2.getMessageMethod();
        }
        return null;
    }
}
