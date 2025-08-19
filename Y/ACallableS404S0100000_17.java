package Y;

import X.C0S1H;
import X.C0S4B;
import X.C0S4E;
import X.C0S8I;
import X.C0S8M;
import X.C0SD1;
import X.C0SEB;
import X.C0SFS;
import X.C0SXI;
import X.C0TKB;
import X.C1FEY;
import X.C2200071Aws;
import X.C2268221DjV;
import X.C500380Jd3;
import X.C540660L2f;
import X.C715310Ruw;
import X.C719950S5u;
import X.C721580SCb;
import X.C727580SZd;
import X.C733310Sis;
import X.C738590SrO;
import X.InterfaceC730860Sev;
import X.InterfaceC732900SiD;
import X.InterfaceC738570SrM;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.poi.content.PoiImageEditingActivity;
import com.ss.android.ugc.aweme.scheduler.PublishLifecycleRegistry;
import com.ss.android.ugc.aweme.shortvideo.edit.ImageEditingActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.pin.PinHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.ChooseCoverActivity;
import com.ss.android.ugc.aweme.test.TestRootScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleWorkerComponent;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.cutvideo.AdvancedEditComponent;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEUtils;
import dmt.av.video.SingleImageCoverBitmapData;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ACallableS404S0100000_17 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        C0SD1.LIZLLL(((PoiImageEditingActivity) aCallableS404S0100000_17.l0).o);
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        C0SD1.LIZLLL(((TestRootScene) aCallableS404S0100000_17.l0).A);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        C0SD1.LIZLLL(((ImageEditingActivity) aCallableS404S0100000_17.l0).p);
        return Unit.INSTANCE;
    }

    public static final Object call$20(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        ((C733310Sis) aCallableS404S0100000_17.l0).LJIIIIZZ = true;
        return Unit.INSTANCE;
    }

    public static final Object call$23(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        C0S1H c0s1h = ((C0S4B) aCallableS404S0100000_17.l0).c;
        if (c0s1h != null) {
            c0s1h.LJIILL();
            return null;
        }
        return null;
    }

    public static final Object call$5(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        ((PinHelper) aCallableS404S0100000_17.l0).LJII = true;
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        C0S1H c0s1h = (C0S1H) aCallableS404S0100000_17.l0;
        int i = ChooseCoverActivity.i;
        if (c0s1h != null) {
            c0s1h.LJIILL();
            return null;
        }
        return null;
    }

    public static final Object call$11(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper pinHelper = (com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper) aCallableS404S0100000_17.l0;
        pinHelper.LJII = true;
        pinHelper.LJFF.e.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        return new VEImagePublishEditPresenter(new PublishLifecycleRegistry(), VideoPublishEditModelExt.LJJLIIIJJI((VideoPublishEditModel) aCallableS404S0100000_17.l0), false, 12);
    }

    public static final Object call$15(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        C0S1H c0s1h = ((AdvancedEditComponent) aCallableS404S0100000_17.l0).u.LIZ.LIZ;
        if (c0s1h != null) {
            c0s1h.LJFF();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        final C733310Sis c733310Sis = (C733310Sis) aCallableS404S0100000_17.l0;
        c733310Sis.LJIIIIZZ = false;
        c733310Sis.LIZIZ.LJJLIIIJILLIZJL(0, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, new InterfaceC730860Sev() { // from class: X.0Sir
            @Override // X.InterfaceC730860Sev
            public final void LIZ(int i) {
                C0SWY c0swy;
                C0SFO c0sfo;
                InfoStickerBizModel infoStickerBizModel;
                if (c733310Sis.LIZ.invoke().booleanValue()) {
                    c733310Sis.LIZIZ.LIZ(100);
                }
                C733310Sis c733310Sis2 = c733310Sis;
                c733310Sis2.LIZIZ.LJZI(c733310Sis2.LJ, c733310Sis2.LJFF, c733310Sis2.LIZJ.invoke());
                C733310Sis c733310Sis3 = c733310Sis;
                C733480Sj9 c733480Sj9 = c733310Sis3.LJI;
                if (c733480Sj9 != null && (c0sfo = c733480Sj9.L) != null && (infoStickerBizModel = c0sfo.LIZIZ) != null) {
                    infoStickerBizModel.setPin(true);
                }
                C733480Sj9 c733480Sj92 = c733310Sis3.LJI;
                if (c733480Sj92 != null && (c0swy = c733310Sis3.LJII) != null) {
                    c0swy.LIZIZ(c733480Sj92);
                }
                C733310Sis c733310Sis4 = c733310Sis;
                c733310Sis4.LIZIZ.LJIJ(c733310Sis4.LJIIJ, c733310Sis4.LIZJ.invoke());
            }
        }, c733310Sis.LIZJ.invoke());
        return Unit.INSTANCE;
    }

    public static final Object call$21(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        C0S4E c0s4e = (C0S4E) aCallableS404S0100000_17.l0;
        InterfaceC732900SiD interfaceC732900SiD = c0s4e.a;
        if (interfaceC732900SiD != null) {
            interfaceC732900SiD.LJJLIIIJLJLI(c0s4e.e.invoke());
            return null;
        }
        return null;
    }

    public static final Object call$4(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        final PinHelper pinHelper = (PinHelper) aCallableS404S0100000_17.l0;
        pinHelper.LJII = false;
        pinHelper.LIZIZ.LLIZLLLIL(0, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, new InterfaceC730860Sev() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.pin.PinHelper$onPinFinish$ret$1
            @Override // X.InterfaceC730860Sev
            public final void LIZ(int i) {
                PinHelper pinHelper2 = pinHelper;
                C2200071Aws c2200071Aws = pinHelper2.LIZ;
                if (c2200071Aws != null && c2200071Aws.j) {
                    pinHelper2.LIZIZ.play();
                }
                PinHelper pinHelper3 = pinHelper;
                C715310Ruw.LIZLLL("", pinHelper3.LIZIZ, new ALambdaS490S0200000_17(pinHelper3, new ByteBuffer[1], 76));
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        C0SXI c0sxi = (C0SXI) aCallableS404S0100000_17.l0;
        return C727580SZd.LIZ(c0sxi.LJJII.getCompileVideoWidth(), c0sxi.LJJII.getCompileVideoHeight(), c0sxi.LJIIJ.c);
    }

    public static final Object call$10(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper pinHelper = (com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper) aCallableS404S0100000_17.l0;
        pinHelper.LJII = false;
        pinHelper.LJFF.e.setValue(Boolean.FALSE);
        final com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper pinHelper2 = (com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper) aCallableS404S0100000_17.l0;
        pinHelper2.LIZIZ.LLIZLLLIL(0, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, new InterfaceC730860Sev() { // from class: com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper$onPinFinish$ret$1
            @Override // X.InterfaceC730860Sev
            public final void LIZ(int i) {
                PinHelper pinHelper3 = pinHelper2;
                C2200071Aws c2200071Aws = pinHelper3.LIZ;
                if (c2200071Aws != null && c2200071Aws.j) {
                    pinHelper3.LIZIZ.play();
                }
                PinHelper pinHelper4 = pinHelper2;
                C0SEB.LIZ("", pinHelper4.LIZIZ, new ALambdaS490S0200000_17(pinHelper4, new ByteBuffer[1], 110));
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        AVPerformance aVPerformance = AVPerformance.a;
        aVPerformance.step("av_video_publish_first_frame", "compileStickersStart");
        C0S8I.LIZ(((EditRootScene) aCallableS404S0100000_17.l0).LLLJIL(), (C0S8M) ((EditRootScene) aCallableS404S0100000_17.l0).i.getValue());
        aVPerformance.step("av_video_publish_first_frame", "compileStickersEnd");
        return null;
    }

    public static final Object call$17(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        AVPerformance aVPerformance = AVPerformance.a;
        aVPerformance.step("av_video_publish_first_frame", "compileStickersStart");
        C0S8I.LIZ(((EditRootScene) aCallableS404S0100000_17.l0).LLLJIL(), (C0S8M) ((EditRootScene) aCallableS404S0100000_17.l0).i.getValue());
        aVPerformance.step("av_video_publish_first_frame", "compileStickersEnd");
        return null;
    }

    public static final Object call$22(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        String editPath;
        Throwable th = new Throwable("refresh");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewItemView, FileExist, ");
        ImageEditBean data = ((C721580SCb) aCallableS404S0100000_17.l0).getData();
        if (data != null) {
            editPath = data.getEditPath();
        } else {
            editPath = null;
        }
        sb.append(new File(editPath).exists());
        String strRelease = StringBuilderCache.release(sb);
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(th, strRelease);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS404S0100000_17 aCallableS404S0100000_17) throws InterruptedException {
        SingleImageCoverBitmapData singleImageCoverBitmapData;
        C0S1H c0s1h = (C0S1H) ((VEVideoPublishEditActivity) aCallableS404S0100000_17.l0).f12406J.Ll().getValue();
        if (c0s1h != null && (singleImageCoverBitmapData = ((VEVideoPublishEditActivity) aCallableS404S0100000_17.l0).r.singleImageCoverBitmapData) != null) {
            singleImageCoverBitmapData.exportOriginBitmapToLocal(c0s1h);
            return null;
        }
        return null;
    }

    public static final Object call$0(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        if (((C0SFS) aCallableS404S0100000_17.l0).LIZIZ.isEmpty()) {
            return null;
        }
        C0SFS c0sfs = (C0SFS) aCallableS404S0100000_17.l0;
        int i = 0;
        for (Object obj : c0sfs.LIZIZ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            Bitmap bitmapLIZ = C540660L2f.LIZ(str, C0SFS.LJFF);
            if (bitmapLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) c0sfs.LJ.getValue());
                sb.append("image_");
                sb.append(System.currentTimeMillis());
                sb.append(".jpg");
                String strRelease = StringBuilderCache.release(sb);
                C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strRelease));
                c0sfs.LIZLLL.add(new C719950S5u("", i, str, strRelease));
            }
            i = i2;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS404S0100000_17 aCallableS404S0100000_17) {
        C0SXI c0sxi = (C0SXI) aCallableS404S0100000_17.l0;
        Bitmap bitmapLJJI = c0sxi.LJIJ.LJJI();
        if ((Lists.notEmpty(c0sxi.LJIIJ.LIZIZ()) || c0sxi.LJIL.LJFF()) && bitmapLJJI != null) {
            Bitmap bitmapLIZ = C727580SZd.LIZ(bitmapLJJI.getWidth(), bitmapLJJI.getHeight(), c0sxi.LJIIJ.c);
            if (bitmapLIZ != null) {
                Canvas canvas = new Canvas(bitmapLJJI);
                canvas.drawBitmap(bitmapLIZ, 0.0f, 0.0f, (Paint) null);
                canvas.save();
                C540660L2f.LJI(bitmapLIZ);
            }
        }
        return bitmapLJJI;
    }

    public static final Object call$13(ACallableS404S0100000_17 aCallableS404S0100000_17) throws InterruptedException {
        InterfaceC738570SrM interfaceC738570SrM;
        C738590SrO.LIZJ.LJIIJ("request subtitle - extractAudio start");
        final InfiniSubtitleWorkerComponent infiniSubtitleWorkerComponent = (InfiniSubtitleWorkerComponent) aCallableS404S0100000_17.l0;
        infiniSubtitleWorkerComponent.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LIZ);
        sb.append("output.aac");
        final String path = new File(StringBuilderCache.release(sb)).getPath();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        C0TKB c0tkbLJIIJJI = C2268221DjV.LIZ().LJIIJJI();
        Intrinsics.checkNotNull(path);
        String creationId = infiniSubtitleWorkerComponent.getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        String strLJIIZILJ = infiniSubtitleWorkerComponent.t0().x0().getEditor().LIZ.LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "store(...)");
        c0tkbLJIIJJI.LJIJJ(path, creationId, strLJIIZILJ, new INLEListenerCompile() { // from class: X.0SrL
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
            public final void onCompileProgress(float f) {
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
            public final void onCompileDone() {
                C716190RwM.LIZJ.LIZ("compile audio success");
                infiniSubtitleWorkerComponent.j = path;
                countDownLatch.countDown();
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
            public final void onCompileError(int i, int i2, float f, String str) {
                C716190RwM c716190RwM = C716190RwM.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("compile audio error: ");
                sb2.append(i);
                sb2.append(" msg : ");
                sb2.append(str);
                c716190RwM.LJ(StringBuilderCache.release(sb2));
                countDownLatch.countDown();
            }
        });
        countDownLatch.await(40000L, TimeUnit.MILLISECONDS);
        String str = infiniSubtitleWorkerComponent.j;
        if ((str == null || str.length() == 0 || VEUtils.checkAudioFile(infiniSubtitleWorkerComponent.j) != 0) && (interfaceC738570SrM = infiniSubtitleWorkerComponent.l) != null) {
            interfaceC738570SrM.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$18(Y.ACallableS404S0100000_17 r8) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS404S0100000_17.call$18(Y.ACallableS404S0100000_17):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0550  */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$6(Y.ACallableS404S0100000_17 r25) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS404S0100000_17.call$6(Y.ACallableS404S0100000_17):java.lang.Object");
    }

    public ACallableS404S0100000_17(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
