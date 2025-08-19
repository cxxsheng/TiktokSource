package Y;

import X.C0TV2;
import X.C21442218oz;
import X.C503050JhM;
import X.C766910Tvy;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bitmap.ToolsBitmapService;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniOriginSoundUploader;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniUploadException;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniTrackModel;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.vesdk.VEUtils;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AOSubscribeS69S0400000_18 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C0TV2> observableEmitter) throws IOException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS69S0400000_18 aOSubscribeS69S0400000_18, final ObservableEmitter source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C0TV2 c0tv2 = (C0TV2) aOSubscribeS69S0400000_18.l0;
        if (c0tv2.LIZJ != null) {
            source.onNext(c0tv2);
            ((InfiniOriginSoundUploader) aOSubscribeS69S0400000_18.l1).getClass();
            InfiniOriginSoundUploader.LIZ("complete 2", false);
            source.onComplete();
            return;
        }
        InfiniOriginSoundUploader infiniOriginSoundUploader = (InfiniOriginSoundUploader) aOSubscribeS69S0400000_18.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload path=");
        sb.append(((C0TV2) aOSubscribeS69S0400000_18.l0).LIZIZ);
        sb.append(" size=");
        sb.append(new File(((C0TV2) aOSubscribeS69S0400000_18.l0).LIZIZ).length());
        String strRelease = StringBuilderCache.release(sb);
        infiniOriginSoundUploader.getClass();
        InfiniOriginSoundUploader.LIZ(strRelease, false);
        int iCheckAudioFile = VEUtils.checkAudioFile(((C0TV2) aOSubscribeS69S0400000_18.l0).LIZIZ);
        if (iCheckAudioFile != 0) {
            CreationData creationData = (CreationData) aOSubscribeS69S0400000_18.l2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("failed on InfiniOriginSoundUploader, file error, ");
            sb2.append(((C0TV2) aOSubscribeS69S0400000_18.l0).LIZIZ);
            sb2.append(" checkResult = ");
            sb2.append(iCheckAudioFile);
            sb2.append("videoid=");
            sb2.append(((C0TV2) aOSubscribeS69S0400000_18.l0).LIZJ);
            UploadFrameMonitorHelper.LJIIIIZZ(creationData, 18, StringBuilderCache.release(sb2));
            InfiniOriginSoundUploader infiniOriginSoundUploader2 = (InfiniOriginSoundUploader) aOSubscribeS69S0400000_18.l1;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("upload file error path=");
            sb3.append(((C0TV2) aOSubscribeS69S0400000_18.l0).LIZIZ);
            String strRelease2 = StringBuilderCache.release(sb3);
            infiniOriginSoundUploader2.getClass();
            InfiniOriginSoundUploader.LIZ(strRelease2, false);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("file error, ");
            sb4.append(((C0TV2) aOSubscribeS69S0400000_18.l0).LIZIZ);
            sb4.append(" checkResult = ");
            sb4.append(iCheckAudioFile);
            source.onError(new InfiniUploadException(10010, StringBuilderCache.release(sb4)));
            return;
        }
        final BDVideoUploader bDVideoUploaderLJFF = C21442218oz.LJFF((UploadAuthKeyConfig) aOSubscribeS69S0400000_18.l3);
        try {
            final UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) aOSubscribeS69S0400000_18.l3;
            final C0TV2 c0tv22 = (C0TV2) aOSubscribeS69S0400000_18.l0;
            final InfiniOriginSoundUploader infiniOriginSoundUploader3 = (InfiniOriginSoundUploader) aOSubscribeS69S0400000_18.l1;
            final CreationData creationData2 = (CreationData) aOSubscribeS69S0400000_18.l2;
            bDVideoUploaderLJFF.setListener(new BDVideoUploaderListener() { // from class: X.0TVa
                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final String getStringFromExtern(int i) {
                    return null;
                }

                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final void onUploadVideoStage(int i, long j) {
                }

                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final int videoUploadCheckNetState(int i, int i2) {
                    return C532740Ko9.LIZ(uploadAuthKeyConfig.a, "OriginalSoundUpload");
                }

                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final void onLog(int i, int i2, String str) {
                    if (i == 100 && !TextUtils.isEmpty(str)) {
                        C1G59.LIZLLL(C530450KkS.LIZIZ, "ttmn", str);
                    }
                }

                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final void onNotify(int i, long j, BDVideoInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    if (i != 0) {
                        if (i == 2) {
                            CreationData creationData3 = creationData2;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("failed on InfiniOriginSoundUploader, upload failed ");
                            sb5.append(j);
                            sb5.append(". videoid=");
                            sb5.append(c0tv22.LIZJ);
                            UploadFrameMonitorHelper.LJIIIIZZ(creationData3, 18, StringBuilderCache.release(sb5));
                            bDVideoUploaderLJFF.close();
                            ObservableEmitter<C0TV2> observableEmitter = source;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("upload failed ");
                            sb6.append(j);
                            sb6.append(". videoid=");
                            sb6.append(c0tv22.LIZJ);
                            observableEmitter.onError(new InfiniUploadException(10011, StringBuilderCache.release(sb6)));
                            return;
                        }
                        return;
                    }
                    C1374160lkp.LIZJ();
                    c0tv22.LIZJ = info.mVideoId;
                    bDVideoUploaderLJFF.close();
                    source.onNext(c0tv22);
                    infiniOriginSoundUploader3.getClass();
                    InfiniOriginSoundUploader.LIZ("complete 3", false);
                    source.onComplete();
                }
            });
            bDVideoUploaderLJFF.setPathName(((C0TV2) aOSubscribeS69S0400000_18.l0).LIZIZ);
            ((InfiniOriginSoundUploader) aOSubscribeS69S0400000_18.l1).getClass();
            InfiniOriginSoundUploader.LIZ("start audio upload", false);
            bDVideoUploaderLJFF.start();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.InfiniOriginSoundUploader$createUploadTask$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            CreationData creationData3 = (CreationData) aOSubscribeS69S0400000_18.l2;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("failed on InfiniOriginSoundUploader, exception, videoid=");
            sb5.append(((C0TV2) aOSubscribeS69S0400000_18.l0).LIZJ);
            UploadFrameMonitorHelper.LJIIIIZZ(creationData3, 18, StringBuilderCache.release(sb5));
            bDVideoUploaderLJFF.close();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("upload failed ");
            sb6.append(e.getMessage());
            source.onError(new InfiniUploadException(10011, StringBuilderCache.release(sb6)));
        }
    }

    public static final void subscribe$1(AOSubscribeS69S0400000_18 aOSubscribeS69S0400000_18, ObservableEmitter it) throws IOException {
        String str;
        InputStream fileInputStream;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        CanvasClip canvasClip = ((InfiniTrackModel) aOSubscribeS69S0400000_18.l0).getTrack().mo982getClipList().get(0);
        Pair<Integer, Integer> pairLIZ = C766910Tvy.LIZ((InfiniTrackModel) aOSubscribeS69S0400000_18.l0, (PreviewFrameConfig) aOSubscribeS69S0400000_18.l1);
        if (((PreviewFrameConfig) aOSubscribeS69S0400000_18.l1).LIZIZ != 3) {
            str = "downgrade";
        } else {
            str = "origin";
        }
        Function1 function1 = (Function1) aOSubscribeS69S0400000_18.l2;
        if (function1 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('{');
            sb.append(str);
            sb.append("}_image_step_start_get_frame");
            function1.invoke(StringBuilderCache.release(sb));
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inSampleSize = (int) Math.ceil(canvasClip.getResourceWidth() / pairLIZ.getFirst().floatValue());
            if (ToolsBitmapService.LIZ.LIZ(canvasClip.getOriginalPath())) {
                fileInputStream = ((Context) aOSubscribeS69S0400000_18.l3).getContentResolver().openInputStream(Uri.parse(canvasClip.getOriginalPath()));
            } else {
                fileInputStream = new FileInputStream(canvasClip.getOriginalPath());
            }
            Function1 function12 = (Function1) aOSubscribeS69S0400000_18.l2;
            if (function12 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('{');
                sb2.append(str);
                sb2.append("}_image_step_parse_bitmap");
                function12.invoke(StringBuilderCache.release(sb2));
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            ((InfiniTrackModel) aOSubscribeS69S0400000_18.l0).getTAG();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getFirstFrame: ");
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream == null) {
                z = true;
            }
            sb3.append(z);
            StringBuilderCache.release(sb3);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream != null) {
                if (canvasClip.getRotation() != 0 && canvasClip.getRotation() != -1) {
                    Bitmap bitmapRotateBitmap = BitmapUtils.rotateBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, canvasClip.getRotation());
                    if (!Intrinsics.areEqual(bitmapRotateBitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream)) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.recycle();
                    }
                    ((InfiniTrackModel) aOSubscribeS69S0400000_18.l0).getTAG();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("InfiniPreviewBitmap id(");
                    sb4.append(((PreviewFrameConfig) aOSubscribeS69S0400000_18.l1).LIZJ);
                    sb4.append("): clip.rotation: ");
                    sb4.append(canvasClip.getRotation());
                    StringBuilderCache.release(sb4);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = bitmapRotateBitmap;
                }
                PreviewFrameConfig previewFrameConfig = (PreviewFrameConfig) aOSubscribeS69S0400000_18.l1;
                Pair<Integer, Integer> pair = previewFrameConfig.LIZLLL;
                if (pair != null) {
                    InfiniTrackModel infiniTrackModel = (InfiniTrackModel) aOSubscribeS69S0400000_18.l0;
                    Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                    int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getWidth();
                    int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getHeight();
                    if (height / width > pair.getSecond().intValue() / pair.getFirst().floatValue()) {
                        int width2 = (int) ((bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getWidth() / pair.getFirst().floatValue()) * pair.getSecond().floatValue());
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, width2, Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, 0.0f, (width2 - bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getHeight()) / 2.0f, (Paint) null);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.recycle();
                        infiniTrackModel.getTAG();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("InfiniPreviewBitmap id(");
                        sb5.append(previewFrameConfig.LIZJ);
                        sb5.append("): needcrop src[");
                        sb5.append(width);
                        sb5.append(',');
                        sb5.append(height);
                        sb5.append("] dst[");
                        sb5.append(width);
                        sb5.append(',');
                        sb5.append(width2);
                        sb5.append("]  ");
                        StringBuilderCache.release(sb5);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    }
                }
                Function1 function13 = (Function1) aOSubscribeS69S0400000_18.l2;
                if (function13 != null) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append('{');
                    sb6.append(str);
                    sb6.append("}_image_step_complete");
                    function13.invoke(StringBuilderCache.release(sb6));
                }
                Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                it.onNext(new C503050JhM(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, "getFirstFrameFromImage#BitmapFactory.decodeStream"));
            } else {
                Function1 function14 = (Function1) aOSubscribeS69S0400000_18.l2;
                if (function14 != null) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append('{');
                    sb7.append(str);
                    sb7.append("}_image_step_fail");
                    function14.invoke(StringBuilderCache.release(sb7));
                }
                if (!it.isDisposed()) {
                    it.onError(new Exception("bitmap is null"));
                }
            }
            it.onComplete();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ba.sce5.mo.InfiniTrackModel$getFirstFrameFromImage$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            Function1 function15 = (Function1) aOSubscribeS69S0400000_18.l2;
            if (function15 != null) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append('{');
                sb8.append(str);
                sb8.append("}_image_step_fail");
                function15.invoke(StringBuilderCache.release(sb8));
            }
            if (!it.isDisposed()) {
                it.onError(e);
            }
        }
    }

    public AOSubscribeS69S0400000_18(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
