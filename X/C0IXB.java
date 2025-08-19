package X;

import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0IXB, reason: invalid class name */
/* loaded from: classes4.dex */
public /* synthetic */ class C0IXB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TriggerType.values().length];
        try {
            iArr[TriggerType.silence.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.req5.MiniAppMetaRequester$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TriggerType.preload.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.pk.req5.MiniAppMetaRequester$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
