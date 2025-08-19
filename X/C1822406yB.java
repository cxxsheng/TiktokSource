package X;

import com.bytedance.android.livehostapi.business.shareinter.LiveIMShareContactType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.06yB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1822406yB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveIMShareContactType.values().length];
        try {
            iArr[LiveIMShareContactType.CONTACT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.morepanel.bu.el.AudienceShareIMElement$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveIMShareContactType.MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vie2.to.morepanel.bu.el.AudienceShareIMElement$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveIMShareContactType.RECENT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.vie2.to.morepanel.bu.el.AudienceShareIMElement$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
