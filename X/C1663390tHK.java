package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("AWEPhotoBackgroundColorOptimize")
/* renamed from: X.0tHK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663390tHK {
    public static final C1664900tJl LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        C1664900tJl c1664900tJl = new C1664900tJl(0, 20, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, CollectionsKt__CollectionsKt.emptyList());
        boolean z2 = true;
        C1664900tJl c1664900tJl2 = (C1664900tJl) ABManager.getInstance().getValueSafely(true, "AWEPhotoBackgroundColorOptimize", 31744, C1664900tJl.class, c1664900tJl);
        if (c1664900tJl2 != null) {
            c1664900tJl = c1664900tJl2;
        }
        LIZ = c1664900tJl;
        if (c1664900tJl.LJIIJ() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (c1664900tJl.LJIIJ() != 2) {
            z2 = false;
        }
        LIZJ = z2;
    }
}
