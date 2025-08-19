package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.KeyuserFeedGuide;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cwz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035740cwz {
    public static int LIZ;

    public static boolean LIZ(Aweme aweme) {
        KeyuserFeedGuide keyuserFeedGuide;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        PoiBizStruct poiBizStruct = aweme.getPoiBizStruct();
        if (poiBizStruct != null && (keyuserFeedGuide = poiBizStruct.getKeyuserFeedGuide()) != null && LIZ < keyuserFeedGuide.getTimes()) {
            return true;
        }
        return false;
    }
}
