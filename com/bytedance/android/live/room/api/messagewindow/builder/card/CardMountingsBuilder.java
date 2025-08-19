package com.bytedance.android.live.room.api.messagewindow.builder.card;

import X.C1624890sHE;
import X.C1624940sHJ;
import X.C1624950sHK;
import X.C1624960sHL;
import X.InterfaceC1624110sFy;
import android.content.Context;
import com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CardMountingsBuilder {
    public DataCenter LIZ;
    public Context LIZIZ;
    public Object LIZJ = C1624960sHL.LIZ;
    public int LIZLLL = Integer.MIN_VALUE;
    public MsgWindowPosition LJ = MsgWindowPosition.BOTTOM_RIGHT;
    public final Function1<? super ContainerBuilder, Unit> LJFF = AFLambdaS390S0000000_32.get$arr$(47);
    public Function1<? super C1624890sHE, Unit> LJI = AFLambdaS390S0000000_32.get$arr$(48);
    public final Function1<? super C1624940sHJ, Unit> LJII = AFLambdaS390S0000000_32.get$arr$(49);
    public final Function1<? super C1624950sHK, Unit> LJIIIIZZ = AFLambdaS390S0000000_32.get$arr$(46);

    public static final class ContainerBuilder {
        public final Function0<? extends InterfaceC1624110sFy<?, ?>> LIZ = AFLambdaS330S0000000_32.get$arr$(28);
        public final CardConstraint LIZIZ = new CardConstraint(-2, -2);
    }

    public static void LIZ(CardMountingsBuilder cardMountingsBuilder, DataCenter dataCenter, Object identity, int i, MsgWindowPosition position, int i2) {
        if ((i2 & 16) != 0) {
            position = MsgWindowPosition.BOTTOM_RIGHT;
        }
        cardMountingsBuilder.getClass();
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(position, "position");
        cardMountingsBuilder.LIZ = dataCenter;
        cardMountingsBuilder.LIZJ = identity;
        cardMountingsBuilder.LIZLLL = i;
        cardMountingsBuilder.LIZIZ = null;
        cardMountingsBuilder.LJ = position;
    }
}
