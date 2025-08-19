package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.PixelCopy;
import android.view.SurfaceView;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.livecast.core.caster.WindowCaptureCaster;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JA9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JA9 extends BdpHandler {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f1617t = 0;
    public final long r;
    public final /* synthetic */ WindowCaptureCaster s;

    public static void LJI(SurfaceView surfaceView, Bitmap bitmap, C0JAA c0jaa, Handler handler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surfaceView, bitmap, c0jaa, handler);
            return;
        }
        Object[] objArr = {surfaceView, bitmap, c0jaa, handler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surfaceView, bitmap, c0jaa, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(-2053734564);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surfaceView, bitmap, c0jaa, handler);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJII(message);
        } finally {
            StackCarrier.restore();
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0JAA] */
    public final void LJII(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 1100) {
            WindowCaptureCaster windowCaptureCaster = this.s;
            synchronized (windowCaptureCaster.LIZLLL) {
                Activity activity = windowCaptureCaster.LJI;
                if (activity != null) {
                    Intrinsics.checkNotNull(activity);
                    if (!activity.isFinishing()) {
                        if (windowCaptureCaster.LJ) {
                            WindowCaptureCaster windowCaptureCaster2 = this.s;
                            if (windowCaptureCaster2.LJIIIIZZ == null) {
                                windowCaptureCaster2.LJIIIIZZ = ((MiniGameLiveCastService) windowCaptureCaster2.LIZ.getService(MiniGameLiveCastService.class)).getUnityNativeGameSurface();
                            }
                            final WindowCaptureCaster windowCaptureCaster3 = this.s;
                            SurfaceView surfaceView = windowCaptureCaster3.LJIIIIZZ;
                            if (surfaceView != null) {
                                Object obj = msg.obj;
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.minigame.merge.miniapp.livecast.core.caster.WindowCaptureCaster.Param");
                                final C0JAB c0jab = (C0JAB) obj;
                                final Bitmap bitmapLIZLLL = windowCaptureCaster3.LIZLLL(c0jab.LIZ, c0jab.LIZIZ, Bitmap.Config.RGB_565);
                                try {
                                    LJI(surfaceView, bitmapLIZLLL, new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0JAA
                                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                                        public final void onPixelCopyFinished(int i) {
                                            if (i == 0) {
                                                WindowCaptureCaster windowCaptureCaster4 = windowCaptureCaster3;
                                                Object obj2 = windowCaptureCaster4.LIZLLL;
                                                Bitmap bitmap = bitmapLIZLLL;
                                                synchronized (obj2) {
                                                    ImageWriter imageWriter = windowCaptureCaster4.LJIIJ;
                                                    if (imageWriter != null) {
                                                        try {
                                                            Image imageDequeueInputImage = imageWriter.dequeueInputImage();
                                                            for (Image.Plane plane : imageDequeueInputImage.getPlanes()) {
                                                                bitmap.copyPixelsToBuffer(plane.getBuffer());
                                                            }
                                                            imageWriter.queueInputImage(imageDequeueInputImage);
                                                        } catch (Throwable th) {
                                                            CatcherTrace.reportThrowable(th, "c.mi.me.m.liv7.co.cas13.WindowCaptureCaster$CaptureHandler$handleMessage$2$1", "onPixelCopyFinished", "java/lang/Throwable", ProfileManager.VERSION);
                                                            BdpLogger.e("WindowCaptureCaster", "dequeueInputImage with exception", th);
                                                        }
                                                    }
                                                }
                                            } else {
                                                BdpLogger.e("WindowCaptureCaster", "copy screen pixel fail", Integer.valueOf(i));
                                            }
                                            WindowCaptureCaster windowCaptureCaster5 = windowCaptureCaster3;
                                            Object obj3 = windowCaptureCaster5.LIZLLL;
                                            C0JA9 c0ja9 = this;
                                            C0JAB param = c0jab;
                                            synchronized (obj3) {
                                                if (windowCaptureCaster5.LJ) {
                                                    long j = c0ja9.r;
                                                    Intrinsics.checkNotNullParameter(param, "param");
                                                    Message messageObtain = Message.obtain(c0ja9);
                                                    messageObtain.what = 1100;
                                                    messageObtain.obj = param;
                                                    c0ja9.sendMessageDelayed(messageObtain, j);
                                                }
                                            }
                                        }
                                    }, this);
                                    return;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.mi.me.m.liv7.co.cas13.win10", "com_minigame_merge_miniapp_livecast_core_caster_WindowCaptureCaster$CaptureHandler_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                                    BdpLogger.e("WindowCaptureCaster", "copy screen with exception", th);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                }
                return;
            }
        }
        super.handleMessage(msg);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JA9(WindowCaptureCaster windowCaptureCaster, Looper looper) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.s = windowCaptureCaster;
        this.r = 20L;
    }
}
