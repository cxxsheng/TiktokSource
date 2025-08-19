package X;

import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.DynamicEffectType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Q2R, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0Q2R {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DynamicEffectType.values().length];
        try {
            iArr[DynamicEffectType.ADD_COMPOSER_COEXISTLIST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ef.MultiLinkEffectController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicEffectType.SET_LOKI_EFFECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.pla4.dyn.ef.MultiLinkEffectController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicEffectType.REMOVE_LOKI_EFFECT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.pla4.dyn.ef.MultiLinkEffectController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
