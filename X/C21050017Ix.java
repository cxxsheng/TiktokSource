package X;

import com.bytedance.android.livesdk.interactivity.medialink.widget.mixer.WindowsPosition;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17Ix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C21050017Ix {

    @SerializedName("mic_config")
    public List<C17J4> LIZ = new ArrayList();

    public void LJ() {
    }

    public C21050017Ix() {
        LJ();
    }

    public final void LJFF(List<C17J4> list) {
        this.LIZ = list;
    }

    public final double LIZLLL(int i) {
        return LIZ(RangesKt___RangesKt.coerceAtLeast(i, 2)).LIZIZ();
    }

    public final C17J4 LIZ(int i) {
        C17J4 c17j4;
        int i2 = 4;
        if (i <= 4) {
            i2 = i;
        }
        if (i < 1) {
            i2 = 1;
        }
        List<C17J4> list = this.LIZ;
        if (list == null || (c17j4 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list, i2 - 1)) == null) {
            return new C17J4();
        }
        return c17j4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final C17J4 LIZIZ(WindowsPosition windowsPosition) {
        C17J4 c17j4;
        Intrinsics.checkNotNullParameter(windowsPosition, "windowsPosition");
        switch (C21050117Iy.LIZ[windowsPosition.ordinal()]) {
            case 1:
                List<C17J4> list = this.LIZ;
                if (list != null) {
                    c17j4 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                    break;
                }
                return new C17J4();
            case 2:
            case 3:
                List<C17J4> list2 = this.LIZ;
                if (list2 != null) {
                    c17j4 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list2, 1);
                    break;
                }
                return new C17J4();
            case 4:
            case 5:
            case 6:
                List<C17J4> list3 = this.LIZ;
                if (list3 != null) {
                    c17j4 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list3, 2);
                    break;
                }
                return new C17J4();
            case 7:
            case 8:
            case 9:
            case 10:
                List<C17J4> list4 = this.LIZ;
                if (list4 != null) {
                    c17j4 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list4, 3);
                    break;
                }
                return new C17J4();
            default:
                return new C17J4();
        }
        if (c17j4 != null) {
            return c17j4;
        }
        return new C17J4();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final C17J5 LIZJ(WindowsPosition position) {
        C17J4 c17j4;
        List<C17J5> listLIZ;
        C17J5 c17j5;
        C17J4 c17j42;
        List<C17J5> listLIZ2;
        C17J4 c17j43;
        List<C17J5> listLIZ3;
        C17J4 c17j44;
        List<C17J5> listLIZ4;
        C17J4 c17j45;
        List<C17J5> listLIZ5;
        C17J4 c17j46;
        List<C17J5> listLIZ6;
        C17J4 c17j47;
        List<C17J5> listLIZ7;
        C17J4 c17j48;
        List<C17J5> listLIZ8;
        C17J4 c17j49;
        List<C17J5> listLIZ9;
        C17J4 c17j410;
        List<C17J5> listLIZ10;
        Intrinsics.checkNotNullParameter(position, "position");
        switch (C21050117Iy.LIZ[position.ordinal()]) {
            case 1:
                List<C17J4> list = this.LIZ;
                if (list != null && (c17j4 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (listLIZ = c17j4.LIZ()) != null) {
                    c17j5 = (C17J5) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0);
                    break;
                }
                return new C17J5();
            case 2:
                List<C17J4> list2 = this.LIZ;
                if (list2 != null && (c17j42 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list2, 1)) != null && (listLIZ2 = c17j42.LIZ()) != null) {
                    c17j5 = (C17J5) CollectionsKt___CollectionsKt.getOrNull(listLIZ2, 0);
                    break;
                }
                return new C17J5();
            case 3:
                List<C17J4> list3 = this.LIZ;
                if (list3 != null && (c17j43 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list3, 1)) != null && (listLIZ3 = c17j43.LIZ()) != null) {
                    c17j5 = (C17J5) CollectionsKt___CollectionsKt.getOrNull(listLIZ3, 1);
                    break;
                }
                return new C17J5();
            case 4:
                List<C17J4> list4 = this.LIZ;
                if (list4 != null && (c17j44 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list4, 2)) != null && (listLIZ4 = c17j44.LIZ()) != null) {
                    c17j5 = (C17J5) CollectionsKt___CollectionsKt.getOrNull(listLIZ4, 0);
                    break;
                }
                return new C17J5();
            case 5:
                List<C17J4> list5 = this.LIZ;
                if (list5 != null && (c17j45 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list5, 2)) != null && (listLIZ5 = c17j45.LIZ()) != null) {
                    c17j5 = (C17J5) CollectionsKt___CollectionsKt.getOrNull(listLIZ5, 1);
                    break;
                }
                return new C17J5();
            case 6:
                List<C17J4> list6 = this.LIZ;
                if (list6 != null && (c17j46 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list6, 2)) != null && (listLIZ6 = c17j46.LIZ()) != null) {
                    c17j5 = (C17J5) CollectionsKt___CollectionsKt.getOrNull(listLIZ6, 2);
                    break;
                }
                return new C17J5();
            case 7:
                List<C17J4> list7 = this.LIZ;
                if (list7 != null && (c17j47 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list7, 3)) != null && (listLIZ7 = c17j47.LIZ()) != null) {
                    c17j5 = (C17J5) CollectionsKt___CollectionsKt.getOrNull(listLIZ7, 0);
                    break;
                }
                return new C17J5();
            case 8:
                List<C17J4> list8 = this.LIZ;
                if (list8 != null && (c17j48 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list8, 3)) != null && (listLIZ8 = c17j48.LIZ()) != null) {
                    c17j5 = (C17J5) CollectionsKt___CollectionsKt.getOrNull(listLIZ8, 1);
                    break;
                }
                return new C17J5();
            case 9:
                List<C17J4> list9 = this.LIZ;
                if (list9 != null && (c17j49 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list9, 3)) != null && (listLIZ9 = c17j49.LIZ()) != null) {
                    c17j5 = (C17J5) CollectionsKt___CollectionsKt.getOrNull(listLIZ9, 2);
                    break;
                }
                return new C17J5();
            case 10:
                List<C17J4> list10 = this.LIZ;
                if (list10 != null && (c17j410 = (C17J4) CollectionsKt___CollectionsKt.getOrNull(list10, 3)) != null && (listLIZ10 = c17j410.LIZ()) != null) {
                    c17j5 = (C17J5) CollectionsKt___CollectionsKt.getOrNull(listLIZ10, 3);
                    break;
                }
                return new C17J5();
            default:
                return new C17J5();
        }
        if (c17j5 != null) {
            return c17j5;
        }
        return new C17J5();
    }
}
