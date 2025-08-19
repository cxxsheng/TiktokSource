package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.ability.OperationEnum;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1Fop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public /* synthetic */ class C2322481Fop {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OperationEnum.values().length];
        try {
            iArr[OperationEnum.ADD_QUERY_ITEM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.hu.abi.HunterDecodeBundleAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OperationEnum.DELETE_QUERY_ITEM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.hu.abi.HunterDecodeBundleAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
