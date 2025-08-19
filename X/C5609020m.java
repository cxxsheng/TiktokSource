package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.020m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5609020m {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List choiceList, int i, Integer num, boolean z) {
        int i2;
        String str;
        Intrinsics.checkNotNullParameter(choiceList, "choiceList");
        if (choiceList.isEmpty()) {
            return;
        }
        if ((choiceList instanceof Collection) && choiceList.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it = choiceList.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (((Number) ((Triple) it.next()).getSecond()).intValue() < i && (i2 = i2 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("first_screen_rate", String.valueOf(i2 / choiceList.size()));
        pairArr[1] = TuplesKt.to("member_list_type", String.valueOf(num));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("is_new_panel", str);
        C1866710yZG.LJFF("select_panel_first_screen_rate", MapsKt__MapsKt.mapOf(pairArr));
    }
}
