package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.0rPL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591480rPL extends SettingKey<C0IQY> {
    public static final C1591480rPL LIZ = new C1591480rPL();

    public C1591480rPL() {
        super("live_ps_monitor_alarm_threshold", "公屏消费链路监控阈值", new C0IQY(PageSessionHandleDelay.DEFAULT, 0.4f, 0.5f, 0.9f, 0.1f), new C0IQY(PageSessionHandleDelay.DEFAULT, 0.4f, 0.5f, 0.9f, 0.1f));
    }
}
