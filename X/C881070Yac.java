package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.detail.SearchFixOwnStreamBackAnchorExperiment;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Yac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881070Yac {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        Integer num;
        if (!((Boolean) SearchFixOwnStreamBackAnchorExperiment.LIZ.getValue()).booleanValue() || aweme == null || (num = (Integer) aweme.getOtherParam("from_search_own_stream")) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }
}
