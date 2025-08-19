package X;

import androidx.viewpager.widget.PagerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tYT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1674020tYT extends PagerAdapter {
    public Object LJJ(int i) {
        return Integer.valueOf(i);
    }

    public boolean LJJI(int i, Object obj, int i2, Object obj2) {
        if (obj != null && obj2 != null && Intrinsics.areEqual(obj, obj2)) {
            return true;
        }
        return false;
    }
}
