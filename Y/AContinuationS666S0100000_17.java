package Y;

import X.C0S1H;
import X.C0SH4;
import X.C0SXI;
import X.C0T1R;
import X.C0UCM;
import X.C540660L2f;
import X.C712410RqG;
import X.C714470Rta;
import X.C715310Ruw;
import X.C715980Rw1;
import X.C716000Rw3;
import X.C744010T0i;
import X.InterfaceC739700StB;
import android.graphics.Bitmap;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.editSticker.compile.TextStickerCompileResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.tools.ktv.utils.ReverberationDownloader;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.vesdk.LoudnessDetectResult;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AContinuationS666S0100000_17 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            default:
                return null;
        }
    }

    public AContinuationS666S0100000_17(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$3(AContinuationS666S0100000_17 aContinuationS666S0100000_17, Task task) {
        C715980Rw1 c715980Rw1 = (C715980Rw1) aContinuationS666S0100000_17.l0;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        c715980Rw1.s = ((Boolean) result).booleanValue();
        ((C715980Rw1) aContinuationS666S0100000_17.l0).LJIILLIIL(true);
        return Unit.INSTANCE;
    }

    public static final Object then$6(AContinuationS666S0100000_17 aContinuationS666S0100000_17, Task task) {
        C0SH4 c0sh4 = (C0SH4) aContinuationS666S0100000_17.l0;
        if (c0sh4 != null) {
            if (task == null) {
                c0sh4.LIZ(null);
            } else {
                c0sh4.LIZ(task.getResult());
                return null;
            }
        }
        return null;
    }

    public static final Object then$7(AContinuationS666S0100000_17 aContinuationS666S0100000_17, Task task) {
        if (ReverberationDownloader.LIZIZ == 2) {
            ((InterfaceC739700StB) aContinuationS666S0100000_17.l0).LIZ(ReverberationDownloader.LIZJ);
        } else {
            ((InterfaceC739700StB) aContinuationS666S0100000_17.l0).onFail();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS666S0100000_17 aContinuationS666S0100000_17, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.getResult() != null) {
            return new TextStickerCompileResult(((C744010T0i) aContinuationS666S0100000_17.l0).LJIIJJI(), (C0T1R) task.getResult());
        }
        return null;
    }

    public static final Object then$1(AContinuationS666S0100000_17 aContinuationS666S0100000_17, Task task) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aContinuationS666S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        if (!task.isCancelled() && !task.isFaulted() && !TextUtils.isEmpty((CharSequence) task.getResult())) {
            vEVideoPublishEditActivity.r.getShareModel().setSourceInfo((String) task.getResult());
            return null;
        }
        return null;
    }

    public static final Object then$2(AContinuationS666S0100000_17 aContinuationS666S0100000_17, Task task) {
        C0SXI c0sxi = (C0SXI) aContinuationS666S0100000_17.l0;
        c0sxi.getClass();
        if (task.isFaulted()) {
            return Boolean.FALSE;
        }
        if (task.getResult() != null) {
            boolean zLJII = C540660L2f.LJII(100, Bitmap.CompressFormat.JPEG, (Bitmap) task.getResult(), new File(c0sxi.LIZLLL.getOutputFile()));
            C540660L2f.LJI((Bitmap) task.getResult());
            return Boolean.valueOf(zLJII);
        }
        return Boolean.FALSE;
    }

    public static final Object then$4(AContinuationS666S0100000_17 aContinuationS666S0100000_17, Task task) {
        boolean z;
        C0UCM c0ucmLJIIJ = ((C716000Rw3) aContinuationS666S0100000_17.l0).LJIIJ();
        ((C716000Rw3) aContinuationS666S0100000_17.l0).getClass();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.VOICE;
        if (((C716000Rw3) aContinuationS666S0100000_17.l0).LJJJI() && !((Boolean) task.getResult()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        c0ucmLJIIJ.cl(optimizeEditToolbarLocalPosition, z);
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS666S0100000_17 aContinuationS666S0100000_17, Task task) {
        LoudnessDetectResult loudnessDetectResult;
        LoudnessDetectResult[] loudnessDetectResultArr = (LoudnessDetectResult[]) task.getResult();
        if (loudnessDetectResultArr != null && (loudnessDetectResult = loudnessDetectResultArr[0]) != null && loudnessDetectResult.result == 0) {
            final double d = loudnessDetectResult.peakLoudness;
            final double d2 = loudnessDetectResult.avgLoudness;
            VEVideoEditor vEVideoEditor = (VEVideoEditor) aContinuationS666S0100000_17.l0;
            C0S1H c0s1hLJIJI = vEVideoEditor.LJIJI();
            final VEVideoEditor vEVideoEditor2 = (VEVideoEditor) aContinuationS666S0100000_17.l0;
            C715310Ruw.LIZIZ(vEVideoEditor, "VEVideoEditor.addBalanceFilterWithDetect", c0s1hLJIJI, new Function1<C712410RqG, Unit>() { // from class: dmt.av.video.editorfactory.VEVideoEditor$addBalanceFilterWithDetect$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C712410RqG c712410RqG) {
                    String uuid;
                    C712410RqG editorPro = c712410RqG;
                    Intrinsics.checkNotNullParameter(editorPro, "editorPro");
                    NLETrack nLETrackLJJJJI = editorPro.LIZ.LJIIIZ().LJJJJI("AudioTrackType", "BGM");
                    if (nLETrackLJJJJI != null && (uuid = nLETrackLJJJJI.getUUID()) != null) {
                        VEVideoEditor vEVideoEditor3 = vEVideoEditor2;
                        double d3 = d;
                        double d4 = d2;
                        C714470Rta c714470Rta = vEVideoEditor3.LJIIJ;
                        Intrinsics.checkNotNull(c714470Rta);
                        VEVideoEditor.LIZ(uuid, c714470Rta.LJII, d3, d4, editorPro);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }
}
