package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.099y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23691099y {
    public static final Long LIZ(Aweme aweme) {
        MixStatisStruct mixStatisStruct;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
            return Long.valueOf(mixStatisStruct.currentEpisode);
        }
        return null;
    }
}
