package X;

import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VrI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814970VrI {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("request_count_map")
    public final Map<String, List<Integer>> LIZIZ;

    @SerializedName("enable_first_request_opt")
    public final boolean LIZJ;

    @SerializedName("append_request_count")
    public final int LIZLLL;

    @SerializedName("landscape_request_base_count")
    public final int LJ;

    @SerializedName("vertical_request_base_count")
    public final int LJFF;

    @SerializedName("double_column_request_base_count")
    public final int LJI;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C814970VrI) {
            return CheckNpe.checkEqual(((C814970VrI) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadOutFlowRequestConfig:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C814970VrI() {
        this(false, MapsKt__MapsKt.emptyMap(), false, 2, 7, 4, 3);
    }

    public final int LIZJ(String type, BreakPointClass breakPoint, int i) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(breakPoint, "breakPoint");
        if (this.LIZJ && i == 0) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            AvailableWindowSize availableWindowSizeLJII = DuxWindowAdaptManager.LJII(null);
            float width = availableWindowSizeLJII.getWidth();
            float height = availableWindowSizeLJII.getHeight();
            if (width > height) {
                i3 = this.LJ;
            } else if (width < 600.0f) {
                if (height < 600.0f) {
                    i3 = this.LJI;
                } else if (height < 800.0f) {
                    i3 = this.LJI + 2;
                } else if (height < 960.0f) {
                    i3 = this.LJI + 4;
                } else {
                    i2 = this.LJI;
                    i3 = i2 + 6;
                }
            } else if (height < 800.0f) {
                i3 = this.LJFF;
            } else if (height < 960.0f) {
                i3 = this.LJFF + 3;
            } else {
                i2 = this.LJFF;
                i3 = i2 + 6;
            }
            return i3 + this.LIZLLL;
        }
        if (!Intrinsics.areEqual(breakPoint, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPoint, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPoint, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPoint, BreakPointClass.LJFF)) {
            if (!Intrinsics.areEqual(breakPoint, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPoint, BreakPointClass.LJII) && !Intrinsics.areEqual(breakPoint, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(breakPoint, BreakPointClass.LJIIIZ)) {
                if (Intrinsics.areEqual(breakPoint, BreakPointClass.LJIIJ) || Intrinsics.areEqual(breakPoint, BreakPointClass.LJIIJJI)) {
                    List<Integer> list = this.LIZIZ.get(type);
                    if (list != null && (num6 = (Integer) CollectionsKt___CollectionsKt.getOrNull(list, 2)) != null) {
                        return num6.intValue();
                    }
                    List<Integer> list2 = this.LIZIZ.get("default");
                    if (list2 != null && (num5 = (Integer) CollectionsKt___CollectionsKt.getOrNull(list2, 2)) != null) {
                        return num5.intValue();
                    }
                    return 20;
                }
                return 20;
            }
            List<Integer> list3 = this.LIZIZ.get(type);
            if (list3 != null && (num4 = (Integer) CollectionsKt___CollectionsKt.getOrNull(list3, 1)) != null) {
                return num4.intValue();
            }
            List<Integer> list4 = this.LIZIZ.get("default");
            if (list4 != null && (num3 = (Integer) CollectionsKt___CollectionsKt.getOrNull(list4, 1)) != null) {
                return num3.intValue();
            }
            return 20;
        }
        List<Integer> list5 = this.LIZIZ.get(type);
        if (list5 != null && (num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(list5, 0)) != null) {
            return num2.intValue();
        }
        List<Integer> list6 = this.LIZIZ.get("default");
        if (list6 != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(list6, 0)) != null) {
            return num.intValue();
        }
        return 20;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C814970VrI(boolean z, Map<String, ? extends List<Integer>> requestCountMap, boolean z2, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(requestCountMap, "requestCountMap");
        this.LIZ = z;
        this.LIZIZ = requestCountMap;
        this.LIZJ = z2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
    }
}
