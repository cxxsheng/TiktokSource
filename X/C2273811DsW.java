package X;

import android.R;
import android.app.Activity;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.List;

/* renamed from: X.1DsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273811DsW {
    public static void LJFF(View view) {
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
    }

    public static boolean LJ(Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return false;
        }
        return true;
    }

    public static Drawable LIZLLL(Context context) {
        if (!(context instanceof Activity)) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.windowBackground, typedValue, true);
            int i = typedValue.type;
            if (i >= 28 && i <= 31) {
                return new ColorDrawable(typedValue.data);
            }
            return context.getResources().getDrawable(typedValue.resourceId);
        }
        throw new IllegalArgumentException("Use Scene Context instead");
    }

    public static void LJI(Object obj, String str) {
        if (obj != null) {
        } else {
            throw new NullPointerException(str);
        }
    }

    public static String LIZIZ(int i, Context context) {
        try {
            return context.getResources().getResourceName(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.sce.utlity.Utility", "gidna", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            return String.valueOf(i);
        }
    }

    public static void LIZ(FragmentManager fragmentManager, FragmentTransaction fragmentTransaction, boolean z) {
        if (Build.VERSION.SDK_INT >= 24) {
            if (z) {
                fragmentTransaction.commitNowAllowingStateLoss();
                return;
            } else {
                fragmentTransaction.commitAllowingStateLoss();
                return;
            }
        }
        fragmentTransaction.commitAllowingStateLoss();
        if (!z) {
            return;
        }
        fragmentManager.executePendingTransactions();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(Scene scene, StringBuilder sb, int i) {
        LifecycleOwner parentScene = scene.getParentScene();
        String strReplace = new String(new char[i]).replace("\u0000", "    ");
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strReplace);
        sb3.append("[");
        sb3.append(scene.getClass().getSimpleName());
        sb3.append("] ");
        sb2.append(StringBuilderCache.release(sb3));
        if (parentScene != null) {
            sb2.append(((InterfaceC2273751DsQ) parentScene).getSceneDebugInfo(scene));
        }
        if (scene.getApplicationContext() != null && scene.getView() != null && scene.getView().getId() != -1) {
            String strLIZIZ = LIZIZ(scene.getView().getId(), scene.requireApplicationContext());
            if (strLIZIZ != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("viewId: ");
                sb4.append(strLIZIZ);
                sb4.append(" ");
                sb2.append(StringBuilderCache.release(sb4));
            }
        }
        sb2.append("\n");
        sb.append(sb2.toString());
        if (scene instanceof InterfaceC2273751DsQ) {
            int i2 = i + 1;
            List<Scene> sceneList = ((InterfaceC2273751DsQ) scene).getSceneList();
            for (int i3 = 0; i3 < sceneList.size(); i3++) {
                LIZJ(sceneList.get(i3), sb, i2);
            }
        }
    }
}
