package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.IPSHighlightCompLifecycle$State;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0rUK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1594570rUK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IPSHighlightCompLifecycle$State.values().length];
        try {
            iArr[IPSHighlightCompLifecycle$State.Destroyed.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.highlight.dat.PSHighlightCommonCompLauncher$createComp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
