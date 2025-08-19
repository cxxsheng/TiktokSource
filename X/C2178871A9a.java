package X;

import com.bytedance.android.blender.base.core.ability.BlenderFetchScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1A9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2178871A9a {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BlenderFetchScene.values().length];
        try {
            iArr[BlenderFetchScene.PREFETCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.tak.cha1.abi.ChannelBlenderFetchAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BlenderFetchScene.RELOAD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.tak.cha1.abi.ChannelBlenderFetchAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
