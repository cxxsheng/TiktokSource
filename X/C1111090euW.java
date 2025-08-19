package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0euW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111090euW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.LJJJJZI = true;
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0eyD
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                    ALog.i("lda", "onCanceled");
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    ALog.i("lda", "onFailed");
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                    ALog.i("lda", "onProgress");
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    C1275970jCS.LIZ(bitmap);
                    ALog.i("lda", "onCompleted");
                }
            });
        }
    }

    public static void LIZ(String str, final Function2 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str != null && str.length() != 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.04FZ
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    callback.invoke(null, null);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    BitmapDrawable bitmapDrawable;
                    if (bitmap != null) {
                        bitmapDrawable = new BitmapDrawable(AppContextManager.INSTANCE.getApplicationContext().getResources(), bitmap);
                    } else {
                        bitmapDrawable = null;
                    }
                    callback.invoke(bitmap, bitmapDrawable);
                }
            });
            return;
        }
        callback.invoke(null, null);
    }
}
