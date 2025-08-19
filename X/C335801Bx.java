package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("groupbuy_search_refresh_search_bar_scene_list")
/* renamed from: X.01Bx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C335801Bx {
    public static final C335801Bx LIZ = new C335801Bx();

    @Group(isDefault = true, value = "")
    public static final String[] LIZIZ;
    public static final String[] LIZJ;

    static {
        String[] strArr = {"homepage_life"};
        LIZIZ = strArr;
        try {
            String[] strArr2 = (String[]) ABManager.getInstance().getValueSafely(true, "groupbuy_search_refresh_search_bar_scene_list", 31744, strArr);
            if (strArr2 != null) {
                strArr = strArr2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ent.p.ex.SearchLifeSearchBarWordWhitelistSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            strArr = LIZIZ;
        }
        LIZJ = strArr;
    }
}
