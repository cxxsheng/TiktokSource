package X;

import Y.AUListenerS189S0100000_1;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0NNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597260NNx extends DefaultItemAnimator {
    public final List<String> LJIIL = new ArrayList();

    @Override // androidx.recyclerview.widget.SimpleItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder oldHolder, RecyclerView.ViewHolder newHolder, RecyclerView.ItemAnimator.ItemHolderInfo preInfo, RecyclerView.ItemAnimator.ItemHolderInfo postInfo) {
        C597220NNt c597220NNt;
        Intrinsics.checkNotNullParameter(oldHolder, "oldHolder");
        Intrinsics.checkNotNullParameter(newHolder, "newHolder");
        Intrinsics.checkNotNullParameter(preInfo, "preInfo");
        Intrinsics.checkNotNullParameter(postInfo, "postInfo");
        if (newHolder instanceof C597220NNt) {
            c597220NNt = (C597220NNt) newHolder;
        } else {
            c597220NNt = null;
        }
        if (c597220NNt == null || !CollectionsKt___CollectionsKt.contains(this.LJIIL, c597220NNt.u)) {
            return false;
        }
        TypeIntrinsics.asMutableCollection(this.LJIIL).remove(c597220NNt.u);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, c597220NNt.itemView.getHeight());
        valueAnimatorOfInt.setDuration(175L);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(c597220NNt, 62));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c597220NNt.itemView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfInt.start();
        objectAnimatorOfFloat.start();
        return true;
    }
}
