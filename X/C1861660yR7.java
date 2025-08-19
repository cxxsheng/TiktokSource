package X;

import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yR7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1861660yR7 implements Comparator<SessionInteract> {
    public static final C1861660yR7 a = new C1861660yR7();

    @Override // java.util.Comparator
    public final int compare(SessionInteract sessionInteract, SessionInteract sessionInteract2) {
        SessionInteract o1 = sessionInteract;
        SessionInteract o2 = sessionInteract2;
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        long j = o1.c;
        long j2 = o2.c;
        if (j > j2) {
            return -1;
        }
        if (j == j2) {
            return 0;
        }
        return 1;
    }
}
