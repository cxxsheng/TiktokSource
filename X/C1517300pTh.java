package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.SchemaMonitorEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pTh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1517300pTh {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SchemaMonitorEvent.values().length];
        try {
            iArr[SchemaMonitorEvent.CONVERT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.sc.BulletSchemaMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SchemaMonitorEvent.GENERATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.se.sc.BulletSchemaMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
