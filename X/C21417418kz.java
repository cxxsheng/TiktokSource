package X;

import com.ss.android.ugc.aweme.commerce.model.CommerceActivityStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18kz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21417418kz {
    static {
        new C21417418kz();
    }

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        if (aweme == null || aweme.getActivityPendant() == null) {
            return false;
        }
        CommerceActivityStruct activityPendant = aweme.getActivityPendant();
        Intrinsics.checkNotNull(activityPendant);
        if (activityPendant.getAppearTime() <= 0) {
            return false;
        }
        return true;
    }
}
