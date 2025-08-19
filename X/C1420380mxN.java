package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.ThenKt;

/* renamed from: X.0mxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420380mxN extends SSettingKey<Boolean> {
    public static final C1420380mxN LIZ = new C1420380mxN();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1420380mxN() {
        Boolean boolValueOf = Boolean.valueOf(LiveFlavorUtils.isDouyin);
        Boolean bool = Boolean.TRUE;
        super("live_check_computer_live_capability", "抖火电脑直播白名单审核开关", (Boolean) OtherwiseKt.otherwise(ThenKt.then(boolValueOf, bool), Boolean.FALSE), bool);
    }
}
