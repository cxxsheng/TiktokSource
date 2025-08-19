package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("search_feed_image_preload")
/* renamed from: X.0YdK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882750YdK {

    @Group(isDefault = true, value = "默认值")
    public static final C882770YdM LIZ;
    public static final C882770YdM LIZIZ;
    public static final int LIZJ;
    public static final boolean LIZLLL;

    static {
        C882770YdM c882770YdM = new C882770YdM();
        LIZ = c882770YdM;
        C882770YdM c882770YdM2 = (C882770YdM) ABManager.getInstance().getValueSafely(true, "search_feed_image_preload", 31744, C882770YdM.class, c882770YdM);
        if (c882770YdM2 != null) {
            c882770YdM = c882770YdM2;
        }
        LIZIZ = c882770YdM;
        LIZJ = c882770YdM.LIZ();
        LIZLLL = c882770YdM.LIZIZ();
    }
}
