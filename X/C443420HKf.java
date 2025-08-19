package X;

import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import java.lang.reflect.Constructor;

/* renamed from: X.0HKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C443420HKf {
    public Resources LIZ(Resources resources, AssetManager assetManager) throws NoSuchMethodException, SecurityException {
        String name = resources.getClass().getName();
        try {
            Constructor declaredConstructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(name).getDeclaredConstructor(AssetManager.class, DisplayMetrics.class, Configuration.class);
            declaredConstructor.setAccessible(true);
            return (Resources) declaredConstructor.newInstance(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create adapted resources failed: ");
            sb.append(name);
            MiraLogger.LIZIZ("ResourcesFactory", StringBuilderCache.release(sb), e);
            return null;
        }
    }
}
