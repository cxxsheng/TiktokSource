package X;

import android.os.IBinder;
import com.GlobalProxyLancet;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02VP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02VP {
    public final Map<String, C02VS> LIZ = new HashMap();

    public final void LIZ() {
        if (((HashMap) this.LIZ).size() == 0) {
            return;
        }
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.ServiceManager");
        Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getService", String.class);
        Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("sCache");
        declaredField.setAccessible(true);
        Map map = (Map) declaredField.get(null);
        for (Map.Entry entry : ((HashMap) this.LIZ).entrySet()) {
            Object key = entry.getKey();
            C02VS c02vs = (C02VS) entry.getValue();
            C02VQ c02vq = new C02VQ((IBinder) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{key}), c02vs);
            IBinder iBinder = (IBinder) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getClassLoader(), new Class[]{IBinder.class}, c02vq);
            c02vq.b = iBinder;
            map.put(key, iBinder);
        }
    }
}
