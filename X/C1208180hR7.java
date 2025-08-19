package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.OperationLikeState;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hR7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208180hR7 {
    public final Uri LIZJ(String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        sb.append(SearchTool.LJ().getPackageName());
        sb.append('/');
        sb.append(R.drawable.__res_0x7f085341);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    public final int LIZ(OperationLikeState likeState, String searchId) {
        Intrinsics.checkNotNullParameter(likeState, "likeState");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        if (likeState == OperationLikeState.DISLIKE) {
            return R.drawable.__res_0x7f08538c;
        }
        return R.drawable.__res_0x7f08538b;
    }

    public final int LIZIZ(OperationLikeState likeState, String searchId) {
        Intrinsics.checkNotNullParameter(likeState, "likeState");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        if (likeState == OperationLikeState.LIKE) {
            return R.drawable.__res_0x7f08538d;
        }
        return R.drawable.__res_0x7f08538e;
    }
}
