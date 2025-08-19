package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.message.LiveByteLinkConfig;

/* renamed from: X.1DGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257241DGl extends SSettingKey<LiveByteLinkConfig> {
    public static final C2257241DGl LIZ = new C2257241DGl();

    public C2257241DGl() {
        super("live_bytelink_config", "直播ByteLink开关", new LiveByteLinkConfig(), new LiveByteLinkConfig());
    }
}
