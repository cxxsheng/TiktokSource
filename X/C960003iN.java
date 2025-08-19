package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03iN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C960003iN {
    public static final /* synthetic */ int LIZ = 0;

    public static AnimatorSet LIZ(float f, float f2, long j, ArrayList views) {
        Intrinsics.checkNotNullParameter(views, "views");
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Iterator it = views.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(next, "scaleX", f, f2);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(next, "scaleY", f, f2);
                objectAnimatorOfFloat.setRepeatCount(0);
                objectAnimatorOfFloat2.setRepeatCount(0);
                arrayList.add(objectAnimatorOfFloat);
                arrayList.add(objectAnimatorOfFloat2);
            }
        }
        animatorSet.setDuration(j);
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }
}
