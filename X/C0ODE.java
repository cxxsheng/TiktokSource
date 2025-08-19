package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.generic.RootDrawable;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ODE, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ODE {
    public static final /* synthetic */ int LIZ = 0;

    public static Bitmap LIZ(SmartImageView smartImageView) {
        Drawable drawable;
        if (smartImageView != null) {
            drawable = smartImageView.getDrawable();
        } else {
            drawable = null;
        }
        if (drawable instanceof RootDrawable) {
            return C1120920fAN.LJ(smartImageView);
        }
        if (drawable == null || drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return null;
        }
        return C1120920fAN.LIZ(drawable);
    }

    public static void LIZIZ(final SmartImageView smartImageView, View view, final Function1 onGetBitMap) {
        SurfaceView surfaceView;
        SurfaceHolder holder;
        Surface surface;
        Intrinsics.checkNotNullParameter(onGetBitMap, "onGetBitMap");
        final long jUptimeMillis = SystemClock.uptimeMillis();
        if (view instanceof TextureView) {
            TextureView textureView = (TextureView) view;
            Bitmap bitmap = textureView.getBitmap();
            if (bitmap != null && !bitmap.isRecycled()) {
                onGetBitMap.invoke(textureView.getBitmap());
            } else {
                onGetBitMap.invoke(LIZ(smartImageView));
            }
            SystemClock.uptimeMillis();
            ThreadMethodProxy.currentThread().getName();
            return;
        }
        if (view instanceof SurfaceView) {
            if (Build.VERSION.SDK_INT >= 24 && (holder = (surfaceView = (SurfaceView) view).getHolder()) != null && (surface = holder.getSurface()) != null && surface.isValid()) {
                final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) (surfaceView.getWidth() / 2.0d), (int) (surfaceView.getHeight() / 2.0d), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0ODF
                    public final /* synthetic */ C2AcViewModel LIZLLL = null;

                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i) {
                        QLiveData<ViewGroup.LayoutParams> qLiveData;
                        ViewGroup.LayoutParams layoutParams;
                        if (i == 0) {
                            onGetBitMap.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(" SaveBimap cost surfaceView ");
                            sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
                            sb.append("thread = ");
                            sb.append(ThreadMethodProxy.currentThread().getName());
                            StringBuilderCache.release(sb);
                            return;
                        }
                        C2AcViewModel c2AcViewModel = this.LIZLLL;
                        if (c2AcViewModel != null && (qLiveData = c2AcViewModel.i) != null) {
                            SmartImageView smartImageView2 = smartImageView;
                            ViewGroup.LayoutParams layoutParams2 = null;
                            if (smartImageView2 != null) {
                                layoutParams = smartImageView2.getLayoutParams();
                            } else {
                                layoutParams = null;
                            }
                            if (layoutParams instanceof FrameLayout.LayoutParams) {
                                layoutParams2 = layoutParams;
                            }
                            qLiveData.setValue(layoutParams2);
                        }
                        onGetBitMap.invoke(C0ODE.LIZ(smartImageView));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(" on Save Bitmap Unsuccess ");
                        sb2.append(i);
                        StringBuilderCache.release(sb2);
                    }
                };
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "FeedSurfaceHelper_onGetBitmapView");
                if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                    Object[] objArr = {surfaceView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler};
                    if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                        extraInfo.setHashTokenValue(-168489261);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                PixelCopy.request(surfaceView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler);
                return;
            }
            onGetBitMap.invoke(LIZ(smartImageView));
            return;
        }
        if (view instanceof SmartImageView) {
            onGetBitMap.invoke(LIZ((SmartImageView) view));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" SaveBimap imageView cost ");
            sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
            sb.append("thread = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            StringBuilderCache.release(sb);
            return;
        }
        onGetBitMap.invoke(null);
    }
}
