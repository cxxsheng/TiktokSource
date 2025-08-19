package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.share.model.LocalVideoSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vYN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750840vYN {
    public final LocalVideoSharePackage LIZ(String videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        getClass();
        return LIZIZ(videoPath, "", "", null, null, null, null, null);
    }

    public static LocalVideoSharePackage LIZIZ(String videoPath, String enterFrom, String enterMethod, String str, String str2, Boolean bool, String str3, String str4) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("story_video");
        builder.LIZJ("enter_method", enterMethod);
        builder.LIZJ("enter_from", enterFrom);
        builder.LIZJ("aid", "");
        if (str3 == null) {
            str3 = "";
        }
        builder.LIZJ("edit_page_share_btn_type", str3);
        Bundle bundle = builder.LJIIJ;
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(videoPath);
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
        return new LocalVideoSharePackage(builder);
    }
}
