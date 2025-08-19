package X;

import android.os.Build;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0Ojk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631930Ojk extends SSettingKey<Boolean> {
    public static final C631930Ojk LIZ = new C631930Ojk();

    /* JADX WARN: Illegal instructions before constructor call */
    public C631930Ojk() {
        boolean z;
        if (Build.VERSION.SDK_INT > 29) {
            z = true;
        } else {
            z = false;
        }
        super("live_interaction_fragment_add", "在Android10及以下版本是否同步：修复Android11黑屏花屏将添加fragment的方式从show换成了add", Boolean.valueOf(z), Boolean.TRUE);
    }
}
