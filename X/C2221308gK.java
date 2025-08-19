package X;

import android.graphics.Bitmap;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08gK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2221308gK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Video video, final Function1 onBitmapReady) {
        C2226908hE c2226908hE;
        Intrinsics.checkNotNullParameter(video, "video");
        Intrinsics.checkNotNullParameter(onBitmapReady, "onBitmapReady");
        UrlModel originCover = video.getOriginCover();
        if (originCover == null) {
            c2226908hE = new C2226908hE("", CollectionsKt__CollectionsKt.emptyList());
        } else {
            c2226908hE = new C2226908hE(originCover.getUri(), originCover.getUrlList());
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
        lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
        lightenImageRequestBuilderLoad.callerId("VideoColouring");
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.LJJ = true;
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.08ZP
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                if (bitmap != null) {
                    onBitmapReady.invoke(bitmap);
                }
            }
        });
    }
}
