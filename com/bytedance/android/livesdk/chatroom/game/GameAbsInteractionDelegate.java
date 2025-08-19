package com.bytedance.android.livesdk.chatroom.game;

import X.AbstractC1554105w0;
import X.C1461740o25;
import X.C1481430oXq;
import X.C1732906jk;
import X.InterfaceC1546405ul;
import X.InterfaceC1554905w8;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.wgamex.gameinvite.WGameInviteControlWidget;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class GameAbsInteractionDelegate {
    public final RoomContext a;
    public final DataCenter b;
    public final LiveMode c;
    public RecyclableWidgetManager d;
    public InterfaceC1554905w8 e;
    public final boolean f;
    public final Lazy g;

    public boolean LIZIZ(AbstractC1554105w0 abstractC1554105w0, C1481430oXq c1481430oXq) {
        return false;
    }

    public final void LIZJ() {
        IMessageManager iMessageManagerLIZLLL = C1461740o25.LIZLLL(this.a);
        if (iMessageManagerLIZLLL != null) {
            iMessageManagerLIZLLL.removeMessageListener((OnMessageListener) this.g.getValue());
        }
    }

    public final void LIZ() {
        IMessageManager iMessageManagerLIZLLL = C1461740o25.LIZLLL(this.a);
        if (iMessageManagerLIZLLL != null) {
            Iterator it = new ArrayList().iterator();
            while (it.hasNext()) {
                iMessageManagerLIZLLL.addMessageListener(((MessageType) it.next()).getIntType(), (OnMessageListener) this.g.getValue());
            }
        }
    }

    public void LIZLLL(View rootView, Bundle bundle) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Room value = this.a.getRoom().getValue();
        if (this.f && !LiveFlavorUtils.isDylite) {
            if (!C1732906jk.LIZ(value, "GameInviteControl") || this.a.isAnchor().getValue().booleanValue()) {
                WGameInviteControlWidget wGameInviteControlWidget = new WGameInviteControlWidget();
                RecyclableWidgetManager recyclableWidgetManager = this.d;
                if (recyclableWidgetManager != null) {
                    recyclableWidgetManager.load(wGameInviteControlWidget);
                    return;
                }
                InterfaceC1554905w8 interfaceC1554905w8 = this.e;
                if (interfaceC1554905w8 == null) {
                    return;
                }
                interfaceC1554905w8.K11(wGameInviteControlWidget, true, false);
            }
        }
    }

    public GameAbsInteractionDelegate(RoomContext roomContext, DataCenter dataCenter, InterfaceC1546405ul fragmentCallback) {
        boolean z;
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(fragmentCallback, "fragmentCallback");
        this.a = roomContext;
        this.b = dataCenter;
        LiveMode streamType = roomContext.getRoom().getValue().getStreamType();
        Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
        this.c = streamType;
        Room value = roomContext.getRoom().getValue();
        if (!value.isD3Room() && !value.isKoiRoom() && !value.isStar()) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 71));
    }
}
