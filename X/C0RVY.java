package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RVY, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RVY extends C0G78 {
    public static final C0RVY LIZ = new C0RVY();
    public static final Set<C0JXK> LIZIZ = new LinkedHashSet();

    @Override // X.C0G78
    public final boolean LIZ(Effect sticker, String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Iterator<C0JXK> it = LIZIZ.iterator();
        while (it.hasNext()) {
            if (it.next().LLLJ(sticker, category)) {
                return true;
            }
        }
        return false;
    }
}
