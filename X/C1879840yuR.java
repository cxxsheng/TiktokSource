package X;

import X.C1108550eqQ;
import X.C1879610yu4;
import X.C1879650yu8;
import X.C1879840yuR;
import X.C1880220yv3;
import X.C2255171D8m;
import X.C756160Ted;
import X.InterfaceC1880350yvG;
import android.graphics.Bitmap;
import android.graphics.Color;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.image.FilePickColorTask$handleResult$2;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.property.PinchCanvasSwitch;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yuR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879840yuR extends AbstractTarotTask<C1879630yu6> {
    public final String LIZJ;

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final String LIZLLL() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1879840yuR(C1880520yvX dependencyTask) {
        super(dependencyTask);
        Intrinsics.checkNotNullParameter(dependencyTask, "dependencyTask");
        this.LIZJ = "PickColorTask";
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final void LIZJ(final TaskCallback<C1879630yu6> taskCallback, C1879630yu6 c1879630yu6, final int i, final C1880290yvA taskContext, final C1880220yv3 pipelineContext) {
        final C1879630yu6 c1879630yu62 = c1879630yu6;
        Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        if (c1879630yu62 != null) {
            if (PinchCanvasSwitch.LIZ()) {
                DefaultSchedules.LIZJ().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.album.importpipeline.tasks.image.FilePickColorTask$handleResult$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        this.a.LIZIZ().LIZJ(taskContext);
                        try {
                            String string = taskContext.LIZ.LIZ.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            C756160Ted c756160Ted = c1879630yu62.LIZIZ;
                            C1879610yu4 c1879610yu4 = C1879610yu4.LIZ;
                            if (!c756160Ted.LJIIL) {
                                z = true;
                            } else {
                                z = false;
                            }
                            Bitmap bitmapLIZIZ = C1879610yu4.LIZIZ(c756160Ted.LIZ, string, c756160Ted.LIZIZ, c756160Ted.LIZLLL, z, c756160Ted.LJIILIIL);
                            if (bitmapLIZIZ == null) {
                                bitmapLIZIZ = c1879610yu4.LIZ(string);
                            }
                            ((C1879650yu8) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService()).getClass();
                            FamiliarToolsToolsServiceImpl.LJIIIZ().LJFF();
                            C2255171D8m c2255171D8m = C2255171D8m.LIZ;
                            Intrinsics.checkNotNull(bitmapLIZIZ);
                            int[] iArrLJII = c2255171D8m.LJII(bitmapLIZIZ, false);
                            C1879840yuR c1879840yuR = this.a;
                            ArrayList arrayList = new ArrayList(iArrLJII.length);
                            for (int i2 : iArrLJII) {
                                float[] fArr = new float[3];
                                Color.colorToHSV(i2, fArr);
                                c1879840yuR.getClass();
                                if (fArr[2] > 0.8f || fArr[1] <= 0.0f) {
                                    float f = fArr[1];
                                    if (f == 0.0f) {
                                        fArr[2] = 0.5f;
                                    } else if (f > 0.0f) {
                                        fArr[1] = f + 0.3f;
                                        fArr[2] = 0.8f;
                                    }
                                }
                                fArr[1] = Math.min(fArr[1], 0.6f);
                                fArr[2] = Math.min(fArr[2], 0.4f);
                                arrayList.add(Integer.valueOf(Color.HSVToColor(fArr)));
                            }
                            c1879630yu62.LJIIIZ(TuplesKt.to(arrayList.get(0), arrayList.get(1)));
                            this.a.LIZIZ().LIZLLL(taskContext);
                            TransmitHandler transmitHandler = C1108550eqQ.LIZ;
                            this.a.getClass();
                            this.a.getClass();
                            C1108550eqQ.LIZ(new AnonymousClass1(taskCallback), 0.3f, 0.3f);
                            taskCallback.onResult(i, c1879630yu62);
                            C1880220yv3 c1880220yv3 = pipelineContext;
                            InterfaceC1880350yvG interfaceC1880350yvG = c1880220yv3.LJFF;
                            if (interfaceC1880350yvG != null) {
                                interfaceC1880350yvG.LIZ(c1880220yv3, this.a.LIZJ);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.tas.ima.FilePickColorTask$handleResult$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            this.a.LIZIZ().LIZIZ(taskContext, e);
                            taskCallback.onResult(i, c1879630yu62);
                        }
                    }

                    /* renamed from: com.ss.android.ugc.aweme.album.importpipeline.tasks.image.FilePickColorTask$handleResult$1$1, reason: invalid class name */
                    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Float, Unit> {
                        public AnonymousClass1(Object obj) {
                            super(1, obj, TaskCallback.class, "onProgressUpdate", "onProgressUpdate(F)V", 0);
                        }

                        public final void invoke(float f) {
                            ((TaskCallback) this.receiver).onProgressUpdate(f);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                            invoke(f.floatValue());
                            return Unit.INSTANCE;
                        }
                    }
                });
                return;
            }
            TransmitHandler transmitHandler = C1108550eqQ.LIZ;
            C1108550eqQ.LIZ(new FilePickColorTask$handleResult$2(taskCallback), 0.3f, 0.3f);
            taskCallback.onResult(i, c1879630yu62);
            InterfaceC1880350yvG interfaceC1880350yvG = pipelineContext.LJFF;
            if (interfaceC1880350yvG == null) {
                return;
            }
            interfaceC1880350yvG.LIZIZ(pipelineContext, this.LIZJ);
        }
    }
}
