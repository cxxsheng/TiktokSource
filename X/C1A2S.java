package X;

import androidx.emoji2.text.EmojiCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A2S, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A2S {
    public static final C1A2S LIZ = new C1A2S();
    public static final C1A2Q LIZIZ = new C1A2Q();

    public final C0EV9<Boolean> LIZ() {
        C1A2Q c1a2q = LIZIZ;
        C0EV9<Boolean> c0ev9 = c1a2q.LIZ;
        if (c0ev9 != null) {
            Intrinsics.checkNotNull(c0ev9);
            return c0ev9;
        }
        if (EmojiCompat.LJIIJ != null) {
            C0EV9<Boolean> c0ev9LIZ = c1a2q.LIZ();
            c1a2q.LIZ = c0ev9LIZ;
            Intrinsics.checkNotNull(c0ev9LIZ);
            return c0ev9LIZ;
        }
        return C1A2U.LIZ;
    }
}
