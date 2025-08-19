package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.share.ImageSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vYO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750850vYO {
    public final ImageSharePackage LIZ(String imagePath, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        getClass();
        return LIZIZ(imagePath, enterFrom, enterMethod, null, null, null, null, null);
    }

    public static ImageSharePackage LIZIZ(String imagePath, String enterFrom, String enterMethod, String str, String str2, Boolean bool, String str3, String str4) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("pic");
        builder.LIZJ("enter_method", enterMethod);
        builder.LIZJ("enter_from", enterFrom);
        if (str3 == null) {
            str3 = "";
        }
        builder.LIZJ("edit_page_share_btn_type", str3);
        builder.LIZJ("aid", "");
        builder.LJIIJ.putBoolean("is_fast_show_tips", true);
        Bundle bundle = builder.LJIIJ;
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(imagePath);
        bundle.putSerializable("video_cover", urlModel);
        if (str != null) {
            builder.LIZJ("upload_method", str);
        }
        if (str2 != null) {
            builder.LIZJ("sticker_id", str2);
        }
        if (str4 != null) {
            builder.LIZJ("effect_ugc_id", str4);
        }
        if (bool != null) {
            builder.LIZLLL("key_no_read_external_storage", bool.booleanValue());
        }
        return new ImageSharePackage(builder);
    }
}
