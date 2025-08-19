package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.04Wn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1153804Wn extends SSettingKey<Boolean> {
    public static final C1153804Wn LIZ = new C1153804Wn();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1153804Wn() {
        boolean z;
        boolean z2 = LiveFlavorUtils.isDylite;
        if (!z2 && LiveFlavorUtils.isDouyin) {
            z = true;
        } else {
            z = false;
        }
        super("lynx_custom_report_add_biz", "custom report 是否加bizTag", Boolean.valueOf(z), Boolean.valueOf(!z2 && LiveFlavorUtils.isDouyin));
    }
}
