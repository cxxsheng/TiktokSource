package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.04LV, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04LV extends SSettingKey<Boolean> {
    public static final C04LV LIZ = new C04LV();

    /* JADX WARN: Illegal instructions before constructor call */
    public C04LV() {
        Boolean bool = Boolean.TRUE;
        super("enable_inject_room_engine", "是否允许往RoomContext中注入RoomEngine，供外部业务监听直播间事件", bool, bool);
    }
}
