package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.paas.HostInfoPresenter;

/* renamed from: X.0mda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408110mda extends SSettingKey<String> {
    public static final C1408110mda LIZ = new C1408110mda();

    public C1408110mda() {
        super("live_broadcast_task_list_url", HostInfoPresenter.INSTANCE.getBroadcastTaskUrl(), "主播任务列表地址");
    }
}
