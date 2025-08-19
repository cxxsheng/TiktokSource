package X;

import com.ss.android.ugc.aweme.feed.fakeicon.ActionType;
import com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation;
import com.ss.android.ugc.aweme.feed.fakeicon.FakeIconStatusSore;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0I7J, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I7J {
    public static AppIconLocation LIZ = AppIconLocation.DEFAULT;

    public static Map LIZ(ActionType actionType) {
        String str;
        String str2;
        Pair[] pairArr = new Pair[3];
        int i = C0I7K.LIZIZ[actionType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str = "stay_duration";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "follow";
            }
        } else {
            str = "like";
        }
        pairArr[0] = TuplesKt.to("show_reason", str);
        int i2 = C0I7K.LIZ[LIZ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                str2 = "other";
            } else {
                str2 = "desktop";
            }
        } else {
            str2 = "folder";
        }
        pairArr[1] = TuplesKt.to("lanuch_type", str2);
        pairArr[2] = TuplesKt.to("show_times", String.valueOf(FakeIconStatusSore.LIZIZ()));
        return MapsKt__MapsKt.mapOf(pairArr);
    }
}
