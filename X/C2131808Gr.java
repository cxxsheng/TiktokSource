package X;

import com.bytedance.android.ec.hybrid.list.entity.dto.SSRDataDecodingFormat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.08Gr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2131808Gr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SSRDataDecodingFormat.values().length];
        try {
            iArr[SSRDataDecodingFormat.DECODE_TYPE_BASE64.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.car.api.ECLynxSsrParam$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
