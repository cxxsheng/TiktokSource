package X;

import com.bytedance.android.live.revenue.platform.network.api.dsl.ContentType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774010UHs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ContentType.values().length];
        try {
            iArr[ContentType.APPLICATION_JSON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.pla.n.api.dsl.PostRequestBuilder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ContentType.FORM_URL_ENCODED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rev1.pla.n.api.dsl.PostRequestBuilder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
