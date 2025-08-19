package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.078m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18557078m {
    public final ConcurrentHashMap<Long, C1771906q2> LIZ = new ConcurrentHashMap<>();

    public final synchronized void LIZIZ() {
        C078V c078v;
        Collection<C1771906q2> collectionValues = this.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (C1771906q2 c1771906q2 : collectionValues) {
            ExtendedToolbarButton extendedToolbarButton = c1771906q2.g;
            if (extendedToolbarButton != null && (c078v = c1771906q2.f) != null) {
                c078v.LJJIIJZLJL(extendedToolbarButton, c1771906q2);
            }
        }
        this.LIZ.clear();
    }

    public final synchronized void LIZJ(long j) {
        ExtendedToolbarButton extendedToolbarButton;
        C078V c078v;
        if (this.LIZ.contains(Long.valueOf(j))) {
            C1771906q2 c1771906q2 = this.LIZ.get(Long.valueOf(j));
            if (c1771906q2 != null && (extendedToolbarButton = c1771906q2.g) != null && (c078v = c1771906q2.f) != null) {
                c078v.LJJIIJZLJL(extendedToolbarButton, c1771906q2);
            }
            this.LIZ.remove(Long.valueOf(j));
        }
    }

    public final synchronized void LIZ(ExtendedToolbarButton.NetworkIcon toolbar, C1771906q2 behavior) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        C078V c078v = behavior.f;
        if (c078v != null) {
            c078v.LIZIZ(toolbar, behavior);
        }
        behavior.g = toolbar;
        this.LIZ.put(Long.valueOf(behavior.b), behavior);
    }
}
