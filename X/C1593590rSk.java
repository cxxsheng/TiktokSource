package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593590rSk implements InterfaceC1593330rSK {
    public static final C1593590rSk LIZIZ = new C1593590rSk();
    public static final int LIZJ = C1621630sBy.LIZJ(new SettingKey<Integer>() { // from class: X.04Tf
    }.getValue().intValue());
    public static final int LIZLLL = C1621630sBy.LIZJ(new SettingKey<Integer>() { // from class: X.04Te
    }.getValue().intValue());

    @Override // X.InterfaceC1593410rSS
    public final String LIZLLL() {
        return "DanmuGameHeightAdjust";
    }

    @Override // X.InterfaceC1593330rSK
    public final boolean LIZJ(LiveRoomEnvStateHolder roomStatus) {
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        return roomStatus.LJJIII();
    }

    @Override // X.InterfaceC1593330rSK
    public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
        int i3;
        int i4;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtZk1;
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        if (PadConfigUtils.LIZ()) {
            i3 = (int) C1593700rSv.LIZJ;
        } else {
            C1593530rSe.A.getClass();
            i3 = C1593530rSe.G;
        }
        if (PadConfigUtils.LIZ()) {
            i4 = LIZLLL;
        } else {
            i4 = LIZJ;
        }
        if (room.isLiveTypeAudio()) {
            C1593530rSe.A.getClass();
            C1593530rSe c1593530rSeLIZ = C061G.LIZ();
            if (c1593530rSeLIZ != null && (interfaceC1162204ZtZk1 = c1593530rSeLIZ.Zk1()) != null) {
                interfaceC1162204ZtZk1.setValue(new C1598090ra0(i4 + i3 + C1593530rSe.C, 1));
            }
        }
        return new C1593310rSI(i4, i3, 12);
    }
}
