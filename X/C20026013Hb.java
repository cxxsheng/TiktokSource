package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Hb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20026013Hb {
    public static final C20026013Hb LIZ = new C20026013Hb();
    public static C20027213Hn LIZIZ;
    public static C20027213Hn LIZJ;

    public static C20027213Hn LIZ(Context context) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        C20027213Hn c20027213Hn = LIZIZ;
        LIZIZ = null;
        LIZJ = c20027213Hn;
        if (c20027213Hn != null && !c20027213Hn.d) {
            InterfaceC20026413Hf interfaceC20026413Hf = c20027213Hn.a;
            if (interfaceC20026413Hf != null) {
                interfaceC20026413Hf.LIZJ();
            }
            ViewParent parent = c20027213Hn.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c20027213Hn);
            }
            return c20027213Hn;
        }
        return new C20027213Hn(context);
    }

    public static void LIZIZ(Context context, InterfaceC20026313He interfaceC20026313He) {
        Activity activity;
        C20083313bI c20083313bILIZ;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            C20027213Hn c20027213Hn = new C20027213Hn(context);
            LIZIZ = c20027213Hn;
            if (interfaceC20026313He != null) {
                c20083313bILIZ = interfaceC20026313He.LIZ(c20027213Hn, c20027213Hn);
            } else {
                c20083313bILIZ = null;
            }
            c20027213Hn.a = c20083313bILIZ;
            C20026613Hh.LIZ = interfaceC20026313He;
            Window window = activity.getWindow();
            if (window != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                viewGroup.addView(c20027213Hn, new ViewGroup.LayoutParams(1, 1));
            }
        }
    }
}
