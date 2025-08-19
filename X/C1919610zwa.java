package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("locallife_shelf_paging_config")
/* renamed from: X.0zwa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919610zwa {

    @Group(isDefault = true, value = "生效")
    public static final C1919620zwb LIZ = new C1919620zwb(20, 20, 10, 8);

    @JvmStatic
    public static final C1919620zwb LIZ() {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1919620zwb c1919620zwb = LIZ;
            C1919620zwb c1919620zwb2 = (C1919620zwb) aBManager.getValueSafely(true, "locallife_shelf_paging_config", 31744, C1919620zwb.class, c1919620zwb);
            if (c1919620zwb2 != null) {
                return c1919620zwb2;
            }
            return c1919620zwb;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.LiveLocalLifeShelfPagingSize", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
