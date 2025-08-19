package X;

import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07Kz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1888207Kz {
    @JvmStatic
    public static MultiTabType LIZ(long j) {
        MultiTabType[] multiTabTypeArrValues = MultiTabType.values();
        ArrayList arrayList = new ArrayList(multiTabTypeArrValues.length);
        for (MultiTabType multiTabType : multiTabTypeArrValues) {
            if (multiTabType.getTabId() == j) {
                return multiTabType;
            }
            arrayList.add(Unit.INSTANCE);
        }
        return MultiTabType.NONE;
    }
}
