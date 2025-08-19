package X;

import android.util.SparseArray;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06jM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1730506jM {
    public static C1730606jN LIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        SparseArray<C1730606jN> sparseArray = C1730606jN.d;
        C1730606jN c1730606jN = sparseArray.get(dataCenter.hashCode());
        if (c1730606jN != null) {
            return c1730606jN;
        }
        C1730606jN c1730606jN2 = new C1730606jN();
        sparseArray.put(dataCenter.hashCode(), c1730606jN2);
        return c1730606jN2;
    }
}
