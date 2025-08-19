package X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h4N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194080h4N {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(UrlModel urlModel, final View view, final Resources resources, final InterfaceC1189680gxH interfaceC1189680gxH) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(resources, "resources");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.download(new AbstractC542220L8f() { // from class: X.0ro4
            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onFailed(Throwable th) {
                CrashlyticsWrapper.log("BackgroundImageNinePatchUtil", "background image load fail");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onCompleted(File file) {
                FileInputStream fileInputStream;
                Rect rect = null;
                if (file != null) {
                    fileInputStream = new FileInputStream(file);
                } else {
                    fileInputStream = null;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inDensity = 480;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream != null) {
                    byte[] ninePatchChunk = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getNinePatchChunk();
                    if (ninePatchChunk != null) {
                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(ninePatchChunk).order(ByteOrder.nativeOrder());
                        if (byteBufferOrder.get() != 0) {
                            byteBufferOrder.get();
                            byteBufferOrder.get();
                            byteBufferOrder.get();
                            byteBufferOrder.getInt();
                            byteBufferOrder.getInt();
                            rect = new Rect();
                            rect.left = byteBufferOrder.getInt();
                            rect.right = byteBufferOrder.getInt();
                            rect.top = byteBufferOrder.getInt();
                            rect.bottom = byteBufferOrder.getInt();
                        }
                    }
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream != null) {
                        InterfaceC1189680gxH interfaceC1189680gxH2 = interfaceC1189680gxH;
                        if (interfaceC1189680gxH2 != null) {
                            interfaceC1189680gxH2.onSuccess(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                        }
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getNinePatchChunk() != null && rect != null) {
                            view.setBackground(new NinePatchDrawable(resources, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getNinePatchChunk(), new Rect(0, 0, 0, 0), null));
                        } else {
                            view.setBackground(new BitmapDrawable(resources, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream));
                        }
                    }
                }
            }
        });
    }
}
