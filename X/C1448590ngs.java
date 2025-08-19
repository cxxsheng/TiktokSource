package X;

import com.bytedance.android.livesdkapi.room.handler.viewinterface.ExternalViewGroupAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ngs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1448590ngs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ExternalViewGroupAction.values().length];
        try {
            iArr[ExternalViewGroupAction.Add.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.ada.im.con23.Convertors$ExternalViewGroupListenerConverter$target$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExternalViewGroupAction.Remove.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.ada.im.con23.Convertors$ExternalViewGroupListenerConverter$target$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
