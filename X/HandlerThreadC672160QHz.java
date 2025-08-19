package X;

import Y.AObjectS153S0100000_15;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.theme.IMiddlewareVoiceLiveThemeManager$CC;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.animated.base.AnimatedImageFrame;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0QHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class HandlerThreadC672160QHz extends C0QI3 {
    public CallbackRunnable _d_p;
    public final Rect e;
    public final Rect f;
    public final Rect g;
    public Bitmap[] h;
    public final String i;
    public final Paint j;
    public Bitmap k;
    public TransmitHandler l;

    /* renamed from: m, reason: collision with root package name */
    public Bitmap f2017m;
    public int n;
    public int o;
    public boolean p;
    public boolean q;
    public final Object r;
    public IVoiceLiveTheme s;

    /* renamed from: t, reason: collision with root package name */
    public final C0Q7B f2018t;
    public final AObjectS153S0100000_15 u;

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final void LJII() {
        TransmitHandler transmitHandler = this.l;
        if (transmitHandler != null) {
            transmitHandler.sendEmptyMessage(234);
        }
    }

    @Override // X.C0QI3, android.os.HandlerThread
    public final boolean quitSafely() {
        boolean zQuitSafely = super.quitSafely();
        if (!LiveInfraSettingKeys.LIVE_AUDIO_PK_CRASH_FIX.getValue().booleanValue()) {
            release();
        }
        TransmitHandler transmitHandler = this.l;
        if (transmitHandler != null) {
            transmitHandler.sendEmptyMessage(235);
        }
        return zQuitSafely;
    }

    public final void LIZLLL() {
        String str;
        ImageModel avatarLarge;
        List<String> list;
        super.onLooperPrepared();
        TransmitHandler transmitHandler = new TransmitHandler(getLooper(), this);
        QmiHandler.setName2(transmitHandler, "AudioPkDrawThreadV2_com_bytedance_android_live_broadcast_utils_AudioPkDrawThreadV2_fork_by_async_onLooperPrepared_mThreadHandler");
        this.l = transmitHandler;
        ImagePipeline imagePipeline = ImagePipelineFactory.getInstance().getImagePipeline();
        User owner = this.d.getOwner();
        if (owner == null || (avatarLarge = owner.getAvatarLarge()) == null || (list = avatarLarge.mUrls) == null || (str = list.get(0)) == null) {
            str = this.c.LIZ;
        }
        imagePipeline.fetchDecodedImage(ImageRequest.fromUri(str), null).subscribe(new BaseBitmapDataSubscriber() { // from class: X.0QI2
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                this.LIZ.LJI("avatar_image_failed", new JSONObject());
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                HandlerThreadC672160QHz handlerThreadC672160QHz = this.LIZ;
                synchronized (handlerThreadC672160QHz.r) {
                    if (bitmap == null) {
                        handlerThreadC672160QHz.LJI("avatar_image_null", new JSONObject());
                        return;
                    }
                    Bitmap bitmap2 = handlerThreadC672160QHz.k;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                    if (bitmapCopy == null) {
                        handlerThreadC672160QHz.LJI("avatar_copy_failed", new JSONObject());
                        return;
                    }
                    handlerThreadC672160QHz.k = bitmapCopy;
                    TransmitHandler transmitHandler2 = handlerThreadC672160QHz.l;
                    if (transmitHandler2 != null) {
                        transmitHandler2.sendEmptyMessage(233);
                    }
                }
            }
        }, CallerThreadExecutor.getInstance());
        LJ();
        ImagePipelineFactory.getInstance().getImagePipeline().fetchDecodedImage(ImageRequest.fromUri(this.i), null).subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0QI0
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                this.LIZ.LJI("effect_image_null", new JSONObject());
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                CloseableImage closeableImage;
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                HandlerThreadC672160QHz handlerThreadC672160QHz = this.LIZ;
                synchronized (handlerThreadC672160QHz.r) {
                    CloseableReference<CloseableImage> result = dataSource.getResult();
                    if (result != null && (closeableImage = result.get()) != null && (closeableImage instanceof CloseableAnimatedImage)) {
                        C1889790zAU imageResult = ((CloseableAnimatedImage) closeableImage).getImageResult();
                        int frameCount = imageResult.getImage().getFrameCount();
                        handlerThreadC672160QHz.h = new Bitmap[frameCount];
                        for (int i = 0; i < frameCount; i++) {
                            AnimatedImageFrame frame = imageResult.getImage().getFrame(i);
                            if (frame != null) {
                                try {
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((handlerThreadC672160QHz.c.LIZIZ / 2) + C1621630sBy.LIZJ(10.0f), (handlerThreadC672160QHz.c.LIZIZ / 2) + C1621630sBy.LIZJ(10.0f), Bitmap.Config.ARGB_8888);
                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                    frame.renderFrame((handlerThreadC672160QHz.c.LIZIZ / 2) + C1621630sBy.LIZJ(10.0f), (handlerThreadC672160QHz.c.LIZIZ / 2) + C1621630sBy.LIZJ(10.0f), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                    Bitmap bitmapCopy = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copy(Bitmap.Config.ARGB_8888, false);
                                    if (bitmapCopy == null) {
                                        handlerThreadC672160QHz.LJI("audio_effect_copy_failed", new JSONObject());
                                        return;
                                    }
                                    handlerThreadC672160QHz.h[i] = bitmapCopy;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ut.AudioPkDrawThreadV2$downloadAudioEffectImage$1", "oneresimp", "java/lang/Exception", ProfileManager.VERSION);
                                    handlerThreadC672160QHz.LJI("audio_effect_frame_exception", new JSONObject());
                                }
                            }
                        }
                        handlerThreadC672160QHz.n = frameCount;
                    }
                }
            }
        }, CallerThreadExecutor.getInstance());
    }

    public final void LJ() {
        IVoiceLiveTheme iVoiceLiveTheme;
        String str;
        IImageModel staticBackground;
        List<String> urls;
        IImageModel iImageModel;
        List<String> urls2;
        ImagePipeline imagePipeline = ImagePipelineFactory.getInstance().getImagePipeline();
        VoiceLiveTheme voiceLiveTheme = this.d.getVoiceLiveTheme();
        if ((voiceLiveTheme == null || (iImageModel = voiceLiveTheme.staticBackground) == null || (urls2 = iImageModel.getUrls()) == null || (str = urls2.get(0)) == null || str.length() == 0) && ((iVoiceLiveTheme = this.s) == null || (staticBackground = iVoiceLiveTheme.getStaticBackground()) == null || (urls = staticBackground.getUrls()) == null || (str = urls.get(0)) == null)) {
            str = "";
        }
        imagePipeline.fetchDecodedImage(ImageRequest.fromUri(str), null).subscribe(new BaseBitmapDataSubscriber() { // from class: X.0QI1
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                this.LIZ.LJI("background_image_error", new JSONObject());
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                HandlerThreadC672160QHz handlerThreadC672160QHz = this.LIZ;
                synchronized (handlerThreadC672160QHz.r) {
                    if (bitmap == null) {
                        handlerThreadC672160QHz.LJI("background_image_null", new JSONObject());
                        return;
                    }
                    Bitmap bitmap2 = handlerThreadC672160QHz.f2017m;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    try {
                        bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ut.AudioPkDrawThreadV2$downloadBackGroundImage$1", "oneresimp", "java/lang/Exception", ProfileManager.VERSION);
                        handlerThreadC672160QHz.LJI("background_crop_failed", new JSONObject());
                    }
                    if (bitmapCopy == null) {
                        handlerThreadC672160QHz.LJI("background_copy_failed", new JSONObject());
                        return;
                    }
                    handlerThreadC672160QHz.f2017m = bitmapCopy;
                    int width = bitmapCopy.getWidth();
                    int height = bitmapCopy.getHeight();
                    int i = (int) (((height * 1.0f) / 16) * 9);
                    int i2 = (width - i) / 2;
                    if (!bitmapCopy.isRecycled() && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCopy, i2, 0, i, height, null, false)) != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                        handlerThreadC672160QHz.f2017m = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    } else {
                        handlerThreadC672160QHz.LJI("background_crop_failed", new JSONObject());
                    }
                }
            }
        }, CallerThreadExecutor.getInstance());
    }

    public final void release() {
        this.p = true;
        synchronized (this.r) {
            Bitmap bitmap = this.k;
            if (bitmap != null) {
                Intrinsics.checkNotNull(bitmap);
                if (!bitmap.isRecycled()) {
                    Bitmap bitmap2 = this.k;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    this.k = null;
                }
            }
            Bitmap bitmap3 = this.f2017m;
            if (bitmap3 != null) {
                Intrinsics.checkNotNull(bitmap3);
                if (!bitmap3.isRecycled()) {
                    Bitmap bitmap4 = this.f2017m;
                    if (bitmap4 != null) {
                        bitmap4.recycle();
                    }
                    this.f2017m = null;
                }
            }
            for (Bitmap bitmap5 : this.h) {
                if (bitmap5 != null && !bitmap5.isRecycled()) {
                    bitmap5.recycle();
                }
            }
        }
        C0Q7B c0q7b = this.f2018t;
        if (c0q7b != null) {
            c0q7b.LJFF(this.u, 5);
        }
    }

    public final void LJFF() throws JSONException {
        if (this.p) {
            return;
        }
        try {
            C672120QHv c672120QHv = this.c;
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(c672120QHv.LIZIZ, c672120QHv.LIZJ, Bitmap.Config.RGB_565);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas.save();
            canvas.translate(0.0f, this.c.LIZJ);
            canvas.scale(1.0f, -1.0f);
            synchronized (this.r) {
                Bitmap bitmap = this.f2017m;
                if (bitmap != null && !bitmap.isRecycled()) {
                    canvas.drawBitmap(bitmap, (Rect) null, this.g, this.j);
                }
                if (!this.q) {
                    Bitmap bitmap2 = this.k;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                        Paint paint = new Paint();
                        paint.setShader(bitmapShader);
                        Bitmap bitmapLJII = C1621630sBy.LJII(bitmap2);
                        if (bitmapLJII != null && !bitmapLJII.isRecycled()) {
                            canvas.drawBitmap(bitmapLJII, (Rect) null, this.e, paint);
                        }
                    }
                    int i = this.o;
                    if (i >= 0) {
                        Bitmap bitmap3 = (Bitmap) ArraysKt___ArraysKt.getOrNull(this.h, i);
                        this.o++;
                        if (bitmap3 != null && !bitmap3.isRecycled()) {
                            canvas.drawBitmap(bitmap3, (Rect) null, this.f, this.j);
                        }
                        if (this.o >= this.n) {
                            this.o = 4;
                        }
                    }
                }
            }
            Paint paint2 = new Paint();
            paint2.setColor(-16776961);
            paint2.setTextSize(25.0f);
            canvas.restore();
            this.b.setBackGroundPhotoPath(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ut.aud81", "dra", "java/lang/Exception", ProfileManager.VERSION);
            LiveTraceLogger.inst().getClass();
            if (!TextUtils.isEmpty("ttlive_pk")) {
                ALogger.w("ttlive_pk", "drawBitmaps", e);
            }
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            StackTraceElement[] stackTrace = e.getStackTrace();
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LJIILJJIL(stackTrace, 6);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error", e.getMessage());
            LJI("audio_draw_error", jSONObject);
        }
        TransmitHandler transmitHandler = this.l;
        if (transmitHandler != null && !this.p) {
            transmitHandler.sendEmptyMessageDelayed(233, 130L);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            switch (msg.what) {
                case 233:
                    synchronized (this.r) {
                        if (!this.p) {
                            LJFF();
                        }
                    }
                    StackCarrier.restore();
                    return true;
                case 234:
                    if (this.o < 0) {
                        this.o = 4;
                    }
                    StackCarrier.restore();
                    return true;
                case 235:
                    release();
                    StackCarrier.restore();
                    return true;
                default:
                    StackCarrier.restore();
                    return true;
            }
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final void LJI(String str, JSONObject jSONObject) {
        C21058017Lz.LIZ.LJFF(LiveTracingMonitor.EventModule.PK, str, jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerThreadC672160QHz(Widget lifeCycleOwner, LiveCore mLiveCore, C672120QHv mConfig, Room room) {
        C0Q7B themeManager;
        super(mLiveCore, mConfig, room);
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(mLiveCore, "mLiveCore");
        Intrinsics.checkNotNullParameter(mConfig, "mConfig");
        Intrinsics.checkNotNullParameter(room, "room");
        this.h = new Bitmap[14];
        this.i = LiveInfraSettingKeys.LIVE_PK_AUDIO_ROOM_OPT_EFFECT.getValue();
        this.o = -1;
        this.r = new Object();
        AObjectS153S0100000_15 aObjectS153S0100000_15 = new AObjectS153S0100000_15(this, 0);
        this.u = aObjectS153S0100000_15;
        this.g = new Rect(0, 0, mConfig.LIZIZ, mConfig.LIZJ);
        int i = mConfig.LIZIZ;
        int i2 = i / 2;
        int i3 = (i - i2) / 2;
        int i4 = (mConfig.LIZJ - i2) / 2;
        int i5 = mConfig.LIZIZ / 2;
        this.e = new Rect(i3, i4, i5 + i3, i5 + i4);
        int i6 = mConfig.LIZIZ;
        int iLIZJ = (i6 - ((i6 / 2) + C1621630sBy.LIZJ(10.0f))) / 2;
        int iLIZJ2 = (mConfig.LIZJ - ((mConfig.LIZIZ / 2) + C1621630sBy.LIZJ(10.0f))) / 2;
        this.f = new Rect(iLIZJ, iLIZJ2, (mConfig.LIZIZ / 2) + C1621630sBy.LIZJ(10.0f) + iLIZJ, (mConfig.LIZIZ / 2) + C1621630sBy.LIZJ(10.0f) + iLIZJ2);
        Paint paint = new Paint(1);
        this.j = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        this.k = BitmapFactory.decodeResource(C1621630sBy.LJI().getResources(), R.drawable.__res_0x7f086000);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            themeManager = iInteractService.getThemeManager(true);
        } else {
            themeManager = null;
        }
        this.f2018t = themeManager;
        if (themeManager != null) {
            themeManager.LJIILIIL(5, lifeCycleOwner, aObjectS153S0100000_15);
            IMiddlewareVoiceLiveThemeManager$CC.currentTheme$default(themeManager, 0, 1, null);
        }
    }
}
