package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.ConflictStrategy;

/* renamed from: X.0rZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597910rZi {
    public static final ConflictStrategy LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return ConflictStrategy.QUEUE;
                }
                return ConflictStrategy.INTERRUPT;
            }
            return ConflictStrategy.QUEUE;
        }
        return ConflictStrategy.DISCARD;
    }
}
