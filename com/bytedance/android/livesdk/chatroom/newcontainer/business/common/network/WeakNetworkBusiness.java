package com.bytedance.android.livesdk.chatroom.newcontainer.business.common.network;

import X.C04Q7;
import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import X.C274200Ai7;
import X.InterfaceC935240aKt;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.network.WeakNetworkBusiness;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdkapi.feed.LoadMoreTrigger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class WeakNetworkBusiness extends C04Q7<LiveContext> {
    public C1161304Zk b;
    public final C274200Ai7 c = new InterfaceC935240aKt() { // from class: X.0Ai7
        @Override // X.InterfaceC935240aKt
        public final void LIZIZ(int i, int i2) {
            final C271670Ae2 c271670Ae2;
            final C271890AeO c271890AeO;
            C1161304Zk c1161304Zk = this.a.b;
            AbstractC272200Aet abstractC272200Aet = null;
            if (c1161304Zk != null) {
                c271670Ae2 = (C271670Ae2) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
            } else {
                c271670Ae2 = null;
            }
            C1161304Zk c1161304Zk2 = this.a.b;
            if (c1161304Zk2 != null) {
                c271890AeO = (C271890AeO) c1161304Zk2.LIZIZ("RoomSessionTaskConst_live_room_container_data");
            } else {
                c271890AeO = null;
            }
            if (c271670Ae2 != null && c271670Ae2.LIZJ != null) {
                if (c271670Ae2 != null) {
                    abstractC272200Aet = c271670Ae2.LIZJ;
                }
                if ((abstractC272200Aet instanceof DrawRoomListProvider) && i > i2 && i2 <= 2) {
                    if (ThreadMethodProxy.currentThread().getId() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId()) {
                        C271570Ads.LIZLLL(c271890AeO, c271670Ae2, this.a.b, false, LoadMoreTrigger.PAGE_END_STRATEGY_TRIGGER.getSource());
                        return;
                    }
                    Handler handlerLIZIZ = GlobalHandler.LIZIZ();
                    final WeakNetworkBusiness weakNetworkBusiness = this.a;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0Ai6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1161304Zk c1161304Zk3;
                            C271670Ae2 c271670Ae22 = c271670Ae2;
                            if (c271670Ae22 != null && c271670Ae22.LIZJ != null && (c271670Ae22.LIZJ instanceof DrawRoomListProvider) && (c1161304Zk3 = weakNetworkBusiness.b) != null && ((InterfaceC272730Afk) c1161304Zk3.LIZ(InterfaceC272730Afk.class)).ft()) {
                                C271570Ads.LIZLLL(c271890AeO, c271670Ae2, weakNetworkBusiness.b, false, LoadMoreTrigger.PAGE_END_STRATEGY_TRIGGER.getSource());
                            }
                        }
                    });
                }
            }
        }
    };

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (containerLifecycle != null) {
            C04QA.LIZ(containerLifecycle, new ALambdaS837S0100000_6(this, 187));
            C04QA.LIZLLL(containerLifecycle, new ALambdaS837S0100000_6(this, 188));
            return null;
        }
        return null;
    }
}
