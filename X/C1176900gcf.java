package X;

import android.animation.TypeEvaluator;
import android.view.View;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gcf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1176900gcf extends PropertyHolder<Integer> {
    public final List<View> LJII;
    public final HashSet<Integer> LJIIIIZZ;

    public void LJIIJ() {
        for (View view : this.LJII) {
            if (view != null) {
                view.setBackground(null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
    public final void LJIIIIZZ(Integer num) {
        int iIntValue = num.intValue();
        if (LJIIIZ()) {
            LJIIJ();
        } else {
            if (!Intrinsics.areEqual(this.LJ, this.LIZ)) {
                return;
            }
            LJIIJJI(iIntValue);
        }
    }

    public void LJIIJJI(int i) {
        Integer numValueOf;
        for (View view : this.LJII) {
            HashSet<Integer> hashSet = this.LJIIIIZZ;
            if (view != null) {
                numValueOf = Integer.valueOf(view.getId());
            } else {
                numValueOf = null;
            }
            if (CollectionsKt___CollectionsKt.contains(hashSet, numValueOf)) {
                if (view != null) {
                    view.setBackground(null);
                }
            } else if (view != null) {
                view.setBackgroundColor(i);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1176900gcf(int i, int i2, TypeEvaluator<Integer> typeEvaluator, List<? extends View> targetViews) {
        super(Integer.valueOf(i), Integer.valueOf(i2), typeEvaluator);
        Intrinsics.checkNotNullParameter(targetViews, "targetViews");
        this.LJII = targetViews;
        this.LJIIIIZZ = new HashSet<>();
        for (View view : CollectionsKt___CollectionsKt.filterNotNull(targetViews)) {
            if (view.getBackground() == null) {
                this.LJIIIIZZ.add(Integer.valueOf(view.getId()));
            }
        }
    }
}
