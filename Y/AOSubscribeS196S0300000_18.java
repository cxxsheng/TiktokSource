package Y;

import X.C732750Shy;
import X.C752800TYd;
import X.InterfaceC1760420vnp;
import X.InterfaceC751100TRp;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniOriginSoundUploader;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniTrackModel;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AOSubscribeS196S0300000_18 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<InfiniPackData> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS196S0300000_18 aOSubscribeS196S0300000_18, ObservableEmitter source) {
        boolean z;
        Intrinsics.checkNotNullParameter(source, "source");
        List<InfiniPackData> packData = ((CreationData) aOSubscribeS196S0300000_18.l0).getEditorData().getPackData();
        InfiniOriginSoundUploader infiniOriginSoundUploader = (InfiniOriginSoundUploader) aOSubscribeS196S0300000_18.l1;
        CreationData creationData = (CreationData) aOSubscribeS196S0300000_18.l0;
        final Context context = (Context) aOSubscribeS196S0300000_18.l2;
        for (InfiniPackData infiniPackData : packData) {
            Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
            if (C732750Shy.LIZ() && (Intrinsics.areEqual(infiniPackData.getSecurityData().getForceUploadAudioFrame(), Boolean.TRUE) || !TextUtils.isEmpty(infiniPackData.getSecurityData().getEncodedAudioOutputFile()) || infiniPackData.getAudioEffectData() != null || InfiniPackDataReviewerExtKt.LJJI(infiniPackData) || infiniPackData.hasOriginalSoundFile() || InfiniPackDataReviewerExtKt.LJJJJL(infiniPackData) || InfiniPackDataReviewerExtKt.LJIILLIIL(infiniPackData))) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upload audio start pack: ");
            sb.append(infiniPackData.getUuid());
            sb.append(" shouldUploadAudio:");
            sb.append(z);
            String strRelease = StringBuilderCache.release(sb);
            infiniOriginSoundUploader.getClass();
            InfiniOriginSoundUploader.LIZ(strRelease, false);
            if (z) {
                InfiniOriginSoundUploader.LIZ("audio separator start", false);
                new C752800TYd().LIZIZ(creationData, infiniPackData);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("audio separator end file ");
                sb2.append(infiniPackData.getSecurityData().getEncodedAudioOutputFile());
                InfiniOriginSoundUploader.LIZ(StringBuilderCache.release(sb2), false);
                UploadFrameMonitorHelper.LJ(creationData, new InterfaceC751100TRp(context) { // from class: X.0TRo
                });
                source.onNext(infiniPackData);
            }
        }
        ((InfiniOriginSoundUploader) aOSubscribeS196S0300000_18.l1).getClass();
        InfiniOriginSoundUploader.LIZ("complete 1", false);
        source.onComplete();
    }

    public static final void subscribe$1(AOSubscribeS196S0300000_18 aOSubscribeS196S0300000_18, final ObservableEmitter it) {
        final String str;
        long resourceStartTime;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((PreviewFrameConfig) aOSubscribeS196S0300000_18.l0).LIZIZ != 3) {
            str = "downgrade";
        } else {
            str = "origin";
        }
        CanvasClip canvasClip = ((InfiniTrackModel) aOSubscribeS196S0300000_18.l1).getTrack().mo982getClipList().get(0);
        ClipTrimDecoration clipTrimDecoration = (ClipTrimDecoration) canvasClip.getDecoration(ClipTrimDecoration.class);
        if (clipTrimDecoration != null) {
            resourceStartTime = clipTrimDecoration.getResourceStartTime();
        } else {
            resourceStartTime = 0;
        }
        int i = (int) resourceStartTime;
        Pair pair = TuplesKt.to(Float.valueOf(canvasClip.getResourceWidth() * ((PreviewFrameConfig) aOSubscribeS196S0300000_18.l0).LIZ), Float.valueOf(canvasClip.getResourceHeight() * ((PreviewFrameConfig) aOSubscribeS196S0300000_18.l0).LIZ));
        Function1 function1 = (Function1) aOSubscribeS196S0300000_18.l2;
        if (function1 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('{');
            sb.append(str);
            sb.append("}_video_step_start_get_frame");
            function1.invoke(StringBuilderCache.release(sb));
        }
        int iFloatValue = (int) ((Number) pair.getFirst()).floatValue();
        int iFloatValue2 = (int) ((Number) pair.getSecond()).floatValue();
        final Function1 function12 = (Function1) aOSubscribeS196S0300000_18.l2;
        final InfiniTrackModel infiniTrackModel = (InfiniTrackModel) aOSubscribeS196S0300000_18.l1;
        final PreviewFrameConfig previewFrameConfig = (PreviewFrameConfig) aOSubscribeS196S0300000_18.l0;
        VEUtils.getVideoFrames(canvasClip.getResourcePath(), new int[]{i}, iFloatValue, iFloatValue2, false, new InterfaceC1760420vnp() { // from class: X.0Tvq
            @Override // X.InterfaceC1760420vnp
            public final boolean processFrame(ByteBuffer byteBuffer, int i2, int i3, int i4) {
                Function1<String, Unit> function13 = function12;
                if (function13 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('{');
                    sb2.append(str);
                    sb2.append("}_video_step_parse_bitmap");
                    function13.invoke(StringBuilderCache.release(sb2));
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer.position(0));
                PreviewFrameConfig previewFrameConfig2 = previewFrameConfig;
                Pair<Integer, Integer> pair2 = previewFrameConfig2.LIZLLL;
                if (pair2 != null) {
                    InfiniTrackModel infiniTrackModel2 = infiniTrackModel;
                    int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                    int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                    if (height / width > pair2.getSecond().intValue() / pair2.getFirst().floatValue()) {
                        int width2 = (int) ((bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() / pair2.getFirst().floatValue()) * pair2.getSecond().floatValue());
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, width2, Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                        new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2).drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0.0f, (width2 - bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight()) / 2.0f, (Paint) null);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                        infiniTrackModel2.getTAG();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("InfiniPreviewBitmap id(");
                        sb3.append(previewFrameConfig2.LIZJ);
                        sb3.append("): needcrop src[");
                        sb3.append(width);
                        sb3.append(',');
                        sb3.append(height);
                        sb3.append("] dst[");
                        sb3.append(width);
                        sb3.append(',');
                        sb3.append(width2);
                        sb3.append("]  ");
                        StringBuilderCache.release(sb3);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
                    }
                }
                Function1<String, Unit> function14 = function12;
                if (function14 != null) {
                    function14.invoke("{" + str + "}_video_step_complete");
                }
                it.onNext(new C503050JhM(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "getFirstFrameFromVideo#VEUtils.getVideoFrames"));
                it.onComplete();
                return false;
            }
        });
    }

    public AOSubscribeS196S0300000_18(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
