package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* renamed from: X.0m9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389630m9m {
    public static long LIZ(TemplateModel templateModel) throws NoSuchFieldException, SecurityException {
        if (templateModel == null) {
            return 0L;
        }
        try {
            Field declaredField = TemplateModel.class.getDeclaredField("LIZ");
            if (declaredField == null) {
                return 0L;
            }
            declaredField.setAccessible(true);
            return declaredField.getLong(templateModel);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.cutsameconsumer.TemplateConsumerJNIUtils", "getTemplateModelCPtr", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0L;
        }
    }
}
