package X;

import Y.AConsumerS105S0100000_18;
import Y.ARunnableS155S0200000_18;
import Y.ARunnableS354S0100000_18;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsame.util.MediaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;

/* renamed from: X.0TTc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751490TTc {
    public static final ExecutorService LIZ;

    static {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.LIZIZ = "EffectVideoCover";
        builderNewBuilder.nThread(3);
        LIZ = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static void LIZ(int i, final boolean z, EditPreviewInfo editPreviewInfo, final String str, final IEffectService.OnVideoCoverCallback onVideoCoverCallback) {
        VEUtils.VEVideoFileInfo videoFileInfo;
        final EditVideoSegment first = EditPageModelExtension.LJIIJJI(editPreviewInfo, z, i).getFirst();
        final String videoPath = first.getVideoPath();
        if (!TextUtils.isEmpty(videoPath) && (videoFileInfo = VEUtils.getVideoFileInfo(videoPath)) != null && videoFileInfo.bHDR) {
            Task.call(new Callable() { // from class: X.0TTd
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String str2 = videoPath;
                    final String str3 = str;
                    final IEffectService.OnVideoCoverCallback onVideoCoverCallback2 = onVideoCoverCallback;
                    if (VEUtils.getVideoFrames2(str2, new int[]{0}, 256, -1, false, new InterfaceC1760420vnp() { // from class: X.0TTx
                        @Override // X.InterfaceC1760420vnp
                        public final boolean processFrame(ByteBuffer byteBuffer, int i2, int i3, int i4) {
                            String str4 = str3;
                            IEffectService.OnVideoCoverCallback onVideoCoverCallback3 = onVideoCoverCallback2;
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer.position(0));
                            if (!TextUtils.isEmpty(str4)) {
                                C540660L2f.LJII(60, Bitmap.CompressFormat.PNG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new File(str4));
                            }
                            C1301720jrz.LIZ(new ARunnableS155S0200000_18(onVideoCoverCallback3, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 5));
                            return true;
                        }
                    }) != 0) {
                        C1301720jrz.LIZ(new ARunnableS354S0100000_18(onVideoCoverCallback2, 13));
                        return null;
                    }
                    return null;
                }
            }, LIZ);
        } else if (FileAdapterUtils.LJIJ(videoPath, false)) {
            onVideoCoverCallback.onGetVideoCoverFailed(-1);
        } else {
            Observable.create(new ObservableOnSubscribe() { // from class: X.0Gp1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter observableEmitter) throws JSONException {
                    String str2 = videoPath;
                    final boolean z2 = z;
                    final EditVideoSegment editVideoSegment = first;
                    final String str3 = str;
                    IEffectService.OnVideoCoverCallback onVideoCoverCallback2 = onVideoCoverCallback;
                    int videoFrames = VEUtils.getVideoFrames(str2, new int[]{0}, new InterfaceC1760420vnp() { // from class: X.0Gp0
                        @Override // X.InterfaceC1760420vnp
                        public final boolean processFrame(ByteBuffer byteBuffer, int i2, int i3, int i4) {
                            int rotate;
                            boolean z3 = z2;
                            EditVideoSegment editVideoSegment2 = editVideoSegment;
                            String str4 = str3;
                            ObservableEmitter observableEmitter2 = observableEmitter;
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                            if (!z3) {
                                VEUtils.VEVideoFileInfo videoFileInfo2 = VEUtils.getVideoFileInfo(editVideoSegment2.getVideoPath());
                                if (videoFileInfo2 == null) {
                                    rotate = 0;
                                } else {
                                    rotate = videoFileInfo2.rotation;
                                }
                                if (editVideoSegment2.getVideoCutInfo() != null) {
                                    rotate += editVideoSegment2.getVideoCutInfo().getRotate();
                                }
                                if (rotate > 0) {
                                    Matrix matrix = new Matrix();
                                    matrix.postRotate(rotate);
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), matrix, true);
                                }
                            }
                            if (!TextUtils.isEmpty(str4) && bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                                C540660L2f.LJII(60, Bitmap.CompressFormat.PNG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new File(str4));
                            }
                            observableEmitter2.onNext(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            observableEmitter2.onComplete();
                            return false;
                        }
                    });
                    if (videoFrames < 0 && onVideoCoverCallback2 != null) {
                        MediaUtil mediaUtil = MediaUtil.LIZ;
                        Application application = C2317371Fga.LIZ;
                        mediaUtil.getClass();
                        if (MediaUtil.LIZIZ(application, str2)) {
                            Bitmap bitmapLJIJJLI = AwemeDraftExtension.LJIJJLI(-1, str2);
                            if (bitmapLJIJJLI != null && !bitmapLJIJJLI.isRecycled()) {
                                observableEmitter.onNext(bitmapLJIJJLI);
                                observableEmitter.onComplete();
                                return;
                            }
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ret=");
                        sb.append(videoFrames);
                        observableEmitter.onError(new Throwable(StringBuilderCache.release(sb)));
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18(onVideoCoverCallback, 78), new AConsumerS105S0100000_18(onVideoCoverCallback, 79));
        }
    }
}
