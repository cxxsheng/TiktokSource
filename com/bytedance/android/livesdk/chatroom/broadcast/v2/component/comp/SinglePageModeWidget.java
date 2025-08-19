package com.bytedance.android.livesdk.chatroom.broadcast.v2.component.comp;

import X.C0BUW;
import X.C1420630mxm;
import X.C1453030no2;
import X.C1453610noy;
import X.InterfaceC1453760npD;
import X.InterfaceC638270Oty;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes25.dex */
public final class SinglePageModeWidget extends C0BUW {
    public final String b = "SinglePageModeWidget";
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 656));

    @Override // X.C0BUW, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        if (((Boolean) this.c.getValue()).booleanValue()) {
            IHostVerify iHostVerify = (IHostVerify) ServiceManager.getService(IHostVerify.class);
            if (iHostVerify != null) {
                iHostVerify.safeRegisterOnCreate(this, this);
            }
            IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
            if (iRoomService != null) {
                iRoomService.setLiveCurType(3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            r2 = this;
            super.onResume()
            X.0no2 r1 = r2.a
            if (r1 != 0) goto L45
            r0 = 0
        L8:
            X.0nj2 r0 = (X.InterfaceC1449930nj2) r0
            if (r0 == 0) goto L43
            boolean r0 = r0.LLJILLL()
            r1 = 1
            if (r0 != r1) goto L43
        L13:
            kotlin.Lazy r0 = r2.c
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L42
            if (r1 == 0) goto L42
            java.lang.Boolean r0 = X.C672700QKb.LIZIZ()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L42
            java.lang.String r1 = r2.b
            java.lang.String r0 = "onResume setLiveType = 3"
            com.bytedance.android.live.core.log.ALogger.e(r1, r0)
            java.lang.Class<com.bytedance.android.live.room.IRoomService> r0 = com.bytedance.android.live.room.IRoomService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.room.IRoomService r1 = (com.bytedance.android.live.room.IRoomService) r1
            if (r1 == 0) goto L42
            r0 = 3
            r1.setLiveCurType(r0)
        L42:
            return
        L43:
            r1 = 0
            goto L13
        L45:
            java.lang.Class<X.0nj2> r0 = X.InterfaceC1449930nj2.class
            X.0Oty r0 = r1.LJ(r0, r2)
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.broadcast.v2.component.comp.SinglePageModeWidget.onResume():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStop() {
        /*
            r5 = this;
            super.onStop()
            X.0no2 r4 = r5.a
            r3 = 1
            r2 = 0
            if (r4 == 0) goto L47
            X.0noF r0 = r4.e
            if (r0 == 0) goto L47
            boolean r0 = r0.LIZ
            if (r0 != r3) goto L47
            r1 = 1
        L12:
            java.lang.Class<X.0nj2> r0 = X.InterfaceC1449930nj2.class
            X.0Oty r0 = r4.LJ(r0, r5)
        L18:
            X.0nj2 r0 = (X.InterfaceC1449930nj2) r0
            if (r0 == 0) goto L45
            boolean r0 = r0.LLJILLL()
            if (r0 != r3) goto L45
        L22:
            if (r1 == 0) goto L44
            if (r3 == 0) goto L44
            java.lang.Boolean r0 = X.C672700QKb.LIZIZ()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L44
            java.lang.String r1 = r5.b
            java.lang.String r0 = "onStop setLiveType = 0"
            com.bytedance.android.live.core.log.ALogger.e(r1, r0)
            java.lang.Class<com.bytedance.android.live.room.IRoomService> r0 = com.bytedance.android.live.room.IRoomService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.room.IRoomService r0 = (com.bytedance.android.live.room.IRoomService) r0
            if (r0 == 0) goto L44
            r0.setLiveCurType(r2)
        L44:
            return
        L45:
            r3 = 0
            goto L22
        L47:
            r1 = 0
            if (r4 != 0) goto L12
            r0 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.broadcast.v2.component.comp.SinglePageModeWidget.onStop():void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvnet(C1420630mxm c1420630mxm) {
        InterfaceC638270Oty interfaceC638270OtyLJ;
        int i;
        HashMap<String, String> map;
        ALogger.i(this.b, "receive LiveRestartEvent");
        C1453030no2 c1453030no2 = this.a;
        Boolean boolValueOf = null;
        if (c1453030no2 == null) {
            interfaceC638270OtyLJ = null;
        } else {
            interfaceC638270OtyLJ = c1453030no2.LJ(C1453610noy.class, this);
        }
        C1453610noy c1453610noy = (C1453610noy) interfaceC638270OtyLJ;
        if (c1453610noy != null && c1453610noy.g != null) {
            String str = c1453610noy.e;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleUserVerifyResult event = ");
            if (c1420630mxm != null) {
                i = c1420630mxm.LIZ;
            } else {
                i = 0;
            }
            sb.append(i);
            sb.append("  agree = ");
            if (c1420630mxm != null) {
                boolValueOf = Boolean.valueOf(c1420630mxm.LIZIZ);
            }
            sb.append(boolValueOf);
            ALogger.i(str, StringBuilderCache.release(sb));
            IHostVerify iHostVerify = (IHostVerify) ServiceManager.getService(IHostVerify.class);
            if (iHostVerify == null || (map = iHostVerify.getVerifyParams()) == null) {
                map = new HashMap<>();
            }
            if (c1420630mxm != null && c1420630mxm.LIZ == 1 && c1420630mxm.LIZIZ) {
                map.put("live_agreement", ProfileManager.VERSION);
                map.put("live_answer", ProfileManager.VERSION);
            }
            InterfaceC1453760npD interfaceC1453760npD = c1453610noy.g;
            if (interfaceC1453760npD != null) {
                interfaceC1453760npD.LJJLJ(map);
            }
        }
    }
}
