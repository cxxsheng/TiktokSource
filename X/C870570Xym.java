package X;

import android.graphics.drawable.Drawable;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.absettings.SearchDoubleColumnCardCoverPlaceholder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870570Xym {
    public static final void LIZIZ(SmartImageView smartImageView) {
        Intrinsics.checkNotNullParameter(smartImageView, "<this>");
        if (SearchDoubleColumnCardCoverPlaceholder.INSTANCE.isEnable()) {
            smartImageView.setPlaceholderImage(R.drawable.__res_0x7f0831ed);
        } else {
            smartImageView.setPlaceholderImage(R.drawable.__res_0x7f08423b);
        }
    }

    public static final LightenImageRequestBuilder LIZ(SmartImageView smartImageView, UrlModel cover, String callerId, Drawable drawable) {
        Intrinsics.checkNotNullParameter(smartImageView, "<this>");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        LightenImageRequestBuilder lightenImageRequestBuilderLIZIZ = C872520Y4p.LIZIZ(cover, callerId, drawable);
        lightenImageRequestBuilderLIZIZ.into(smartImageView);
        return lightenImageRequestBuilderLIZIZ;
    }
}
