package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("search_life_pre_fetch_coupon_scene_list")
/* renamed from: X.01Bu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C335501Bu {

    @Group(isDefault = true, value = "")
    public static final String[] LIZ;
    public static final String[] LIZIZ;

    static {
        String[] strArr;
        String[] strArr2 = {"homepage_life"};
        LIZ = strArr2;
        try {
            strArr = (String[]) ABManager.getInstance().getValueSafely(true, "search_life_pre_fetch_coupon_scene_list", 31744, strArr2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ent.p.sea.sea1.discount.SearchLifePrefetchWhitelistSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            strArr = LIZ;
        }
        LIZIZ = strArr;
    }
}
