package X;

import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Niu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C605930Niu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WindowLayoutType.values().length];
        try {
            iArr[WindowLayoutType.SINGLECOLUMN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.pro14.pre.ut.ECWindowProductCardEventUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
