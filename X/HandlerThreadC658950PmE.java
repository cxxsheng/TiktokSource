package X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_KTV_VOLUME_ANIM_CONFIG;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.animated.base.AnimatedImageFrame;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0PmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class HandlerThreadC658950PmE extends TransmitHandlerThread implements Handler.Callback {
    public CallbackRunnable _d_p;
    public final C657560Pjz b;
    public int c;
    public Bitmap d;
    public Bitmap e;
    public Bitmap f;
    public Bitmap g;
    public CopyOnWriteArrayList<Bitmap> h;
    public final Paint i;
    public final Rect j;
    public final Rect k;
    public final Rect l;

    /* renamed from: m, reason: collision with root package name */
    public TransmitHandler f1973m;
    public boolean n;
    public final LiveCore o;
    public String p;
    public String q;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZLLL(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    @Override // android.os.HandlerThread
    public final boolean quitSafely() {
        boolean zQuitSafely = super.quitSafely();
        TransmitHandler transmitHandler = this.f1973m;
        if (transmitHandler != null) {
            transmitHandler.sendEmptyMessage(235);
        }
        return zQuitSafely;
    }

    public final void LJ() {
        ImagePipelineFactory.getInstance().getImagePipeline().fetchDecodedImage(ImageRequest.fromUri(this.b.LIZ), null).subscribe(new BaseBitmapDataSubscriber() { // from class: X.0PmD
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                if (bitmap == null) {
                    return;
                }
                Bitmap bitmap2 = this.LIZ.d;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                this.LIZ.d = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                HandlerThreadC658950PmE handlerThreadC658950PmE = this.LIZ;
                handlerThreadC658950PmE.getClass();
                try {
                    Bitmap bitmap3 = handlerThreadC658950PmE.e;
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        handlerThreadC658950PmE.e.recycle();
                    }
                    Bitmap bitmap4 = handlerThreadC658950PmE.d;
                    C657560Pjz c657560Pjz = handlerThreadC658950PmE.b;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap4, c657560Pjz.LIZIZ, c657560Pjz.LIZJ, false);
                    handlerThreadC658950PmE.e = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
                    NativeBlurFilter.iterativeBoxBlur(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, 4, 20);
                    Bitmap bitmap5 = handlerThreadC658950PmE.g;
                    if (bitmap5 != null && !bitmap5.isRecycled()) {
                        handlerThreadC658950PmE.g.recycle();
                    }
                    int i = (int) (handlerThreadC658950PmE.b.LIZIZ * 0.5f);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(handlerThreadC658950PmE.d, i, i, false);
                    handlerThreadC658950PmE.g = C1621630sBy.LJII(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2.recycle();
                    Resources resources = C1621630sBy.LJI().getResources();
                    handlerThreadC658950PmE.h.clear();
                    handlerThreadC658950PmE.f = BitmapFactory.decodeResource(resources, R.drawable.__res_0x7f086167);
                    TransmitHandler transmitHandler = handlerThreadC658950PmE.f1973m;
                    if (transmitHandler != null) {
                        transmitHandler.sendEmptyMessage(233);
                    }
                    handlerThreadC658950PmE.LJFF(handlerThreadC658950PmE.p, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ut.aud47", "pre2bit4", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    LiveTraceLogger.inst().getClass();
                    if (!TextUtils.isEmpty("ttlive_pk")) {
                        ALogger.w("ttlive_pk", "prepareBitmaps", e);
                    }
                }
            }
        }, CallerThreadExecutor.getInstance());
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            super.onLooperPrepared();
            TransmitHandler transmitHandler = new TransmitHandler(getLooper(), this);
            QmiHandler.setName2(transmitHandler, "AudioEffectDrawThread_com_bytedance_android_live_broadcast_utils_AudioEffectDrawThread_fork_by_async_onLooperPrepared_mThreadHandler");
            this.f1973m = transmitHandler;
            LJ();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final void LIZLLL(Message message) {
        Bitmap bitmap;
        Bitmap bitmap2;
        switch (message.what) {
            case 233:
                if (!this.n) {
                    try {
                        C657560Pjz c657560Pjz = this.b;
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(c657560Pjz.LIZIZ, c657560Pjz.LIZJ, Bitmap.Config.RGB_565);
                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        canvas.save();
                        canvas.translate(0.0f, this.b.LIZJ);
                        canvas.scale(1.0f, -1.0f);
                        if (this.e.isRecycled() && (bitmap2 = this.d) != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = this.d;
                            C657560Pjz c657560Pjz2 = this.b;
                            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap3, c657560Pjz2.LIZIZ, c657560Pjz2.LIZJ, false);
                        }
                        canvas.drawBitmap(this.e, (Rect) null, this.j, (Paint) null);
                        Bitmap bitmap4 = this.f;
                        if (bitmap4 != null && !bitmap4.isRecycled()) {
                            canvas.drawBitmap(this.f, (Rect) null, this.j, (Paint) null);
                        }
                        Bitmap bitmap5 = this.g;
                        if (bitmap5 != null && !bitmap5.isRecycled()) {
                            canvas.drawBitmap(this.g, (Rect) null, this.k, this.i);
                        }
                        int i = this.c;
                        if (i >= 0) {
                            CopyOnWriteArrayList<Bitmap> copyOnWriteArrayList = this.h;
                            this.c = i + 1;
                            Bitmap bitmap6 = copyOnWriteArrayList.get(i);
                            if (bitmap6 != null && !bitmap6.isRecycled()) {
                                canvas.drawBitmap(bitmap6, (Rect) null, this.l, this.i);
                            }
                            if (this.c >= this.h.size()) {
                                this.c = -1;
                            }
                        } else if (!TextUtils.equals(this.p, LIVE_KTV_VOLUME_ANIM_CONFIG.INSTANCE.getValue().LJII) && this.h.size() > 0 && (bitmap = this.h.get(1)) != null && !bitmap.isRecycled()) {
                            canvas.drawBitmap(bitmap, (Rect) null, this.l, this.i);
                        }
                        canvas.restore();
                        LiveCore liveCore = this.o;
                        if (liveCore != null) {
                            liveCore.setRadioModeBgBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ut.aud47", "dra", "java/lang/Exception", ProfileManager.VERSION);
                        LiveTraceLogger.inst().getClass();
                        if (!TextUtils.isEmpty("ttlive_pk")) {
                            ALogger.w("ttlive_pk", "drawBitmaps", e);
                        }
                    }
                    TransmitHandler transmitHandler = this.f1973m;
                    if (transmitHandler != null) {
                        transmitHandler.sendEmptyMessageDelayed(233, 130L);
                        break;
                    }
                }
                break;
            case 234:
                if (this.c < 0) {
                    this.c = 0;
                    break;
                }
                break;
            case 235:
                this.n = true;
                Bitmap bitmap7 = this.d;
                if (bitmap7 != null && !bitmap7.isRecycled()) {
                    this.d.recycle();
                    this.d = null;
                }
                Bitmap bitmap8 = this.e;
                if (bitmap8 != null && !bitmap8.isRecycled()) {
                    this.e.recycle();
                    this.e = null;
                }
                Bitmap bitmap9 = this.f;
                if (bitmap9 != null && !bitmap9.isRecycled()) {
                    this.f.recycle();
                    this.f = null;
                }
                Bitmap bitmap10 = this.g;
                if (bitmap10 != null && !bitmap10.isRecycled()) {
                    this.g.recycle();
                    this.g = null;
                }
                CopyOnWriteArrayList<Bitmap> copyOnWriteArrayList2 = this.h;
                if (copyOnWriteArrayList2 != null) {
                    Iterator<Bitmap> it = copyOnWriteArrayList2.iterator();
                    while (it.hasNext()) {
                        Bitmap next = it.next();
                        if (next != null && !next.isRecycled()) {
                            next.recycle();
                        }
                    }
                    this.h = null;
                    break;
                }
                break;
        }
    }

    public HandlerThreadC658950PmE(LiveCore liveCore, C657560Pjz c657560Pjz) {
        super("AudioEffectDrewThread");
        this.c = -1;
        this.h = new CopyOnWriteArrayList<>();
        this.p = LIVE_KTV_VOLUME_ANIM_CONFIG.INSTANCE.getValue().LJII;
        this.q = null;
        this.o = liveCore;
        this.b = c657560Pjz;
        this.j = new Rect(0, 0, c657560Pjz.LIZIZ, c657560Pjz.LIZJ);
        int i = c657560Pjz.LIZIZ;
        int i2 = (int) (i * 0.5f);
        int i3 = (i - i2) / 2;
        int i4 = (int) ((c657560Pjz.LIZJ - i2) / 2.4d);
        int i5 = i3 + i2;
        int i6 = i4 + i2;
        this.k = new Rect(i3, i4, i5, i6);
        int i7 = (int) (i2 / 6.0f);
        this.l = new Rect(i3 - i7, i4 - i7, i5 + i7, i6 + i7);
        Paint paint = new Paint(1);
        this.i = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        this.d = BitmapFactory.decodeResource(C1621630sBy.LJI().getResources(), R.drawable.__res_0x7f0869c6);
    }

    public final void LJFF(final String str, String str2) {
        if (str == this.p) {
            return;
        }
        if (str2 != null && str2.equals(this.q)) {
            return;
        }
        if (str == null || str.length() == 0) {
            str = LIVE_KTV_VOLUME_ANIM_CONFIG.INSTANCE.getValue().LJII;
        }
        this.c = -1;
        this.p = str;
        this.q = str2;
        if (!str.equals(LIVE_KTV_VOLUME_ANIM_CONFIG.INSTANCE.getValue().LJII)) {
            RoomContext.R9.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(0L, null);
            HashMap map = new HashMap();
            map.put("live_type", "video_live");
            if (roomContextLIZ != null && roomContextLIZ.getRoom() != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(roomContextLIZ.getRoom().getValue().getId());
                sb.append("");
                map.put("room_id", StringBuilderCache.release(sb));
                map.put("anchor_id", roomContextLIZ.getRoom().getValue().getOwnerUserIdString());
                map.put("to_user_id", roomContextLIZ.getUser().getValue().getIdStr());
            }
            map.put("function_type", "audience");
            map.put("decorate_type", "voice_wave");
            map.put("user_type", "guest");
            map.put("decorate_id", str2);
            C2359291HGy.LIZLLL().sendLog("livesdk_guest_head_decorate_show", map, new Object[0]);
        }
        ImagePipelineFactory.getInstance().getImagePipeline().fetchDecodedImage(ImageRequest.fromUri(str), this).subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0QE7
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fetch fail! Url is:");
                sb2.append(str);
                ALogger.e("interact", StringBuilderCache.release(sb2));
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                CloseableImage closeableImage = dataSource.getResult().get();
                if (closeableImage != null && (closeableImage instanceof CloseableAnimatedImage)) {
                    CloseableAnimatedImage closeableAnimatedImage = (CloseableAnimatedImage) closeableImage;
                    C1889790zAU imageResult = closeableAnimatedImage.getImageResult();
                    this.LIZIZ.h.clear();
                    int frameCount = imageResult.getImage().getFrameCount();
                    for (int i = 0; i < frameCount; i++) {
                        AnimatedImageFrame frame = closeableAnimatedImage.getImage().getFrame(i);
                        if (frame != null) {
                            C657560Pjz c657560Pjz = this.LIZIZ.b;
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(c657560Pjz.LIZIZ, c657560Pjz.LIZJ, Bitmap.Config.ARGB_8888);
                            C657560Pjz c657560Pjz2 = this.LIZIZ.b;
                            frame.renderFrame(c657560Pjz2.LIZIZ, c657560Pjz2.LIZJ, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            this.LIZIZ.h.add(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copy(Bitmap.Config.ARGB_8888, false));
                        }
                    }
                }
            }
        }, CallerThreadExecutor.getInstance());
    }
}
