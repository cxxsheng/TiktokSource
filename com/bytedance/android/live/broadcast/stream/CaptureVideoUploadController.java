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
import com.bytedance.android.livesdk.config.LIVE_CAPTURE_VIDEO_RECORD_DURATION;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class CaptureVideoUploadController implements ILiveStream.CatchMediaDataCallback {
    public final InterfaceC639450Ovs LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
    public final void onComplete() {
        ALogger.d("CaptureVideoUploadController", "onComplete");
        LIZJ(new File((String) this.LJ.getValue()), ProfileManager.VERSION, new ALambdaS846S0100000_15(this, 35));
    }

    public final void LIZ() {
        if (LIVE_CAPTURE_VIDEO_RECORD_DURATION.INSTANCE.getValue().floatValue() <= 0.0f) {
            PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_STREAM_VIDEO_CAPTURE_LAST_TIME;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, 0L);
        } else {
            Long lLIZ = LivePluginProperties.LIVE_STREAM_VIDEO_CAPTURE_LAST_TIME.LIZ();
            Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
            if (TimeUtils.isToday(lLIZ.longValue())) {
                return;
            }
            ((CompositeDisposable) this.LJI.getValue()).add(Observable.just(1).delay(60L, TimeUnit.SECONDS).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 49), 25), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(28), 25)));
        }
    }

    public final void LIZIZ() {
        ALogger.d("CaptureVideoUploadController", "stop");
        if (!((CompositeDisposable) this.LJI.getValue()).isDisposed()) {
            ((CompositeDisposable) this.LJI.getValue()).dispose();
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File((String) this.LJ.getValue()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File((String) this.LJFF.getValue()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.str7.cap10", "sto", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("CaptureVideoUploadController", th);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
    public final void onError(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error code:");
        sb.append(i);
        sb.append(" error msg:");
        sb.append(str);
        ALogger.e("CaptureVideoUploadController", StringBuilderCache.release(sb));
    }

    public final void LIZJ(final File file, String str, final Function0<Unit> function0) {
        if (file.exists() && file.isFile()) {
            MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
            multipartTypedOutput.addPart("video_type", new TypedString(str));
            multipartTypedOutput.addPart("file_type", new TypedString("4"));
            multipartTypedOutput.addPart("pixel_x", new TypedString(String.valueOf(this.LIZIZ)));
            multipartTypedOutput.addPart("pixel_y", new TypedString(String.valueOf(this.LIZJ)));
            multipartTypedOutput.addPart("data_size", new TypedString(String.valueOf(file.length())));
            multipartTypedOutput.addPart("data", new TypedFile("multipart/form-data", file));
            CompositeDisposable compositeDisposable = (CompositeDisposable) this.LJI.getValue();
            int i = C0AT6.LIZ;
            Observable<C941030aUE<Object>> observableUpdateCaptureVideo = ((UpdateApi) LiveBroadcastBaseClient.LIZ(UpdateApi.class)).updateCaptureVideo(str, "4", file.length(), this.LIZIZ, this.LIZJ, multipartTypedOutput);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            compositeDisposable.add(observableUpdateCaptureVideo.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new Function1<C941030aUE<Object>, Unit>() { // from class: com.bytedance.android.live.broadcast.stream.CaptureVideoUploadController$uploadFile$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<Object> c941030aUE) {
                    function0.invoke();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    return Unit.INSTANCE;
                }
            }, 25), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(file, 50), 25)));
        }
    }

    public CaptureVideoUploadController(InterfaceC639450Ovs liveStream, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        this.LIZ = liveStream;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(28));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(26));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(25));
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
    public final void onCompleteOnce(String str, long j, long j2, int i, int i2, int i3) {
        ILiveStream.CatchMediaDataCallback.CC.$default$onCompleteOnce(this, str, j, j2, i, i2, i3);
    }
}
