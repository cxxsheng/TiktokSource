package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0I2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public /* synthetic */ class C464420I2z {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MediaType.values().length];
        try {
            iArr[MediaType.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.med4.rep.in.pro171.DefaultMediaCursorParserProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MediaType.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.med4.rep.in.pro171.DefaultMediaCursorParserProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
