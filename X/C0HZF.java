package X;

import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.push.interfaze.IPushCommonConfiguration;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.0HZF, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HZF {
    public boolean LIZ;
    public int LIZIZ;
    public long LIZJ;

    public C0HZF() {
        IPushCommonConfiguration iPushCommonConfiguration;
        PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
        this.LIZ = false;
        if (pushCommonConfiguration != null && (iPushCommonConfiguration = pushCommonConfiguration.mIPushCommonConfiguration) != null) {
            this.LIZ = iPushCommonConfiguration.defaultEnableUnDuplicateMessage();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use default UnDuplicateMessage:");
            sb.append(this.LIZ);
            C0HZA.LIZIZ("UnDuplicateSettingsModel", StringBuilderCache.release(sb));
        }
        this.LIZIZ = CameraPositionSearchWaitTime.DEFAULT;
        this.LIZJ = 24L;
    }
}
