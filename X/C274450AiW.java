package X;

import Y.AConsumerS272S0200000_6;
import Y.ARunnableS344S0100000_6;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.backroom.LiveBackRoomStackManager;
import com.bytedance.android.livesdk.config.VS_ROOM_DRAWER_CONFIG;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdkapi.eventbus.VSCameraChangeEvent;
import com.bytedance.android.livesdkapi.eventbus.VSJumpCameraEventKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.0AiW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274450AiW extends C04Q7<LiveContext> {
    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk c1161304Zk) {
        ((C04JT) c1161304Zk.LIZ(C04JT.class)).registerRxBus(VSCameraChangeEvent.class, new AConsumerS272S0200000_6(c1161304Zk, this, 14));
        return null;
    }

    public void onVSJumpCameraEvent(C1161304Zk c1161304Zk, VSCameraChangeEvent vSCameraChangeEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSCameraChangeEvent: ");
        sb.append(vSCameraChangeEvent.toString());
        sb.append(", enable_camera_jump_back:");
        VS_ROOM_DRAWER_CONFIG vs_room_drawer_config = VS_ROOM_DRAWER_CONFIG.INSTANCE;
        sb.append(vs_room_drawer_config.getValue().getEnableCameraJumpBack());
        ALogger.i("LiveSessionVsBusiness", StringBuilderCache.release(sb));
        if (!vs_room_drawer_config.getValue().getEnableCameraJumpBack()) {
            ALogger.e("LiveSessionVsBusiness", "camera jump back not enable");
            return;
        }
        if (TextUtils.equals(vSCameraChangeEvent.getTo().getBackSource(), "jump_source_room_back")) {
            ALogger.e("LiveSessionVsBusiness", "camera jump back from backController");
            return;
        }
        if (!vSCameraChangeEvent.getTo().getShouldPushBackStack()) {
            Lazy lazy = LiveBackRoomStackManager.LIZ;
            Bundle bundleLIZIZ = LiveBackRoomStackManager.LIZLLL(c1161304Zk.LJIIJJI).LIZIZ();
            if (bundleLIZIZ != null) {
                long j = bundleLIZIZ.getLong("live.intent.extra.ITEM_ID", 0L);
                RoomContext roomContextVo1 = RoomContext.vo1();
                if (roomContextVo1 != null && j == roomContextVo1.getRoom().getValue().getId()) {
                    C271890AeO c271890AeO = (C271890AeO) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_container_data");
                    ALogger.i("LiveSessionVsBusiness", "clear back stack");
                    C0B2A c0b2a = c271890AeO.LJIILJJIL;
                    if (c0b2a != null) {
                        ObjectAnimator objectAnimator = c0b2a.LJI;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        c271890AeO.LJIILJJIL.LJIIIZ(true);
                    }
                    LiveBackRoomStackManager.LIZ(c1161304Zk.LJIIJJI);
                    return;
                }
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putAll(c1161304Zk.LJIILJJIL);
        InterfaceC275220Ajl currentFragment = ((InterfaceC272500AfN) c1161304Zk.LIZ(InterfaceC272500AfN.class)).getCurrentFragment();
        if (currentFragment != null && currentFragment.getFragment() != null) {
            int i = bundle.getInt("live.intent.extra.ITEM_TYPE", 1);
            if (i == 1 || i == 15 || i == 14) {
                VSJumpCameraEventKt.applyCameraEvent(bundle, vSCameraChangeEvent.getTo());
                bundle.putString("extra_live_new_room_back_source", vSCameraChangeEvent.getTo().getBackSource());
                Bundle bundle2 = new Bundle();
                VSJumpCameraEventKt.applyCameraEvent(bundle2, vSCameraChangeEvent.getFrom());
                ((InterfaceC272850Afw) c1161304Zk.LIZ(InterfaceC272850Afw.class)).G6(bundle, bundle2);
                c1161304Zk.LJIJI.postDelayed(new ARunnableS344S0100000_6(c1161304Zk, 25), 500L);
            }
        }
    }
}
