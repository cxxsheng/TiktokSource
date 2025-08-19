package X;

import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546930LQi {
    public static final <DATA> MaterialSelectedState LIZ(InterfaceC546920LQh<DATA> interfaceC546920LQh, DATA data) {
        Intrinsics.checkNotNullParameter(interfaceC546920LQh, "<this>");
        MaterialSelectedState materialSelectedStateLJ = interfaceC546920LQh.LJ(data);
        if (materialSelectedStateLJ == null) {
            return MaterialSelectedState.NON_SELECTED;
        }
        return materialSelectedStateLJ;
    }
}
