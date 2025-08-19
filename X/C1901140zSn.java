package X;

import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* renamed from: X.0zSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901140zSn implements InterfaceC1879520ytv {
    public final /* synthetic */ InterfaceC1901150zSo LIZ;
    public final /* synthetic */ C1901160zSp LIZIZ;
    public final /* synthetic */ boolean LIZJ;

    @Override // X.InterfaceC1879520ytv
    public final void LIZIZ(AVMusic aVMusic, boolean z) {
        if (z) {
            InterfaceC1901150zSo interfaceC1901150zSo = this.LIZ;
            if (interfaceC1901150zSo != null) {
                interfaceC1901150zSo.LJ();
                return;
            }
            return;
        }
        InterfaceC1901150zSo interfaceC1901150zSo2 = this.LIZ;
        if (interfaceC1901150zSo2 == null) {
            return;
        }
        interfaceC1901150zSo2.LIZ();
    }

    @Override // X.InterfaceC1879520ytv
    public final void LIZ(AVMusic aVMusic, boolean z) {
        if (z) {
            C1901160zSp c1901160zSp = this.LIZIZ;
            c1901160zSp.getClass();
            c1901160zSp.LJFF = System.currentTimeMillis() - c1901160zSp.LIZLLL;
            C1901160zSp c1901160zSp2 = this.LIZIZ;
            c1901160zSp2.getClass();
            CreativeMonitorExperiment.LJII("tool_performance_ai_clip", new ALambdaS921S0100000_37(c1901160zSp2, 453));
            InterfaceC1901150zSo interfaceC1901150zSo = this.LIZ;
            if (interfaceC1901150zSo != null) {
                interfaceC1901150zSo.LJI();
            }
        } else {
            InterfaceC1901150zSo interfaceC1901150zSo2 = this.LIZ;
            if (interfaceC1901150zSo2 != null) {
                interfaceC1901150zSo2.LIZLLL();
            }
        }
        if (this.LIZJ) {
            this.LIZIZ.LIZIZ = aVMusic;
        }
    }

    public C1901140zSn(InterfaceC1901150zSo interfaceC1901150zSo, C1901160zSp c1901160zSp, boolean z) {
        this.LIZ = interfaceC1901150zSo;
        this.LIZIZ = c1901160zSp;
        this.LIZJ = z;
    }
}
