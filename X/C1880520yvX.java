package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback;
import com.ss.android.vesdk.VEUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.0yvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880520yvX extends AbstractTarotTask<C1879630yu6> {
    public static volatile String LIZLLL;
    public final String LIZJ;

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final String LIZLLL() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1880520yvX(AbstractTarotTask dependencyTask) {
        super(dependencyTask);
        Intrinsics.checkNotNullParameter(dependencyTask, "dependencyTask");
        this.LIZJ = "ImagePreDecodeFirstMediaTask";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Bitmap LJI(C1880570yvc c1880570yvc) throws JSONException, InterruptedException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        C2317371Fga.LJ();
        VEUtils.getVideoFrames(c1880570yvc.toString(), new int[]{0}, new InterfaceC1760420vnp() { // from class: X.0Gkx
            /* JADX WARN: Type inference failed for: r1v0, types: [T, android.graphics.Bitmap] */
            @Override // X.InterfaceC1760420vnp
            public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                objectRef.element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                countDownLatch.countDown();
                return false;
            }
        });
        countDownLatch.await();
        return (Bitmap) objectRef.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final X.C1880220yv3 r9) {
        /*
            r8 = this;
            r2 = r9
            java.lang.Integer r0 = r2.LIZJ
            if (r0 == 0) goto Le
            int r1 = r0.intValue()
            r0 = 63
            if (r1 != r0) goto Le
            return
        Le:
            long r6 = java.lang.System.currentTimeMillis()
            boolean r0 = com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2.LIZ()
            r1 = 0
            if (r0 == 0) goto L62
            java.lang.String r0 = r2.LIZ
            com.ss.android.ugc.aweme.album.importpipeline.TarotV2 r0 = X.C0QZ8.LIZLLL(r0)
            if (r0 == 0) goto L7b
            X.0yvg r0 = r0.LIZLLL()
            if (r0 == 0) goto L7b
            java.util.ArrayList<X.0yvc> r0 = r0.LIZ
            if (r0 == 0) goto L7b
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0yvc r3 = (X.C1880570yvc) r3
        L31:
            if (r3 == 0) goto L7b
            java.lang.String r4 = r3.toString()
            java.lang.String r0 = X.C1880520yvX.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer$Companion r0 = com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer.Companion
            com.ss.android.ugc.aweme.services.composer.editor.FirstFrameUltraBmpData r0 = r0.getFirstFrameUltraBmpData()
            android.graphics.Bitmap r0 = r0.getBitmap()
            if (r0 != 0) goto L61
        L4b:
            com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer$Companion r1 = com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer.Companion
            java.lang.String r0 = "image_pre_decode_2"
            r1.clearFirstFrameUltraBitmap(r0)
            java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getIOExecutor()
            X.0yvY r1 = new X.0yvY
            r5 = r8
            r1.<init>()
            r0.execute(r1)
            X.C1880520yvX.LIZLLL = r4
        L61:
            return
        L62:
            java.lang.String r0 = r2.LIZ
            com.ss.android.ugc.aweme.album.importpipeline.Tarot r0 = X.C676230QXq.LIZLLL(r0)
            if (r0 == 0) goto L7b
            X.0yvg r0 = r0.LIZLLL()
            if (r0 == 0) goto L7b
            java.util.ArrayList<X.0yvc> r0 = r0.LIZ
            if (r0 == 0) goto L7b
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0yvc r3 = (X.C1880570yvc) r3
            goto L31
        L7b:
            X.C1880520yvX.LIZLLL = r1
            com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer$Companion r1 = com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer.Companion
            java.lang.String r0 = "image_pre_decode_1"
            r1.clearFirstFrameUltraBitmap(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1880520yvX.LJFF(X.0yv3):void");
    }

    public final void LJ(C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3, TaskCallback taskCallback) {
        try {
            LJFF(c1880220yv3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.tas.ima.ima108", "decim", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ().LIZIZ(c1880290yvA, e);
            taskCallback.onFailure(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask, X.InterfaceC1880260yv7
    public final void LIZ(final TaskCallback<C1879630yu6> taskCallback, final C1880290yvA taskContext, final C1880220yv3 pipelineContext) {
        C1880610yvg c1880610yvgLIZLLL;
        C1880610yvg c1880610yvgLIZLLL2;
        Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        super.LIZ(taskCallback, taskContext, pipelineContext);
        if (EnableTarotV2.LIZ()) {
            TarotV2 tarotV2LIZLLL = C0QZ8.LIZLLL(pipelineContext.LIZ);
            if (tarotV2LIZLLL != null && (c1880610yvgLIZLLL2 = tarotV2LIZLLL.LIZLLL()) != null) {
                c1880610yvgLIZLLL2.LIZJ(new InterfaceC1880560yvb() { // from class: X.0yvZ
                    @Override // X.InterfaceC1880560yvb
                    public final void LIZ(ArrayList<C1880570yvc> selectedMedias) {
                        Intrinsics.checkNotNullParameter(selectedMedias, "selectedMedias");
                        C1880290yvA c1880290yvA = taskContext;
                        if (c1880290yvA.LIZLLL == null) {
                            return;
                        }
                        this.LJ(c1880290yvA, pipelineContext, taskCallback);
                    }
                });
                return;
            }
            return;
        }
        Tarot tarotLIZLLL = C676230QXq.LIZLLL(pipelineContext.LIZ);
        if (tarotLIZLLL == null || (c1880610yvgLIZLLL = tarotLIZLLL.LIZLLL()) == null) {
            return;
        }
        c1880610yvgLIZLLL.LIZJ(new InterfaceC1880560yvb() { // from class: X.0yva
            @Override // X.InterfaceC1880560yvb
            public final void LIZ(ArrayList<C1880570yvc> selectedMedias) {
                Intrinsics.checkNotNullParameter(selectedMedias, "selectedMedias");
                C1880290yvA c1880290yvA = taskContext;
                if (c1880290yvA.LIZLLL == null) {
                    return;
                }
                this.LJ(c1880290yvA, pipelineContext, taskCallback);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final void LIZJ(TaskCallback<C1879630yu6> taskCallback, C1879630yu6 c1879630yu6, int i, C1880290yvA taskContext, C1880220yv3 pipelineContext) {
        Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        if (c1879630yu6 != null) {
            LJ(taskContext, pipelineContext, taskCallback);
            taskCallback.onResult(i, c1879630yu6);
        }
    }
}
