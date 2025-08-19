package X;

import com.bytedance.jarvis.core.config.PackedMonitorConfig;
import com.bytedance.jarvis.core.scene.monitor.ANRRiskMonitorConfig;
import com.bytedance.jarvis.core.scene.monitor.ContinuousDropMonitorConfig;
import com.bytedance.jarvis.core.scene.monitor.ScreenRecordMonitorConfig;
import com.bytedance.jarvis.cpu.CpuMonitorConfig;
import com.bytedance.jarvis.experiencemap.UserExpMapMonitorConfig;
import com.bytedance.jarvis.memory.monitor.MemMonitorConfig;
import com.bytedance.jarvis.scene.AnrMonitorConfig;
import com.bytedance.jarvis.scene.AppStartMonitorConfig;
import com.bytedance.jarvis.scene.FeedbackMonitorConfig;
import com.bytedance.jarvis.scene.GeneralMonitorConfig;
import com.bytedance.jarvis.scene.MainThreadSlowGCMonitorConfig;
import com.bytedance.jarvis.scene.SpikeAllocationMonitorConfig;
import com.bytedance.jarvis.scene.SpikeCPUTimeMonitorConfig;
import com.bytedance.jarvis.scene.VideoPlayMonitorConfig;
import com.bytedance.jarvis.trace.binder.BinderMonitorConfig;
import com.bytedance.jarvis.trace.fps.JankFrameMonitorConfig;
import com.bytedance.jarvis.trace.fps.JankMessageMonitorConfig;
import com.bytedance.jarvis.trace.fps.expmap.FpsMonitorConfig;
import com.bytedance.jarvis.trace.lock.LockMonitorConfig;
import com.bytedance.jarvis.trace.message.MessageMonitorConfig;
import com.bytedance.jarvis.trace.metrics.MetricsMonitorConfig;
import com.bytedance.jarvis.trace.stack.SamplingMonitorConfig;

/* renamed from: X.0ioN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1261040ioN {
    public final boolean LIZ;
    public boolean LIZIZ;
    public BinderMonitorConfig LIZJ;
    public LockMonitorConfig LIZLLL;
    public CpuMonitorConfig LJ;
    public MemMonitorConfig LJFF;
    public SamplingMonitorConfig LJI;
    public MessageMonitorConfig LJII;
    public JankFrameMonitorConfig LJIIIIZZ;
    public FpsMonitorConfig LJIIIZ;
    public JankMessageMonitorConfig LJIIJ;
    public AnrMonitorConfig LJIIJJI;
    public AppStartMonitorConfig LJIIL;
    public UserExpMapMonitorConfig LJIILIIL;
    public GeneralMonitorConfig LJIILJJIL;
    public VideoPlayMonitorConfig LJIILL;
    public MetricsMonitorConfig LJIILLIIL;
    public FeedbackMonitorConfig LJIIZILJ;
    public SpikeAllocationMonitorConfig LJIJ;
    public MainThreadSlowGCMonitorConfig LJIJI;
    public SpikeCPUTimeMonitorConfig LJIJJ;
    public ScreenRecordMonitorConfig LJIJJLI;
    public ContinuousDropMonitorConfig LJIL;
    public ANRRiskMonitorConfig LJJ;

    public C1261040ioN() {
    }

    public C1261040ioN(PackedMonitorConfig packedMonitorConfig) {
        if (packedMonitorConfig != null) {
            this.LIZJ = packedMonitorConfig.binderMonitorConfig;
            this.LIZLLL = packedMonitorConfig.lockMonitorConfig;
            this.LJ = packedMonitorConfig.cpuConfig;
            this.LJFF = packedMonitorConfig.memConfig;
            this.LJI = packedMonitorConfig.samplingMonitorConfig;
            this.LJII = packedMonitorConfig.messageMonitorConfig;
            this.LIZ = packedMonitorConfig.preciseClock;
            this.LJIIIIZZ = packedMonitorConfig.jankFrameMonitorConfig;
            this.LJIIIZ = packedMonitorConfig.fpsMonitorConfig;
            this.LJIIJ = packedMonitorConfig.jankMessageMonitorConfig;
            this.LJIIJJI = packedMonitorConfig.anrMonitorConfig;
            this.LJIIL = packedMonitorConfig.appStartMonitorConfig;
            this.LJIILIIL = packedMonitorConfig.userExpMapMonitorConfig;
            this.LJIILJJIL = packedMonitorConfig.generalMonitorConfig;
            this.LJIILL = packedMonitorConfig.videoPlayMonitorConfig;
            this.LJIILLIIL = packedMonitorConfig.metricsMonitorConfig;
            this.LJIIZILJ = packedMonitorConfig.feedbackMonitorConfig;
            this.LJIJ = packedMonitorConfig.spikeAllocationMonitorConfig;
            this.LJIJI = packedMonitorConfig.mainThreadSlowGCMonitorConfig;
            this.LJIJJ = packedMonitorConfig.spikeCPUTimeMonitorConfig;
            this.LJIL = packedMonitorConfig.continuousDropMonitorConfig;
            this.LJIJJLI = packedMonitorConfig.screenRecordMonitorConfig;
            this.LJJ = packedMonitorConfig.anrRiskMonitorConfig;
        }
    }
}
