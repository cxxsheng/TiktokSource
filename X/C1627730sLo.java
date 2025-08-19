package X;

import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0sLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final /* synthetic */ class C1627730sLo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IIconModel.EntryEvent.values().length];
        try {
            iArr[IIconModel.EntryEvent.Start.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.sti.TypeMappingsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IIconModel.EntryEvent.End.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.se.sti.TypeMappingsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IIconModel.EntryEvent.Skip.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.rev1.se.sti.TypeMappingsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
