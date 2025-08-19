package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.HashSet;

/* renamed from: X.02Ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C639402Ur {
    public static final Field LIZIZ;
    public final HashSet LIZ = new HashSet();

    static {
        try {
            Field declaredField = Class.class.getDeclaredField("dexCache");
            LIZIZ = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.co.DexCacheCleaner", "<clinit>", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
