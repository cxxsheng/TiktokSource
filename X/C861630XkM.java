package X;

import android.view.View;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0XkM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861630XkM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final View view, final Integer num, final String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (view != null) {
            final Integer num2 = null;
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0XkL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iIntValue;
                    Integer numValueOf;
                    View view2 = view;
                    Integer numValueOf2 = num2;
                    Integer num3 = num;
                    int iIntValue2 = 0;
                    if (numValueOf2 != null || (view2 != null && (numValueOf2 = Integer.valueOf(view2.getWidth())) != null)) {
                        iIntValue = numValueOf2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Integer numValueOf3 = Integer.valueOf(iIntValue);
                    if (num3 != null) {
                        iIntValue2 = num3.intValue();
                    } else if (view2 != null && (numValueOf = Integer.valueOf(view2.getHeight())) != null) {
                        iIntValue2 = numValueOf.intValue();
                    }
                    Pair pair = new Pair(numValueOf3, Integer.valueOf(iIntValue2));
                    SearchTouchDelegate.LIZJ(new SearchTouchDelegate(), view, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), null, tag, 8);
                }
            });
        }
    }
}
