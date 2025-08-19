package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.05rf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1527205rf extends SSettingKey<Boolean> {
    public static final C1527205rf LIZ = new C1527205rf();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1527205rf() {
        boolean z = LiveFlavorUtils.isDouyin;
        super("douyin_ktv_voice_volume_adjust_enable", "抖音k歌主播端是否允许人声调节", Boolean.valueOf(z), Boolean.valueOf(z));
    }
}
