package com.bytedance.android.livesdk;

import X.C077F;
import X.C1606980roL;
import X.C1621630sBy;
import X.C2291891Ega;
import X.C637580Osr;
import X.InterfaceC2291911Egc;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class LiveAccessibilityHelper {
    public static final LiveAccessibilityHelper INSTANCE = new LiveAccessibilityHelper();
    public static final String LIZ = "AccessibilityError";

    @JvmStatic
    public static final void LJIILIIL(View view) {
        if (view != null) {
            view.sendAccessibilityEvent(128);
        }
    }

    @JvmStatic
    public static final void LJIIJJI(View view) {
        if (view != null) {
            view.setContentDescription("");
            ViewCompat.setImportantForAccessibility(view, 2);
        }
    }

    @JvmStatic
    public static final void LJIILJJIL(final View view) {
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0s0e
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    view.sendAccessibilityEvent(4);
                }
            }, 100L);
        }
    }

    @JvmStatic
    public static final void LJIIIIZZ(View view) {
        if (view == null) {
            return;
        }
        if (view instanceof ViewGroup) {
            view.setImportantForAccessibility(4);
        } else {
            view.setImportantForAccessibility(2);
        }
    }

    @JvmStatic
    public static final boolean LJIIIZ(Context context) {
        AccessibilityManager accessibilityManager;
        Object systemService = null;
        if (context != null) {
            systemService = context.getSystemService("accessibility");
        }
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null) {
            return accessibilityManager.isTouchExplorationEnabled();
        }
        return false;
    }

    @JvmStatic
    public static final AccessibilityManager getAccessibilityManager(Context context) {
        if (context == null) {
            return null;
        }
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return (AccessibilityManager) systemService;
    }

    @JvmStatic
    public static final View LJII(View view) {
        if (view != null) {
            if (view.isAccessibilityFocused()) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewLJII = LJII(viewGroup.getChildAt(i));
                    if (viewLJII != null) {
                        return viewLJII;
                    }
                }
            }
        }
        return null;
    }

    @JvmStatic
    public static final void LIZLLL(View view, AccessibilityDelegateCompat accessibilityDelegateCompat) {
        if (view != null) {
            ViewCompat.setAccessibilityDelegate(view, accessibilityDelegateCompat);
        }
    }

    @JvmStatic
    public static final void LJ(Context context, InterfaceC2291911Egc listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AccessibilityManager accessibilityManager = getAccessibilityManager(context);
        if (accessibilityManager != null) {
            C2291891Ega.LIZ(accessibilityManager, listener);
        }
    }

    @JvmStatic
    public static final void LJIIL(Context context, InterfaceC2291911Egc listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AccessibilityManager accessibilityManager = getAccessibilityManager(context);
        if (accessibilityManager != null) {
            C2291891Ega.LIZIZ(accessibilityManager, listener);
        }
    }

    @JvmStatic
    public static final void LIZ(View view, String str) {
        if (view != null && str != null) {
            C1606980roL c1606980roL = new C1606980roL(view);
            c1606980roL.b = str;
            c1606980roL.d = null;
            ViewCompat.setAccessibilityDelegate(view, c1606980roL);
        }
    }

    @JvmStatic
    public static final void LJFF(View view, CharSequence text) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        if (Build.VERSION.SDK_INT >= 28) {
            view.setAccessibilityPaneTitle(text);
        } else {
            view.announceForAccessibility(text);
        }
    }

    @JvmStatic
    public static final void LJIIJ(Context context, Map map) {
        String str;
        if (context != null) {
            if (LJIIIZ(context)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("is_from_read", str);
        }
    }

    @Deprecated(message = "Android 16以后，对 TYPE_ANNOUNCEMENT 不再保障生效，新增场景不要再使用此方法，优先参考：https://bytedance.larkoffice.com/wiki/SGxLwaETuiDKVpkkS3AceBCtn6g「废弃干扰性无障碍功能播报」章节")
    @JvmStatic
    public static final void LJIILL(Context context, String str) {
        if (context == null || str == null || !LJIIIZ(context)) {
            return;
        }
        if (new SSettingKey<Boolean>() { // from class: X.0s0d
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            ToastUtil.centerToast(str, 0);
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        if (accessibilityEventObtain == null) {
            return;
        }
        accessibilityEventObtain.setEventType(16384);
        List<CharSequence> text = accessibilityEventObtain.getText();
        if (text != null) {
            text.add(str);
        }
        AccessibilityManager accessibilityManager = getAccessibilityManager(context);
        if (accessibilityManager != null) {
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    @JvmStatic
    public static final void LJI(ToolbarButton toolbarButton, View view) {
        if (view != null && toolbarButton != null) {
            Resources resources = view.getContext().getResources();
            int i = C077F.LIZ[toolbarButton.ordinal()];
            int i2 = R.string.__res_0x7f119c92;
            switch (i) {
                case 1:
                    LIZ(view, resources.getString(R.string.__res_0x7f118ddb));
                    break;
                case 2:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118dd9), true);
                    break;
                case 3:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118dc9), true);
                    break;
                case 4:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118da7), true);
                    break;
                case 5:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118dae), true);
                    break;
                case 6:
                case 7:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118da8), true);
                    break;
                case 8:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118da9), true);
                    break;
                case 9:
                    if (!C637580Osr.LIZ()) {
                        i2 = R.string.__res_0x7f119c91;
                    }
                    LIZIZ(view, C1621630sBy.LJJIII(i2), true);
                    break;
                case 10:
                    LIZIZ(view, C1621630sBy.LJJIII(R.string.__res_0x7f119c92), true);
                    break;
                case 11:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f11b2b2), true);
                    break;
                case 12:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118ddd), true);
                    break;
                case 13:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118dd6), true);
                    break;
                case 14:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118ddc), true);
                    break;
                case 15:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118db2), true);
                    break;
                case 16:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118db5), true);
                    break;
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118dac), true);
                    break;
                case 18:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118dca), true);
                    break;
                case 19:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118dd0), true);
                    break;
                case 20:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118db7), true);
                    break;
                case 21:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118dcf), true);
                    break;
                case MotionEventCompat.AXIS_GAS /* 22 */:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118db1), true);
                    break;
                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118db4), true);
                    break;
                case 24:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118dc8), true);
                    break;
                case MotionEventCompat.AXIS_TILT /* 25 */:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118da6), true);
                    break;
                case 26:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f118db3), true);
                    break;
                case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f11a64f), true);
                    break;
                case 28:
                    if (!C637580Osr.LIZ()) {
                        i2 = R.string.__res_0x7f11a684;
                    }
                    LIZIZ(view, resources.getString(i2), true);
                    break;
                case 29:
                    LIZIZ(view, resources.getString(R.string.__res_0x7f119664), true);
                    break;
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(View view, String str, boolean z) {
        if (view != null && str != null) {
            C1606980roL c1606980roL = new C1606980roL(view);
            c1606980roL.b = str;
            if (z) {
                c1606980roL.f = Button.class.getName();
            }
            ViewCompat.setAccessibilityDelegate(view, c1606980roL);
        }
    }

    @JvmStatic
    public static final void addContentDescription(View view, String str, Class<?> overrideClass) {
        Intrinsics.checkNotNullParameter(overrideClass, "overrideClass");
        if (view == null) {
            return;
        }
        C1606980roL c1606980roL = new C1606980roL(view);
        c1606980roL.b = str;
        c1606980roL.f = overrideClass.getName();
        ViewCompat.setAccessibilityDelegate(view, c1606980roL);
    }

    @JvmStatic
    public static final void LIZJ(View view, String str, boolean z, boolean z2) {
        if (view != null && str != null) {
            C1606980roL c1606980roL = new C1606980roL(view);
            c1606980roL.b = str;
            c1606980roL.g = z;
            c1606980roL.h = true;
            if (z2) {
                c1606980roL.f = Button.class.getName();
            }
            ViewCompat.setAccessibilityDelegate(view, c1606980roL);
        }
    }
}
