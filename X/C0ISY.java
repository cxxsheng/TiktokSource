package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ISY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ISY {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CtrEventFeatureInfo$WeeklyClickNum:%s", this.LIZ);
    }

    public final List<Integer> LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ctr_weekly_");
        sb.append(this.LIZ);
        String[] strArrLJII = C199926134f.LJII(StringBuilderCache.release(sb));
        if (strArrLJII != null) {
            try {
                ArrayList arrayList = new ArrayList(strArrLJII.length);
                for (String str : strArrLJII) {
                    arrayList.add(Integer.valueOf(Integer.parseInt(str)));
                }
                return arrayList;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fea.inf7.ctr1", "strartint3li", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public C0ISY(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ISY)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0ISY) obj).LIZ}, new Object[]{this.LIZ});
    }
}
