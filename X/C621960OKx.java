package X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621960OKx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(SimpleDraweeView simpleDraweeView, String str) {
        if (simpleDraweeView != null && !TextUtils.isEmpty(str)) {
            ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build();
            Intrinsics.checkNotNullExpressionValue(imageRequestBuild, "build(...)");
            simpleDraweeView.setImageURI(imageRequestBuild.getSourceUri());
        }
    }
}
