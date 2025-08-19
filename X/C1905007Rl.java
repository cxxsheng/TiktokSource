package X;

import io.reactivex.subjects.CompletableSubject;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07Rl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1905007Rl {
    public static boolean LIZ;
    public static CompletableSubject LIZIZ;
    public static boolean LIZJ;

    @JvmStatic
    public static final void LIZ() {
        if (LIZ && !LIZJ) {
            LIZJ = true;
            CompletableSubject completableSubject = LIZIZ;
            if (completableSubject != null) {
                completableSubject.onComplete();
            }
        }
    }
}
