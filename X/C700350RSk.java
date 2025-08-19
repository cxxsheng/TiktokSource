package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.DuetAEC;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS7S0120000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700350RSk {
    public final FragmentActivity LIZ;
    public final ICaptureSessionProtoService LIZIZ;
    public final C0R6J LIZJ;
    public final InterfaceC694570R6e LIZLLL;
    public final ObjectContainer LJ;
    public boolean LJFF;
    public Effect LJI;
    public int LJII;
    public String LJIIIIZZ;
    public final InterfaceC687550QrG LJIIIZ;
    public final ShortVideoContext LJIIJ;
    public final Lazy LJIIJJI;

    public final void LIZ(int i, Effect effect) {
        DuetContext duetContext = ((C694390R5m) C0R63.LIZJ(this.LJ, this.LIZ).get(C694390R5m.class)).a.b.s;
        duetContext.j = C700390RSo.LIZ(i, effect);
        duetContext.o = C700440RSt.LIZLLL(effect);
        duetContext.p = i;
    }

    public C700350RSk(FragmentActivity activity, ICaptureSessionService captureService, C0R6J videoRecorder, C694560R6d recordDuetLayoutContext, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(captureService, "captureService");
        Intrinsics.checkNotNullParameter(videoRecorder, "videoRecorder");
        Intrinsics.checkNotNullParameter(recordDuetLayoutContext, "recordDuetLayoutContext");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = activity;
        this.LIZIZ = captureService;
        this.LIZJ = videoRecorder;
        this.LIZLLL = recordDuetLayoutContext;
        this.LJ = diContainer;
        this.LJII = -1;
        this.LJIIIZ = (InterfaceC687550QrG) diContainer.LJII(null, InterfaceC687550QrG.class);
        this.LJIIJ = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 451));
        ObjectContainerExtensionsKt.LIZIZ(diContainer, InterfaceC700400RSp.class, new ALambdaS900S0100000_16(this, 432));
        if (!DuetAEC.LIZ()) {
            C1G59.LIZJ(C1339120kqJ.LIZIZ, "disable duet aec listener headset");
        } else {
            C700720RTv.LIZ(new C0RTE(new C0RTF() { // from class: X.0RSn
                @Override // X.C0RTF
                public final void LIZ(boolean z) {
                    if (DuetAEC.LIZ()) {
                        C700350RSk c700350RSk = this.LIZ;
                        String str = c700350RSk.LJIIIIZZ;
                        if (str != null && FileUtils.LIZJ(str)) {
                            c700350RSk.LIZIZ.getMediaController().LJJIJIL(str, true);
                        }
                        C700350RSk c700350RSk2 = this.LIZ;
                        c700350RSk2.getClass();
                        CreativeMonitorExperiment.LJII("earphone_connect", new ALambdaS7S0120000_16(c700350RSk2, z, false, 1));
                    }
                }

                @Override // X.C0RTF
                public final void LIZIZ(boolean z) {
                    if (DuetAEC.LIZ()) {
                        this.LIZ.LIZIZ.getMediaController().LJJJJLL();
                        C700350RSk c700350RSk = this.LIZ;
                        c700350RSk.getClass();
                        CreativeMonitorExperiment.LJII("earphone_connect", new ALambdaS7S0120000_16(c700350RSk, z, true, 1));
                    }
                }
            }));
            C700720RTv.LIZIZ(activity);
        }
    }
}
