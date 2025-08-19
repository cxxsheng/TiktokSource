package X;

import com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.ProductCommentParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dMW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051570dMW {
    public static C0IR9 LIZ(ProductCommentParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C0IR9 c0ir9 = new C0IR9();
        C0IR9.LIZ(c0ir9, "page_name", "video_comment_page");
        C0IR9.LIZ(c0ir9, "author_id", param.getAuthorId());
        C0IR9.LIZ(c0ir9, "group_id", param.getAwemeId());
        C0IR9.LIZ(c0ir9, "product_id", param.getProductId());
        C0IR9.LIZ(c0ir9, "enter_from", param.getEnterFrom());
        C0IR9.LIZ(c0ir9, "carrier_source", param.getEnterFrom());
        return c0ir9;
    }
}
