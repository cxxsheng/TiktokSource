package X;

import com.bytedance.android.window.shop.home.presenter.AbsECWindowPresenter;
import kotlin.Pair;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Noo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC609590Noo extends AbsECWindowPresenter {
    @Override // com.bytedance.android.window.shop.home.presenter.AbsECWindowPresenter
    public final float U() {
        return 1.0f;
    }

    @Override // com.bytedance.android.window.shop.home.presenter.AbsECWindowPresenter
    public final float i0(int i) {
        Pair<Integer, Integer> value;
        if (i <= 0 || (value = a0().w.getValue()) == null) {
            return 0.0f;
        }
        int iAbs = Math.abs(value.getFirst().intValue());
        if (a0().il1()) {
            if (iAbs > e0()) {
                iAbs -= e0();
            } else {
                iAbs = 0;
            }
        }
        return RangesKt___RangesKt.coerceAtMost(iAbs / i, 1.0f);
    }
}
