package X;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.publish.SkipExtractCoverCanvasCoverEditSizeSwitch;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.util.PublishExtractCoverManager;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.io.FileOutputStream;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Tdn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755640Tdn<T> implements SingleOnSubscribe {
    public final /* synthetic */ VideoPublishEditModel LIZ;
    public final /* synthetic */ String LIZIZ;

    public C755640Tdn(VideoPublishEditModel videoPublishEditModel, String str) {
        this.LIZ = videoPublishEditModel;
        this.LIZIZ = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.graphics.Bitmap] */
    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter<String> it) throws Throwable {
        boolean zLIZJ;
        String str;
        T t2;
        Intrinsics.checkNotNullParameter(it, "it");
        CanvasVideoData canvasVideoData = this.LIZ.canvasVideoData;
        Throwable th = null;
        if (canvasVideoData != null) {
            String strFirstPath = canvasVideoData.firstPath();
            boolean z = true;
            if (strFirstPath != null && strFirstPath.length() != 0) {
                if (this.LIZ.getCoverPublishModel().getEffectTextModel().getHasCoverText()) {
                    Lazy lazy = SkipExtractCoverCanvasCoverEditSizeSwitch.LIZ;
                    Bitmap bitmap = (T) C542850LAq.LIZJ(strFirstPath, ((Number) lazy.getValue()).intValue(), ((Number) lazy.getValue()).intValue(), 4, Bitmap.Config.RGB_565, false);
                    if (bitmap != 0) {
                        if (this.LIZ.getCoverPublishModel().getEffectTextModel().getHasCoverText()) {
                            StickerItemModel textSticker = this.LIZ.getCoverPublishModel().getEffectTextModel().getTextSticker();
                            if (textSticker != null) {
                                str = textSticker.path;
                            } else {
                                str = null;
                            }
                            if (str != null && str.length() != 0) {
                                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                objectRef.element = bitmap;
                                try {
                                    int width = bitmap.getWidth();
                                    Pair<Integer, Integer> pairLIZJ = C527300KfN.LIZJ(str);
                                    if (bitmap.getWidth() <= bitmap.getHeight() || pairLIZJ.getSecond().intValue() <= pairLIZJ.getFirst().intValue()) {
                                        z = false;
                                    }
                                    if (pairLIZJ.getFirst().intValue() != 0 && pairLIZJ.getSecond().intValue() != 0 && z) {
                                        Bitmap bitmapLIZIZ = C527300KfN.LIZIZ(width, (int) ((width * pairLIZJ.getSecond().intValue()) / pairLIZJ.getFirst().floatValue()), str);
                                        T t3 = bitmap;
                                        if (bitmapLIZIZ != null) {
                                            Bitmap bitmapLIZ = C557480Lmx.LIZ(bitmap, bitmapLIZIZ);
                                            t3 = bitmap;
                                            if (bitmapLIZ != null) {
                                                t3 = (T) bitmapLIZ;
                                            }
                                        }
                                        C540660L2f.LJI(bitmapLIZIZ);
                                        t2 = t3;
                                    } else {
                                        Bitmap bitmapLIZIZ2 = C527300KfN.LIZIZ(width, bitmap.getHeight(), str);
                                        T t4 = bitmap;
                                        if (bitmapLIZIZ2 != null) {
                                            Bitmap bitmapLIZIZ3 = C557480Lmx.LIZIZ(bitmap, bitmapLIZIZ2);
                                            t4 = bitmap;
                                            if (bitmapLIZIZ3 != null) {
                                                t4 = (T) bitmapLIZIZ3;
                                            }
                                        }
                                        C540660L2f.LJI(bitmapLIZIZ2);
                                        t2 = t4;
                                    }
                                    objectRef.element = t2;
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.uti.cov16", "mer", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                                }
                                bitmap = (T) ((Bitmap) objectRef.element);
                            }
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(this.LIZIZ);
                        try {
                            zLIZJ = bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                            CloseableKt.closeFinally(fileOutputStream, null);
                        } finally {
                        }
                    }
                    it.onError(PublishExtractCoverManager.LoadCoverError.CanvasPhotoCoverCopyError.INSTANCE);
                    return;
                }
                zLIZJ = FileAdapterUtils.LIZJ(strFirstPath, this.LIZIZ);
                if (zLIZJ) {
                    it.onSuccess(this.LIZIZ);
                    return;
                }
                it.onError(PublishExtractCoverManager.LoadCoverError.CanvasPhotoCoverCopyError.INSTANCE);
                return;
            }
        }
        it.onError(PublishExtractCoverManager.LoadCoverError.CoverSrcPathNotValidError.INSTANCE);
    }
}
