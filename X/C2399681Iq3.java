package X;

import com.facebook.imagepipeline.systrace.DefaultFrescoSystrace;

/* renamed from: X.1Iq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2399681Iq3 {
    public static final InterfaceC2399661Iq1 NO_OP_ARGS_BUILDER = new InterfaceC2399661Iq1() { // from class: X.1Iq2
    };
    public static volatile DefaultFrescoSystrace LIZ = null;

    public static void endSection() {
        LIZ().endSection();
    }

    public static boolean isTracing() {
        return LIZ().isTracing();
    }

    public static InterfaceC2399691Iq4 LIZ() {
        if (LIZ == null) {
            synchronized (C2399681Iq3.class) {
                if (LIZ == null) {
                    LIZ = new DefaultFrescoSystrace();
                }
            }
        }
        return LIZ;
    }

    public static void beginSection(String str) {
        LIZ().beginSection(str);
    }
}
