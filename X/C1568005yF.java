package X;

import com.bytedance.android.livesdk.chatroom.ui.framework.base.SceneType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.05yF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1568005yF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SceneType.values().length];
        try {
            iArr[SceneType.ANCHOR_PORTRAIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.InteractionComponentInfos$componentMap$58$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SceneType.AUDIENCE_PORTRAIT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ui.fra1.InteractionComponentInfos$componentMap$58$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
