package X;

import com.bytedance.android.blender.base.core.ability.BlenderFetchScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1A9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2178881A9b {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BlenderFetchScene.values().length];
        try {
            iArr[BlenderFetchScene.PREFETCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.tak.sto.abi.StoreBlenderFetchAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BlenderFetchScene.RELOAD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.tak.sto.abi.StoreBlenderFetchAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
