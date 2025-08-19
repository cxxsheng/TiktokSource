package X;

import android.content.Context;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.VisualSearchStructV3;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0haT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213980haT {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Context context, Aweme aweme) {
        boolean z;
        String desc;
        boolean z2;
        VisualSearchStructV3 visualSearchStructV3;
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        if (commentServiceLLLL != null && commentServiceLLLL.LLJZ(context)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "其他";
        }
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        if (desc != null && StringsKt__StringsKt.contains$default((CharSequence) desc, (CharSequence) "壁纸", false, 2, (Object) null)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return "图片";
        }
        if (desc != null && StringsKt__StringsKt.contains$default((CharSequence) desc, (CharSequence) "头像", false, 2, (Object) null)) {
            return "图片";
        }
        if (aweme == null || (visualSearchStructV3 = aweme.visualSearchInfo) == null || !visualSearchStructV3.isEcomImg) {
            return "其他";
        }
        return "电商";
    }
}
