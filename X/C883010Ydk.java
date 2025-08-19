package X;

import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* renamed from: X.0Ydk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883010Ydk {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(DynamicPatch dynamicPatch) {
        List<Aweme> awemeList;
        if (dynamicPatch != null) {
            if (dynamicPatch.getHasVideo()) {
                return true;
            }
            awemeList = dynamicPatch.getAwemeList();
        } else {
            awemeList = null;
        }
        if (!C410370FwG.LIZ(awemeList)) {
            return true;
        }
        return false;
    }
}
