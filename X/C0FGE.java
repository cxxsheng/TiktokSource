package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0FGE, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0FGE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CardScene.values().length];
        try {
            iArr[CardScene.ENTER_ROOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.km.sh.l.n.ECKMPNetworkApi$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CardScene.MARKETING_MESSAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.km.sh.l.n.ECKMPNetworkApi$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
