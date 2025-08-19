package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.05Dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1360005Dv {
    public static String LIZ = "";
    public static long LIZIZ;

    public static void LIZ(DataCenter dataCenter, int i, Integer num, int i2) {
        String str;
        int iIntValue;
        Object obj;
        if (dataCenter == null) {
            return;
        }
        C1721806hx c1721806hxLIZ = C1721806hx.LIZ(dataCenter);
        String str2 = "click";
        if (i == 0) {
            str = "click";
        } else if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "counterclockwise_slide";
            }
        } else {
            str = "clockwise_slide";
        }
        LIZ = str;
        Pair[] pairArr = new Pair[4];
        if (i == 2 || i == 3) {
            str2 = "auto";
        }
        pairArr[0] = TuplesKt.to("change_way", str2);
        long j = 0;
        if (LIZIZ != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = jCurrentTimeMillis - LIZIZ;
            LIZIZ = jCurrentTimeMillis;
            j = j2 / 1000;
        }
        pairArr[1] = TuplesKt.to("duration", String.valueOf(j));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        String str3 = "4";
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                obj = "0";
            } else if (iIntValue == 6) {
                obj = "3";
            } else if (iIntValue != 8) {
                obj = "4";
            } else {
                obj = "2";
            }
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("room_orientation_before", obj);
        if (i2 != 0) {
            if (i2 == 1) {
                str3 = "0";
            } else if (i2 == 6) {
                str3 = "3";
            } else if (i2 == 8) {
                str3 = "2";
            }
        } else {
            str3 = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("room_orientation_after", str3);
        c1721806hxLIZ.LIZLLL("screen_rotate", MapsKt__MapsKt.hashMapOf(pairArr), new Object[0]);
    }
}
