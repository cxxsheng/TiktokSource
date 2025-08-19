package X;

import androidx.core.util.Predicate;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.141n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202404141n {
    public static SecType LIZ(int i, C141Y c141y) {
        if (i == -1) {
            for (SecType secType : SecType.LJ) {
                Predicate<Object> predicate = secType.LIZIZ;
                if (predicate != null && predicate.test(c141y)) {
                    return secType;
                }
            }
            return new SecType() { // from class: X.141r
                {
                    SetsKt__SetsKt.emptySet();
                }
            };
        }
        for (SecType secType2 : SecType.LJ) {
            if (secType2.LIZ.contains(Integer.valueOf(i))) {
                return secType2;
            }
        }
        return new SecType() { // from class: X.141r
            {
                SetsKt__SetsKt.emptySet();
            }
        };
    }
}
