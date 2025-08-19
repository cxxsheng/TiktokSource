package X;

import com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Ixm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C487750Ixm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OpenSchemaError.values().length];
        try {
            iArr[OpenSchemaError.HOST_CANNOT_OPEN_SCHEMA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.i.InvokePlatformIMContainerApiHandler$handleApi$1$onSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
