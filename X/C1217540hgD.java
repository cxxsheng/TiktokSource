package X;

import android.content.Context;
import com.ss.android.ugc.aweme.discover.model.EpisodeData;
import com.ss.android.ugc.aweme.discover.model.LongVideoTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hgD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217540hgD {
    public static final LongVideoTag LIZ(EpisodeData episodeData, Context context) {
        Intrinsics.checkNotNullParameter(episodeData, "<this>");
        if (C0Z8X.LIZ(context)) {
            return episodeData.getPaymentTag();
        }
        return episodeData.getPaymentTagLight();
    }
}
