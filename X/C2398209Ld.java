package X;

import android.app.Activity;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.ss.android.ugc.aweme.ml.video.performance.image.LVImageLoaderMonitorVM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS16S0600000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.09Ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2398209Ld {
    public static final void LIZ(LightenImageRequestBuilder lightenImageRequestBuilder, final C2398109Lc params) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        final LVImageLoaderMonitorVM lVImageLoaderMonitorVM = null;
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            lVImageLoaderMonitorVM = (LVImageLoaderMonitorVM) ViewModelProviders.of(fragmentActivity).get(LVImageLoaderMonitorVM.class);
        }
        lightenImageRequestBuilder.callerId(params.LIZ.getScene());
        lightenImageRequestBuilder.display(new ImageDisplayListener() { // from class: X.0zI5
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
                params.getClass();
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                params.getClass();
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                params.getClass();
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
                params.getClass();
                LVImageLoaderMonitorVM lVImageLoaderMonitorVM2 = lVImageLoaderMonitorVM;
                if (lVImageLoaderMonitorVM2 != null) {
                    lVImageLoaderMonitorVM2.Yk1().put(String.valueOf(uri), new C0URP(System.currentTimeMillis()));
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) throws JSONException {
                params.getClass();
                LVImageLoaderMonitorVM lVImageLoaderMonitorVM2 = lVImageLoaderMonitorVM;
                if (lVImageLoaderMonitorVM2 != null) {
                    lVImageLoaderMonitorVM2.Zk1(String.valueOf(uri), th, params);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) throws JSONException {
                int width;
                params.getClass();
                LVImageLoaderMonitorVM lVImageLoaderMonitorVM2 = lVImageLoaderMonitorVM;
                if (lVImageLoaderMonitorVM2 != null) {
                    C2398109Lc params2 = params;
                    Intrinsics.checkNotNullParameter(params2, "params");
                    if (uri != null) {
                        Map<String, Object> mapLIZ = params2.LIZ();
                        String string = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        mapLIZ.put("uri", string);
                        int height = 0;
                        if (imageInfo != null) {
                            width = imageInfo.getWidth();
                        } else {
                            width = 0;
                        }
                        mapLIZ.put("image_width", Integer.valueOf(width));
                        if (imageInfo != null) {
                            height = imageInfo.getHeight();
                        }
                        mapLIZ.put("image_height", Integer.valueOf(height));
                        if (imageInfo == null) {
                            lVImageLoaderMonitorVM2.Zk1(uri.toString(), new NullPointerException("imageInfo is null"), params2);
                            return;
                        }
                        final ALambdaS16S0600000_37 aLambdaS16S0600000_37 = new ALambdaS16S0600000_37(view, (View) mapLIZ, (Map<String, Object>) imageInfo, (ImageInfo) lVImageLoaderMonitorVM2, (LVImageLoaderMonitorVM) uri, (Uri) params2, (C2398109Lc) 1);
                        if (view != null) {
                            if (view.getWidth() != 0 && view.getHeight() != 0) {
                                aLambdaS16S0600000_37.invoke();
                                return;
                            } else {
                                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0JbH
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        aLambdaS16S0600000_37.invoke();
                                    }
                                });
                                return;
                            }
                        }
                        aLambdaS16S0600000_37.invoke();
                    }
                }
            }
        });
    }
}
