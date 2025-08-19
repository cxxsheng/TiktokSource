package X;

import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.game.GameAbsInteractionDelegate;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1553605vv extends GameAbsInteractionDelegate implements Observer<KVData> {
    public View h;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        BroadcastPauseEvent broadcastPauseEvent;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -2135400523 && key.equals("data_broadcast_pause_state") && (broadcastPauseEvent = (BroadcastPauseEvent) kVData.getData()) != null) {
            int i = broadcastPauseEvent.LIZ;
            if (i != 1) {
                if (i == 3) {
                    UIUtils.setViewVisibility(this.h, 0);
                    return;
                }
                return;
            }
            UIUtils.setViewVisibility(this.h, 4);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.game.GameAbsInteractionDelegate
    public final boolean LIZIZ(AbstractC1554105w0 abstractC1554105w0, C1481430oXq c1481430oXq) {
        if (this.c == LiveMode.SCREEN_RECORD && abstractC1554105w0 != null) {
            abstractC1554105w0.LIZ(c1481430oXq);
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.game.GameAbsInteractionDelegate
    public final void LIZLLL(View rootView, Bundle bundle) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LIZLLL(rootView, bundle);
        this.b.observeForever("data_broadcast_pause_state", this);
        Room value = this.a.getRoom().getValue();
        if (this.c == LiveMode.SCREEN_RECORD && value.gameCategoryInfo != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.skq);
            this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
            C1445830ncQ gameCategoryInfo = value.gameCategoryInfo;
            Intrinsics.checkNotNullExpressionValue(gameCategoryInfo, "gameCategoryInfo");
            C1682306ba c1682306ba = new C1682306ba(gameCategoryInfo);
            RecyclableWidgetManager recyclableWidgetManager = this.d;
            if (recyclableWidgetManager != null) {
                recyclableWidgetManager.load(R.id.skq, c1682306ba);
            } else {
                InterfaceC1554905w8 interfaceC1554905w8 = this.e;
                if (interfaceC1554905w8 != null) {
                    interfaceC1554905w8.Uf0(R.id.skq, c1682306ba, true, false);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.s32).setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f06209d));
        }
        if (C07M8.LIZIZ(value)) {
            RecyclableWidgetManager recyclableWidgetManager2 = this.d;
            if (recyclableWidgetManager2 != null) {
                recyclableWidgetManager2.EV(ViewOnClickListenerC1771206pv.class, false, false);
                return;
            }
            InterfaceC1554905w8 interfaceC1554905w82 = this.e;
            if (interfaceC1554905w82 == null) {
                return;
            }
            interfaceC1554905w82.uI0(ViewOnClickListenerC1771206pv.class, true, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1553605vv(RoomContext roomContext, DataCenter dataCenter, InterfaceC1546405ul fragmentCallback) {
        super(roomContext, dataCenter, fragmentCallback);
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(fragmentCallback, "fragmentCallback");
    }
}
