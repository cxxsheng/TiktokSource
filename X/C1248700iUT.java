package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import kotlin.TypeCastException;

/* renamed from: X.0iUT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248700iUT {
    public static AbstractC1248690iUS LIZ() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        AbstractC1248690iUS abstractC1248690iUS;
        Object objNewInstance;
        try {
            objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.helios.sdk.jsb.JsbEventFetcherImpl").getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.api.con37.JsbEventFetcher$Companion", "g", "java/lang/Exception", ProfileManager.VERSION);
            abstractC1248690iUS = null;
        }
        if (objNewInstance != null) {
            abstractC1248690iUS = (AbstractC1248690iUS) objNewInstance;
            AbstractC1248690iUS.INSTANCE = abstractC1248690iUS;
            return abstractC1248690iUS;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.JsbEventFetcher");
    }
}
