package X;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0J22, reason: invalid class name */
/* loaded from: classes4.dex */
public /* synthetic */ class C0J22 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SchemaInfo.Host.values().length];
        try {
            iArr[SchemaInfo.Host.MICROAPP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.f.sha.com9.MicroAppShareCommandDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SchemaInfo.Host.MICROGAME.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.re.dou.f.sha.com9.MicroAppShareCommandDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
