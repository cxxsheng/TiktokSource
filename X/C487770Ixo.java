package X;

import com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Ixo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C487770Ixo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OpenSchemaError.values().length];
        try {
            iArr[OpenSchemaError.HOST_CANNOT_OPEN_SCHEMA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.cp.im.com.ha.inn3.OpenSchemaUtil$openSchema$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
