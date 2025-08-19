package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* renamed from: X.0Oss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637590Oss extends SSettingKey<Integer> {
    public static final C637590Oss LIZ = new C637590Oss();

    /* JADX WARN: Illegal instructions before constructor call */
    public C637590Oss() {
        Integer numValueOf = Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
        super("live_broadcast_restart_delay", " 开播重启闹钟延迟", numValueOf, numValueOf);
    }
}
