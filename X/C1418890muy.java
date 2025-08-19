package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.0muy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418890muy {
    public static final Long LIZ;
    public static int LIZIZ;

    static {
        Long lValueOf = Long.valueOf(PageSessionHandleDelay.DEFAULT);
        LIZ = (Long) new SettingKey("live_comment_entry_expose_report_delay_ms", "", lValueOf, lValueOf).getValue();
    }
}
