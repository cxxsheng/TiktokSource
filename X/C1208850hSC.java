package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.OperationLikeState;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208850hSC {
    public final Integer LIZ;

    public final int LIZ(String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        return R.drawable.__res_0x7f085330;
    }

    public final int LIZIZ(String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        return R.drawable.__res_0x7f085332;
    }

    public final int LIZLLL(String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        return R.drawable.__res_0x7f08533d;
    }

    public final int LJ(String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        return R.drawable.__res_0x7f08533f;
    }

    public final int LJFF(String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        return R.drawable.__res_0x7f085342;
    }

    public C1208850hSC(Integer num) {
        this.LIZ = num;
    }

    public final Uri LJI(String searchId) {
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

    public final int LIZJ(OperationLikeState likeState, String searchId) {
        Intrinsics.checkNotNullParameter(likeState, "likeState");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        if (likeState == OperationLikeState.DISLIKE) {
            return R.drawable.__res_0x7f085338;
        }
        return R.drawable.__res_0x7f085334;
    }
}
