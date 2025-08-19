package X;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19950412ux extends C0ISC {
    public static final C19950512uy LIZLLL = new Object() { // from class: X.12uy
    };
    public static final ConcurrentLinkedDeque<C19950412ux> LJ = new ConcurrentLinkedDeque<>();
    public static boolean LJFF;
    public final String LIZIZ;
    public final List<String> LIZJ;

    public C19950412ux(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZIZ = userId;
        this.LIZJ = new ArrayList();
    }
}
