package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privacy.localize.PrivacyStatus;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Er4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381670Er4 {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(List primaryKeys, PrivacyStatus privacy) {
        ApiTable apiTable;
        Intrinsics.checkNotNullParameter(primaryKeys, "primaryKeys");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        int i = C381690Er6.LIZ[privacy.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            apiTable = ApiTable.ReverseNotOtherShow;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        apiTable = ApiTable.NotOtherShow;
                    }
                } else {
                    apiTable = ApiTable.NotShow;
                }
            } else {
                apiTable = ApiTable.ReverseBlock;
            }
        } else {
            apiTable = ApiTable.Block;
        }
        List<String> listLJIIL = C381700Er7.LIZIZ.LJIIL(apiTable, primaryKeys);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPrivacyStatus, table: ");
        sb.append(apiTable);
        sb.append(", primaryKeys size: ");
        sb.append(primaryKeys.size());
        sb.append(", result size: ");
        sb.append(listLJIIL.size());
        RelationLog.i("PrivacyDataLocalizeProvider", StringBuilderCache.release(sb));
        return listLJIIL;
    }
}
