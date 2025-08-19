package X;

import android.content.Context;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0HZ1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HZ1 extends BaseJson implements InterfaceC447160HYp {
    public final Context b;
    public ProcessEnum c;
    public boolean e;
    public int f;
    public C441160HBn g;
    public long a = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public boolean d = true;
    public final AtomicBoolean h = new AtomicBoolean(false);

    public final void LJJ() {
        if (!PushCommonSupport.getInstance().getPushConfigurationService().keepOldInitTimeCost()) {
            LJJI();
        }
    }

    public final void init() {
        boolean z;
        if (this.f == 0) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        if (z) {
            this.c = ProcessEnum.PUSH;
        } else {
            this.c = ProcessEnum.MAIN;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcessManagerService mAllowStartChildProcess is ");
        sb.append(this.d);
        sb.append(" because mDelayStartChildProcessMode is ");
        sb.append(this.f);
        C0HZA.LIZIZ("NON_MAIN_PROCESS_START_CONTROL", StringBuilderCache.release(sb));
    }

    public final void LJJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[initSettingsInternal]mDelayStartChildProcessSettingsModel:");
        sb.append(this.g);
        C0HZA.LIZIZ("ProcessManagerService", StringBuilderCache.release(sb));
        if (this.g == null) {
            C0HZB.LIZIZ().getClass();
            this.g = C0HZB.LIZLLL().LJIIJJI();
            boolean zDepthsInMainProcess = PushServiceManager.get().getIAllianceService().depthsInMainProcess(this.b);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[initSettingsInternal]depthsInMainProcess:");
            sb2.append(zDepthsInMainProcess);
            sb2.append(" mDelayStartChildProcessMode:");
            sb2.append(this.f);
            C0HZA.LIZIZ("ProcessManagerService", StringBuilderCache.release(sb2));
            if (this.f == -1) {
                if (zDepthsInMainProcess) {
                    this.f = 3;
                } else {
                    this.f = this.g.a;
                }
            }
            this.a = this.g.b;
            init();
        }
    }

    public C0HZ1(Context context) {
        this.f = -1;
        this.b = context;
        if (PushCommonSupport.getInstance().getPushConfigurationService().keepOldInitTimeCost()) {
            LJJI();
        }
        if (PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.disableAutoStartChildProcess()) {
            C0HZA.LIZIZ("NON_MAIN_PROCESS_START_CONTROL", "ProcessManagerServiceset mDelayStartChildProcessMode to DELAY_UNTIL_HOST_START because com.bytedance.common.push.interfaze.IPushCommonConfiguration.disableAutoStartChildProcess is true");
            this.f = 3;
        }
        init();
    }
}
