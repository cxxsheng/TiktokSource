package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1987507ji {

    @SerializedName("auto_report_event_list")
    public final List<String> LIZ;

    @SerializedName("widget_click_event_monitor_mode")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1987507ji) {
            return CheckNpe.checkEqual(((C1987507ji) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WidgetEventConfig:%s,%s", LIZIZ());
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1987507ji() {
        this(CollectionsKt__CollectionsKt.emptyList(), 0);
    }

    public C1987507ji(List<String> autoReportEventList, int i) {
        Intrinsics.checkNotNullParameter(autoReportEventList, "autoReportEventList");
        this.LIZ = autoReportEventList;
        this.LIZIZ = i;
    }
}
