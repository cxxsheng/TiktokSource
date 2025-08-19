package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15oI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20673515oI {
    public static void LIZ(C20673115oE content, Context context, final Function1 loadImageListener) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loadImageListener, "loadImageListener");
        String thumbUrl = content.LIZJ("thumb_url_for_share");
        if (TextUtils.isEmpty(thumbUrl)) {
            loadImageListener.invoke(null);
            return;
        }
        Intrinsics.checkNotNullParameter(thumbUrl, "thumbUrl");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(thumbUrl);
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0Kmw
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                loadImageListener.invoke(null);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) throws IOException {
                C1275970jCS.LIZ(bitmap);
                if (bitmap == null) {
                    loadImageListener.invoke(null);
                    return;
                }
                Bitmap bitmapCompressBitmap = BitmapUtils.compressBitmap(bitmap, 26214L);
                if (bitmapCompressBitmap == null) {
                    loadImageListener.invoke(null);
                    return;
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        bitmapCompressBitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        bitmapCompressBitmap.recycle();
                        loadImageListener.invoke(byteArray);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha10.ut.ThumbHelper$Companion$downloadThumb$1", "com_ss_android_ugc_aweme_sharer_utils_ThumbHelper$Companion$downloadThumb$1__onCompleted$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sha10.ut.ThumbHelper$Companion$downloadThumb$1", "com_ss_android_ugc_aweme_sharer_utils_ThumbHelper$Companion$downloadThumb$1__onCompleted$___twin___", "java/io/IOException", ProfileManager.VERSION);
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sha10.ut.ThumbHelper$Companion$downloadThumb$1", "com_ss_android_ugc_aweme_sharer_utils_ThumbHelper$Companion$downloadThumb$1__onCompleted$___twin___", "java/io/IOException", ProfileManager.VERSION);
                        throw th;
                    }
                }
            }
        });
    }
}
