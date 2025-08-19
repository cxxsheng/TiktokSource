package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.detail.ultra.config.style.DefaultTopNavigationStyle;

/* renamed from: X.0La9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public /* synthetic */ class C549540La9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DefaultTopNavigationStyle.SearchEntranceStyle.values().length];
        try {
            iArr[DefaultTopNavigationStyle.SearchEntranceStyle.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ul.com3.arc.navigation.DefaultStyleTopNavComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
