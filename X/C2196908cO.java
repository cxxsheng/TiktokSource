package X;

import android.graphics.Bitmap;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.08cO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2196908cO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BaseImSlideActivity context, final Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (StringsKt__StringsKt.isBlank("https://lf3-static.bytednsdoc.com/obj/eden-cn/zly_zvp_fhwqj/ljhwZthlaukjlkulzlp/transfer/transfer_panel_top_bg.png")) {
            callback.invoke(null);
            return;
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf("https://lf3-static.bytednsdoc.com/obj/eden-cn/zly_zvp_fhwqj/ljhwZthlaukjlkulzlp/transfer/transfer_panel_top_bg.png"));
        DummyImageLoadListener dummyImageLoadListener = new DummyImageLoadListener() { // from class: X.08ZO
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                callback.invoke(null);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                if (bitmap != null) {
                    callback.invoke(bitmap);
                } else {
                    callback.invoke(null);
                }
            }
        };
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlModel.getUrlList()));
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.resize(-1, -1);
        lightenImageRequestBuilderLoad.loadBitmap(dummyImageLoadListener);
    }
}
