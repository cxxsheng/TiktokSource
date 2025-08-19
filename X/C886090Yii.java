package X;

import android.util.SparseArray;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import java.lang.ref.WeakReference;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Yii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886090Yii {
    public static final int LJ = RangesKt___RangesKt.coerceAtMost(ScreenUtils.getScreenWidth(), ScreenUtils.getScreenHeight()) / 4;
    public WeakReference<CachalotFeedViewModule> LIZJ;
    public final SparseArray<Boolean> LIZ = new SparseArray<>();
    public final int[] LIZIZ = {-1, -2, 1, 2};
    public final int[] LIZLLL = {-3, -2, -1, 1, 2, 3};

    public final C0ZF3 LIZ() {
        C0Z65 c0z65;
        CachalotFeedViewModule cachalotFeedViewModule;
        WeakReference<CachalotFeedViewModule> weakReference = this.LIZJ;
        if (weakReference != null && (cachalotFeedViewModule = weakReference.get()) != null) {
            c0z65 = cachalotFeedViewModule.f;
        } else {
            c0z65 = null;
        }
        if (!(c0z65 instanceof C0ZF3)) {
            return null;
        }
        return (C0ZF3) c0z65;
    }
}
