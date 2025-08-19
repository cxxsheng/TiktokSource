package X;

import com.bytedance.android.livesdk.chatroom.room.SchemaStreamRequestManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Zcr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C907940Zcr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SchemaStreamRequestManager.State.values().length];
        try {
            iArr[SchemaStreamRequestManager.State.Done.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.SchemaStreamRequestManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SchemaStreamRequestManager.State.Fetching.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.r.SchemaStreamRequestManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
