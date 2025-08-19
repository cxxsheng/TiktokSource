package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.C07NN;
import X.C07OT;
import X.C07PA;
import X.C07U5;
import X.C1536305t8;
import X.C1572805z1;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C1635900sYz;
import X.C17R1;
import X.InterfaceC1162204Zt;
import X.InterfaceC1525905rS;
import X.InterfaceC1540405tn;
import X.InterfaceC1558805wl;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.config.LIVE_PAID_LIVE_ENABLE_LINKMIC;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.vivo.push.BuildConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PaidLiveCompositeWidget extends MiddlewareRoomWidget implements Observer<KVData> {
    public InterfaceC1540405tn a;
    public InterfaceC1558805wl b;
    public PaidSceneState c;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final View fm0() {
        InterfaceC1558805wl interfaceC1558805wl = this.b;
        if (interfaceC1558805wl != null) {
            return interfaceC1558805wl.fm0();
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.a = null;
        this.b = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1162204Zt<PaidSceneState> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<PaidSceneState> interfaceC1162204ZtAl12;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        this.b = C1572805z1.LJI(getComponentContext());
        runWithRoomEntered(new ALambdaS887S0100000_3(this, 503));
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observeForever("cmd_widget_loaded", this);
        }
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.isAudiencePortrait() && LIVE_PAID_LIVE_ENABLE_LINKMIC.INSTANCE.getValue().booleanValue()) {
            C07PA c07paLIZLLL = C07NN.LIZLLL(this.dataCenter);
            C07U5 c07u5Rg = c07paLIZLLL.rg(PaidSceneEnum.PAID_ROOM);
            if (c07u5Rg != null && (interfaceC1162204ZtAl12 = c07u5Rg.al1()) != null) {
                Ig(interfaceC1162204ZtAl12.getValue());
                ((InterfaceC918970Zue) interfaceC1162204ZtAl12.onValueChanged().observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, BuildConfig.VERSION_CODE), 271));
            }
            C07U5 c07u5Rg2 = c07paLIZLLL.rg(PaidSceneEnum.SUBSCRIBE_ROOM);
            if (c07u5Rg2 != null && (interfaceC1162204ZtAl1 = c07u5Rg2.al1()) != null) {
                Ig(interfaceC1162204ZtAl1.getValue());
                ((InterfaceC918970Zue) interfaceC1162204ZtAl1.onValueChanged().observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 505), 271));
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        DataCenter dataCenter;
        C17R1 c17r1LJFF;
        InterfaceC1525905rS interfaceC1525905rSW21;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0() && kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1836833765 && key.equals("cmd_widget_loaded") && C1536305t8.LIZ(kVData) && (dataCenter = this.dataCenter) != null && (c17r1LJFF = C1635900sYz.LJFF()) != null && (interfaceC1525905rSW21 = c17r1LJFF.w21()) != null) {
            interfaceC1525905rSW21.LIZ(new C07OT(dataCenter));
        }
    }

    public final void Ig(PaidSceneState paidSceneState) {
        View viewYg1;
        View viewBm0;
        Room room;
        View viewAp;
        View viewJ01;
        View viewCz0;
        PaidSceneState paidSceneState2;
        View viewYg12;
        View viewBm02;
        View viewAp2;
        View viewJ012;
        View viewCz02;
        Room room2;
        DataCenter dataCenter;
        View viewFm0;
        InterfaceC1558805wl interfaceC1558805wl;
        InterfaceC1558805wl interfaceC1558805wl2;
        View viewYg13;
        View viewBm03;
        Room room3;
        View viewFm02;
        InterfaceC1558805wl interfaceC1558805wl3;
        InterfaceC1558805wl interfaceC1558805wl4;
        InterfaceC1558805wl interfaceC1558805wl5;
        View viewAp3;
        View viewJ013;
        View viewCz03;
        if (paidSceneState == null) {
            return;
        }
        boolean z = true;
        if (paidSceneState.isTempWatchEnd() && ((paidSceneState2 = this.c) == null || !Intrinsics.areEqual(paidSceneState2.getName(), paidSceneState.getName()) || ((dataCenter = this.dataCenter) == null || (room3 = DataCenterExtensionsKt.room(dataCenter)) == null || !room3.isLiveTypeAudio() ? !(((viewFm0 = fm0()) == null || viewFm0.getVisibility() != 0) && (((interfaceC1558805wl = this.b) == null || (viewBm03 = interfaceC1558805wl.bm0()) == null || viewBm03.getVisibility() != 0) && ((interfaceC1558805wl2 = this.b) == null || (viewYg13 = interfaceC1558805wl2.yg1()) == null || viewYg13.getVisibility() != 0))) : !(((viewFm02 = fm0()) == null || viewFm02.getVisibility() != 0) && (((interfaceC1558805wl3 = this.b) == null || (viewCz03 = interfaceC1558805wl3.Cz0()) == null || viewCz03.getVisibility() != 0) && (((interfaceC1558805wl4 = this.b) == null || (viewJ013 = interfaceC1558805wl4.j01()) == null || viewJ013.getVisibility() != 0) && ((interfaceC1558805wl5 = this.b) == null || (viewAp3 = interfaceC1558805wl5.ap()) == null || viewAp3.getVisibility() != 0))))))) {
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 == null || (room2 = DataCenterExtensionsKt.room(dataCenter2)) == null || !room2.isLiveTypeAudio()) {
                z = false;
            }
            if (z) {
                View viewFm03 = fm0();
                if (viewFm03 != null) {
                    viewFm03.setVisibility(8);
                }
                InterfaceC1558805wl interfaceC1558805wl6 = this.b;
                if (interfaceC1558805wl6 != null && (viewCz02 = interfaceC1558805wl6.Cz0()) != null) {
                    viewCz02.setVisibility(8);
                }
                InterfaceC1558805wl interfaceC1558805wl7 = this.b;
                if (interfaceC1558805wl7 != null && (viewJ012 = interfaceC1558805wl7.j01()) != null) {
                    viewJ012.setVisibility(8);
                }
                InterfaceC1558805wl interfaceC1558805wl8 = this.b;
                if (interfaceC1558805wl8 != null && (viewAp2 = interfaceC1558805wl8.ap()) != null) {
                    viewAp2.setVisibility(8);
                }
                DataCenter dataCenter3 = this.dataCenter;
                if (dataCenter3 != null) {
                    dataCenter3.lambda$put$1("paid_live_hidden_link_multi_view", Boolean.TRUE);
                }
            } else {
                View viewFm04 = fm0();
                if (viewFm04 != null) {
                    viewFm04.setVisibility(8);
                }
                InterfaceC1558805wl interfaceC1558805wl9 = this.b;
                if (interfaceC1558805wl9 != null && (viewBm02 = interfaceC1558805wl9.bm0()) != null) {
                    viewBm02.setVisibility(8);
                }
                InterfaceC1558805wl interfaceC1558805wl10 = this.b;
                if (interfaceC1558805wl10 != null && (viewYg12 = interfaceC1558805wl10.yg1()) != null) {
                    viewYg12.setVisibility(8);
                }
                DataCenter dataCenter4 = this.dataCenter;
                if (dataCenter4 != null) {
                    dataCenter4.lambda$put$1("paid_live_hidden_link_multi_view", Boolean.TRUE);
                }
            }
            this.c = paidSceneState;
            return;
        }
        if (!paidSceneState.hasFullRight()) {
            return;
        }
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null && (room = DataCenterExtensionsKt.room(dataCenter5)) != null && room.isLiveTypeAudio()) {
            View viewFm05 = fm0();
            if (viewFm05 != null) {
                viewFm05.setVisibility(0);
            }
            InterfaceC1558805wl interfaceC1558805wl11 = this.b;
            if (interfaceC1558805wl11 != null && (viewCz0 = interfaceC1558805wl11.Cz0()) != null) {
                viewCz0.setVisibility(0);
            }
            InterfaceC1558805wl interfaceC1558805wl12 = this.b;
            if (interfaceC1558805wl12 != null && (viewJ01 = interfaceC1558805wl12.j01()) != null) {
                viewJ01.setVisibility(0);
            }
            InterfaceC1558805wl interfaceC1558805wl13 = this.b;
            if (interfaceC1558805wl13 != null && (viewAp = interfaceC1558805wl13.ap()) != null) {
                viewAp.setVisibility(0);
            }
            DataCenter dataCenter6 = this.dataCenter;
            if (dataCenter6 != null) {
                dataCenter6.lambda$put$1("paid_live_hidden_link_multi_view", Boolean.FALSE);
            }
        } else {
            View viewFm06 = fm0();
            if (viewFm06 != null) {
                viewFm06.setVisibility(0);
            }
            InterfaceC1558805wl interfaceC1558805wl14 = this.b;
            if (interfaceC1558805wl14 != null && (viewBm0 = interfaceC1558805wl14.bm0()) != null) {
                viewBm0.setVisibility(0);
            }
            InterfaceC1558805wl interfaceC1558805wl15 = this.b;
            if (interfaceC1558805wl15 != null && (viewYg1 = interfaceC1558805wl15.yg1()) != null) {
                viewYg1.setVisibility(0);
            }
            DataCenter dataCenter7 = this.dataCenter;
            if (dataCenter7 != null) {
                dataCenter7.lambda$put$1("paid_live_hidden_link_multi_view", Boolean.FALSE);
            }
        }
        this.c = paidSceneState;
    }
}
