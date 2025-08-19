package X;

import com.GlobalProxyLancet;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* renamed from: X.0Wf4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832870Wf4 {
    public static boolean LIZ;
    public static Class LIZIZ;
    public static Object LIZJ;
    public static Field LIZLLL;
    public static Class LJ;
    public static boolean LJFF;

    public static void LIZ() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        if (!LJFF) {
            if (!LIZ) {
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowManagerGlobal");
                    LIZLLL = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mViews");
                    Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("sDefaultWindowManager");
                    LIZLLL.setAccessible(true);
                    if (LIZLLL.getType() != ArrayList.class) {
                        LIZLLL.getType();
                    }
                    declaredField.setAccessible(true);
                    LIZJ = declaredField.get(null);
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
                }
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.view.menu.ListMenuItemView");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.view.menu.MenuView$ItemView").getDeclaredMethod("getItemData", new Class[0]);
                } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                }
            }
            try {
                try {
                    LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.policy.PhoneWindow$DecorView");
                } catch (ClassNotFoundException unused3) {
                    LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.policy.DecorView");
                }
            } catch (ClassNotFoundException unused4) {
            }
            try {
                LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.widget.PopupWindow$PopupDecorView");
            } catch (ClassNotFoundException unused5) {
            }
            LJFF = true;
        }
    }
}
