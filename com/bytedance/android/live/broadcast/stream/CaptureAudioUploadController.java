package com.bytedance.android.live.broadcast.stream;

import X.C0AT6;
import X.C1637570sbg;
import X.C289910BHu;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC639450Ovs;
import Y.AConsumerS102S0100000_15;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.UpdateApi;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.config.LIVE_CAPTURE_AUDIO_DELAY_DURATION;
import com.bytedance.android.livesdk.config.LIVE_CAPTURE_AUDIO_RECORD_DURATION;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedString;
import com.ss.avframework.livestreamv2.ILiveStream;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class CaptureAudioUploadController implements ILiveStream.CatchMediaDataCallback {
    public final InterfaceC639450Ovs LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
    public final void onComplete() {
        ALogger.d("CaptureAudioUploadController", "onComplete");
    }

    public final void LIZ() {
        if (LIVE_CAPTURE_AUDIO_RECORD_DURATION.INSTANCE.getValue().floatValue() <= 0.0f) {
            PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_STREAM_AUDIO_CAPTURE_LAST_TIME;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, 0L);
            return;
        }
        Long lLIZ = LivePluginProperties.LIVE_STREAM_AUDIO_CAPTURE_LAST_TIME.LIZ();
        Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
        if (TimeUtils.isToday(lLIZ.longValue())) {
            return;
        }
        CompositeDisposable compositeDisposable = (CompositeDisposable) this.LIZJ.getValue();
        Observable observableJust = Observable.just(1);
        Long value = LIVE_CAPTURE_AUDIO_DELAY_DURATION.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        compositeDisposable.add(observableJust.delay(value.longValue(), TimeUnit.SECONDS).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 44), 23), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(27), 23)));
    }

    public CaptureAudioUploadController(InterfaceC639450Ovs liveStream) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        this.LIZ = liveStream;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(13));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(23));
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
    public final void onError(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error code:");
        sb.append(i);
        sb.append(" error msg:");
        sb.append(str);
        ALogger.e("CaptureAudioUploadController", StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
    public final void onCompleteOnce(String str, long j, long j2, int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCompleteOnce,fileName=");
        sb.append(str);
        ALogger.d("CaptureAudioUploadController", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            final File file = new File(str);
            final AFLambdaS312S0000000_15 aFLambdaS312S0000000_15 = AFLambdaS312S0000000_15.get$arr$(24);
            if (file.exists() && file.isFile()) {
                MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
                multipartTypedOutput.addPart("video_type", new TypedString("3"));
                multipartTypedOutput.addPart("file_type", new TypedString("7"));
                multipartTypedOutput.addPart("data_size", new TypedString(String.valueOf(file.length())));
                multipartTypedOutput.addPart("pixel_x", new TypedString("0"));
                multipartTypedOutput.addPart("pixel_y", new TypedString("0"));
                multipartTypedOutput.addPart("data", new TypedFile("multipart/form-data", file));
                CompositeDisposable compositeDisposable = (CompositeDisposable) this.LIZJ.getValue();
                int i4 = C0AT6.LIZ;
                Observable<C941030aUE<Object>> observableUpdateCaptureVideo = ((UpdateApi) LiveBroadcastBaseClient.LIZ(UpdateApi.class)).updateCaptureVideo("3", "7", file.length(), 0, 0, multipartTypedOutput);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                compositeDisposable.add(observableUpdateCaptureVideo.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new Function1<C941030aUE<Object>, Unit>() { // from class: com.bytedance.android.live.broadcast.stream.CaptureAudioUploadController$uploadFile$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<Object> c941030aUE) {
                        aFLambdaS312S0000000_15.invoke();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        return Unit.INSTANCE;
                    }
                }, 23), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(file, 45), 23)));
            }
        }
    }
}
