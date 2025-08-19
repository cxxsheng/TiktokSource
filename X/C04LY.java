package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.04LY, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04LY extends SSettingKey<Boolean> {
    public static final C04LY LIZ = new C04LY();

    /* JADX WARN: Illegal instructions before constructor call */
    public C04LY() {
        Boolean bool = Boolean.TRUE;
        super("link_interact_stream_background_opt_enable", "连麦触发停止和恢复拉流逻辑是否不区分前后台", bool, bool);
    }
}
