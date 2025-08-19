package X;

import android.widget.ImageView;
import androidx.core.util.Pools;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rs5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609300rs5 implements Pools.Pool<ImageView> {
    public final int LIZ;
    public final ImageView[] LIZIZ;
    public int LIZJ;

    @Override // androidx.core.util.Pools.Pool
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final ImageView acquire() {
        int i;
        int i2 = this.LIZJ;
        if (i2 <= 0 || i2 - 1 >= this.LIZ) {
            return null;
        }
        ImageView[] imageViewArr = this.LIZIZ;
        ImageView imageView = imageViewArr[i];
        imageViewArr[i] = null;
        this.LIZJ = i2 - 1;
        return imageView;
    }

    public C1609300rs5(int i) {
        this.LIZ = i;
        this.LIZIZ = new ImageView[i];
    }

    @Override // androidx.core.util.Pools.Pool
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final boolean release(ImageView p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        int i = this.LIZJ;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.LIZIZ[i2] == p0) {
                return false;
            }
        }
        int i3 = this.LIZJ;
        if (i3 >= this.LIZ) {
            return false;
        }
        this.LIZIZ[i3] = p0;
        this.LIZJ = i3 + 1;
        p0.setVisibility(8);
        return true;
    }
}
