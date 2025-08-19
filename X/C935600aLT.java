package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.performance.task.LiveAtlasTaskConfig;

/* renamed from: X.0aLT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935600aLT extends SSettingKey<LiveAtlasTaskConfig> {
    public static final C935600aLT LIZ = new C935600aLT();

    public C935600aLT() {
        super("live_atlas_task_schedule_opt", "直播任务调度配置", new LiveAtlasTaskConfig(), new LiveAtlasTaskConfig());
    }
}
