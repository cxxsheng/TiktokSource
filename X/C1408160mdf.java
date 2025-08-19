package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0mdf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408160mdf extends SSettingKey<Integer> {
    public static final C1408160mdf LIZ = new C1408160mdf();

    public C1408160mdf() {
        super("live_upload_led_stage_max_size", "自定LED舞台礼物裁剪完后上传的图片最大大小(KB)，超过则进行尺寸压缩", 60, 60);
    }
}
