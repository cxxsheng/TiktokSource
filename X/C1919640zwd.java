package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0zwd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919640zwd {
    public static final C1919630zwc LIZ = new C1919630zwc(20, 20, 10, 8);

    @JvmStatic
    public static final C1919630zwc LIZ() {
        try {
            C1919630zwc c1919630zwc = LIZ;
            C1919630zwc c1919630zwc2 = (C1919630zwc) LiveLifeSaaSUtil.LJII(C1919630zwc.class, c1919630zwc, "locallife_shelf_paging_config");
            if (c1919630zwc2 != null) {
                return c1919630zwc2;
            }
            return c1919630zwc;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.LiveLocalLifeShelfPagingSize", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
