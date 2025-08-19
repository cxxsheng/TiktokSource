package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.ThenKt;

/* renamed from: X.0mxM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420370mxM extends SSettingKey<Boolean> {
    public static final C1420370mxM LIZ = new C1420370mxM();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1420370mxM() {
        boolean z = LiveFlavorUtils.isDouyin;
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean bool = Boolean.TRUE;
        Object objThen = ThenKt.then(boolValueOf, bool);
        Boolean bool2 = Boolean.FALSE;
        super("live_time_schedule_profile", "开播预告_是否外显显示在个人主页的设置项", OtherwiseKt.otherwise(objThen, bool2), OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z), bool), bool2));
    }
}
