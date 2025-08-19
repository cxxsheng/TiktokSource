package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18So, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21329918So {

    @SerializedName("minute_in_day")
    public final int[] LIZ;

    public C21329918So(int[] minuteInDay) {
        Intrinsics.checkNotNullParameter(minuteInDay, "minuteInDay");
        this.LIZ = minuteInDay;
    }

    public final boolean LIZ(int i) {
        int i2;
        int i3;
        int[] iArr = this.LIZ;
        if (iArr.length != 2 || (i2 = iArr[1]) < (i3 = iArr[0]) || i3 < 0 || i2 >= 1440 || i < 0 || i >= 1440 || i3 > i || i >= i2) {
            return false;
        }
        return true;
    }
}
