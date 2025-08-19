package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;

/* renamed from: X.0osk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final /* synthetic */ class C1494390osk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PoiBizCode.values().length];
        try {
            iArr[PoiBizCode.DELIVER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.plu.DitoPluginKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
