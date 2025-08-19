package X;

import com.bytedance.android.live.broadcast.toolbar.item.LinkVideoToolbarItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1447680nfP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LinkVideoToolbarItem.Companion.LinkState.values().length];
        try {
            iArr[LinkVideoToolbarItem.Companion.LinkState.FIRST_ENTER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.to.it.LinkVideoToolbarItem$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LinkVideoToolbarItem.Companion.LinkState.UN_LINK_VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.to.it.LinkVideoToolbarItem$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LinkVideoToolbarItem.Companion.LinkState.LINK_VIDEO.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.bro.to.it.LinkVideoToolbarItem$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
