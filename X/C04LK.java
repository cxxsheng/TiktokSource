package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.RoomFlowOpt;

/* renamed from: X.04LK, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04LK extends SSettingKey<RoomFlowOpt> {
    public static final C04LK LIZ = new C04LK();

    public C04LK() {
        super("live_enter_room_flow_opt", "优化roomflow框架耗时", new RoomFlowOpt(), new RoomFlowOpt(), true);
    }
}
