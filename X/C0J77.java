package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0J77, reason: invalid class name */
/* loaded from: classes4.dex */
public /* synthetic */ class C0J77 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OpenSchemaError.values().length];
        try {
            iArr[OpenSchemaError.HOST_CANNOT_OPEN_SCHEMA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.ScCommonModule$openSchema$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
