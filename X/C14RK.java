package X;

import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.cathy.core.ThemeCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.14RK, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14RK implements C14RH {
    public static boolean LIZLLL = true;
    public static C14RK LJ;
    public static final C14RN LJFF = new C14RN();
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public static C14RK LIZ() {
        if (LJ == null) {
            synchronized (C14RK.class) {
                if (LJ == null) {
                    LIZIZ(LJFF);
                }
            }
        }
        return LJ;
    }

    public C14RK(C14RN c14rn) {
        this.LIZ = c14rn.LIZ;
        this.LIZIZ = c14rn.LIZJ;
        this.LIZJ = c14rn.LIZLLL;
        C14RG c14rg = c14rn.LJ;
        if (c14rg != null) {
            C14RF.LIZ = c14rg;
        }
        C14RD c14rd = c14rn.LJFF;
        if (c14rd != null) {
            C14RF.LIZIZ = c14rd;
        }
    }

    public static void LIZIZ(C14RN c14rn) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Field fieldLIZIZ;
        boolean z = false;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.Resources$Theme");
            C14RL.LIZLLL = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            fieldLIZIZ = C639502Us.LIZIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "this$0");
            C14RL.LJIILIIL = fieldLIZIZ;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.cat15.co.ReflectionPart", "inenv", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            C14RL.LJIILL = false;
            C14RF.LIZIZ("Cathy", "initHook fail", e);
            C14RD c14rd = C14RF.LIZIZ;
            if (c14rd != null) {
                c14rd.LIZIZ();
            }
        }
        if (fieldLIZIZ == null) {
            C14RL.LJIILL = false;
            LIZLLL = z;
            C14RC.LIZIZ(c14rn.LIZIZ, c14rn.LIZ);
            C14RK c14rk = new C14RK(c14rn);
            ThemeCache.LIZ = c14rk;
            LJ = c14rk;
        }
        Class cls = Long.TYPE;
        Class cls2 = Integer.TYPE;
        Method declaredMethod = AssetManager.class.getDeclaredMethod("applyStyle", cls, cls2, cls2, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.XmlBlock$Parser"), int[].class, cls, cls);
        C14RL.LJII = declaredMethod;
        declaredMethod.setAccessible(true);
        C14RL.LJIIIIZZ = C639502Us.LIZIZ(TypedArray.class, "mTheme");
        C14RL.LJIIIZ = C639502Us.LIZIZ(TypedArray.class, "mDataAddress");
        C14RL.LJIIJ = C639502Us.LIZIZ(TypedArray.class, "mIndicesAddress");
        C14RL.LJIIJJI = C639502Us.LIZLLL(TypedArray.class, "resize", cls2);
        Field declaredField = C14RL.LIZLLL.getClass().getDeclaredField("accessFlags");
        declaredField.setAccessible(true);
        declaredField.set(C14RL.LIZLLL, Integer.valueOf(((Integer) declaredField.get(C14RL.LIZLLL)).intValue() & (-17)));
        C14RL.LIZ = C639502Us.LIZLLL(C14RL.LIZLLL, "setImpl", GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.ResourcesImpl$ThemeImpl"));
        int i = Build.VERSION.SDK_INT;
        C14RL.LJIILJJIL = i;
        if (i >= 31) {
            Field fieldLIZJ = C639502Us.LIZJ(C14RL.LIZLLL, "mLock");
            C14RL.LJFF = fieldLIZJ;
            C14RL.LIZ(fieldLIZJ);
        }
        Field declaredField2 = Resources.class.getDeclaredField("mResourcesImpl");
        C14RL.LIZIZ = declaredField2;
        declaredField2.setAccessible(true);
        C14RL.LIZJ = C639502Us.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.ResourcesImpl"), "newThemeImpl", new Class[0]);
        C14RL.LJ = C639502Us.LIZLLL(Resources.Theme.class, "getNativeTheme", new Class[0]);
        C14RL.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.cathy.core.DerivedTheme");
        C14RL.LIZ(C14RL.LJIILIIL);
        C14RL.LJIILL = true;
        z = C14RL.LJIILL;
        LIZLLL = z;
        C14RC.LIZIZ(c14rn.LIZIZ, c14rn.LIZ);
        C14RK c14rk2 = new C14RK(c14rn);
        ThemeCache.LIZ = c14rk2;
        LJ = c14rk2;
    }
}
