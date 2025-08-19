package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404560mXr {
    public final void LIZIZ(InterfaceC1404590mXu context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.LJJIFFI().feedViewPagerContext().LJIILJJIL(i);
    }

    public final void LIZ(C1404550mXq context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return;
        }
        Iterator<Aweme> it = context.LJJIFFI().feedDataContext().v3().iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getAid(), str)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        int iIntValue = numValueOf.intValue();
        if (iIntValue >= 0 && iIntValue < context.LJJIFFI().feedDataContext().v3().size()) {
            LIZIZ(context, numValueOf.intValue());
        }
    }
}
