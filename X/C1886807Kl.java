package X;

import android.util.LongSparseArray;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabTraceMonitor;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1886807Kl {
    public static final LongSparseArray<ArrayList<C1887007Kn>> LIZ = new LongSparseArray<>();

    public static void LIZ(long j, TabTraceMonitor.MultitabLinkEvent event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (j != 0) {
            LongSparseArray<ArrayList<C1887007Kn>> longSparseArray = LIZ;
            ArrayList<C1887007Kn> arrayList = longSparseArray.get(j);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(new C1887007Kn(event, str));
            longSparseArray.put(j, arrayList);
        }
    }
}
