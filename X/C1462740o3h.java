package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0o3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final /* synthetic */ class C1462740o3h {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ExtendedToolbarButton.HighLightMode.values().length];
        try {
            iArr[ExtendedToolbarButton.HighLightMode.FALSE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.vie.OpenFeatureListItemViewHolderKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
