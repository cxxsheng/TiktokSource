package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0eUG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1094810eUG {
    public static C1094810eUG LIZIZ;
    public final List<Integer> LIZ = new ArrayList();

    public static C1094810eUG LIZ() {
        if (LIZIZ == null) {
            synchronized (C1094810eUG.class) {
                LIZIZ = new C1094810eUG();
            }
        }
        return LIZIZ;
    }
}
