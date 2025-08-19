package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_top_style")
/* renamed from: X.1438, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1438 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    static {
        boolean z;
        AnonymousClass1439 anonymousClass1439 = new AnonymousClass1439(false, false, false, false);
        AnonymousClass1439 anonymousClass14392 = (AnonymousClass1439) ABManager.getInstance().getValueSafely(true, "follow_top_style", 31744, AnonymousClass1439.class, anonymousClass1439);
        if (anonymousClass14392 != null) {
            anonymousClass1439 = anonymousClass14392;
        }
        LIZ = anonymousClass1439.LIZIZ();
        LIZIZ = anonymousClass1439.LIZLLL();
        LIZJ = anonymousClass1439.LIZJ();
        if (!anonymousClass1439.LIZ() && !anonymousClass1439.LIZJ()) {
            z = false;
        } else {
            z = true;
        }
        LIZLLL = z;
    }
}
