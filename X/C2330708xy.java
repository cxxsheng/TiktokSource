package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.o.oplayer.util.OVideoResolutionUtils;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08xy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2330708xy {
    public static final String LIZIZ(List<? extends ManualResolution> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(OVideoResolutionUtils.LIZLLL((ManualResolution) it.next())));
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public static final String LIZ(Aweme aweme) {
        Video video;
        List<BitRate> rawBitRate;
        if (aweme != null && (video = aweme.getVideo()) != null && (rawBitRate = video.getRawBitRate()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(rawBitRate, 10));
            Iterator<T> it = rawBitRate.iterator();
            while (it.hasNext()) {
                arrayList.add(((BitRate) it.next()).getGearName());
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            if (strJoinToString$default != null) {
                return strJoinToString$default;
            }
        }
        return "";
    }
}
