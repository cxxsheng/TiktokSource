package X;

import com.bytedance.bdp.appbase.location.contextservice.entity.LocationEntity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0JWc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C497470JWc {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LocationEntity.FailType.values().length];
        try {
            iArr[LocationEntity.FailType.LOCATE_FAIL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.loc2.GetLocationApiHandler$doHandleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
