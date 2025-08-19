package X;

import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;

/* renamed from: X.0WzK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC845430WzK<T> extends EzViewHolder<T> {
    public float visiblePercent;

    public void onCellShow() {
    }

    public void onVisiblePercentageChanged(float f, float f2) {
        float f3 = this.visiblePercent;
        float f4 = f * f2;
        this.visiblePercent = f4;
        if (f3 < 0.1d && f4 > 0.1d) {
            onCellShow();
        }
    }
}
