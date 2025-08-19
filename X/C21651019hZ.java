package X;

import java.util.LinkedList;

/* renamed from: X.19hZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21651019hZ {
    public static volatile C21651019hZ LIZIZ = null;
    public static volatile int LIZJ = 200;
    public final LinkedList<C21650719hW> LIZ = new LinkedList<>();

    public static C21651019hZ LIZ() {
        if (LIZIZ == null) {
            synchronized (C21651019hZ.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C21651019hZ();
                }
            }
        }
        return LIZIZ;
    }
}
