package X;

import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mYV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404960mYV {
    public static final long LIZ = TimeUnit.DAYS.toSeconds(30);
    public static final /* synthetic */ int LIZIZ = 0;

    public static boolean LIZ(Aweme aweme, String str) {
        RelationDynamicLabel relationLabel;
        RelationDynamicLabel relationLabel2;
        long createTime;
        if (!C21629519e6.LJJJJLL(aweme) || !C21629519e6.LJJJZ(aweme) || !Intrinsics.areEqual(str, "homepage_familiar") || aweme == null || (relationLabel = aweme.getRelationLabel()) == null || relationLabel.getType() != 104 || aweme == null || (relationLabel2 = aweme.getRelationLabel()) == null || relationLabel2.getType() != 104) {
            return false;
        }
        long serverTime = NetworkUtils.getServerTime();
        if (aweme != null) {
            createTime = aweme.getCreateTime();
        } else {
            createTime = serverTime;
        }
        if (serverTime - createTime >= LIZ) {
            return false;
        }
        return true;
    }
}
