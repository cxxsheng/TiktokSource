package X;

import android.view.View;
import com.GlobalProxyLancet;
import java.lang.reflect.Field;

/* renamed from: X.1Eg8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2291611Eg8 {
    public static final Field LIZ;
    public static final Field LIZIZ;
    public static final Field LIZJ;
    public static final boolean LIZLLL;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            LIZ = declaredField;
            declaredField.setAccessible(true);
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.View$AttachInfo");
            Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mStableInsets");
            LIZIZ = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mContentInsets");
            LIZJ = declaredField3;
            declaredField3.setAccessible(true);
            LIZLLL = true;
        } catch (ReflectiveOperationException unused) {
        }
    }
}
