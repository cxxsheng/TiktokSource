package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.hamlet.impl.debugBall.FloatLayout;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0WUC, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WUC implements C0WUW {
    public static FloatLayout LIZIZ;
    public static WindowManager.LayoutParams LIZJ;
    public static WindowManager LIZLLL;
    public static TextView LJ;
    public static float LJFF;
    public static float LJI;
    public static float LJII;
    public static boolean LJIIIZ;
    public static final C0WUC LIZ = new C0WUC();
    public static boolean LJIIIIZZ = true;
    public static int LJIIJ = 2;
    public static int LJIIJJI = 2;
    public static int LJIIL = 20;

    public static void LIZIZ() {
        WindowManager windowManager;
        LogUtil.LIZ("DebugBallManager", "hideDebugBall");
        FloatLayout floatLayout = LIZIZ;
        if (floatLayout != null && floatLayout.getParent() != null && (windowManager = LIZLLL) != null) {
            WindowViewHook.onWindowViewRemoved(new Object[]{floatLayout});
            windowManager.removeView(floatLayout);
        }
        LIZIZ = null;
    }

    @Override // X.C0WUW
    public final void LIZ(float f) {
        if (f > 0.0f) {
            TextView textView = LJ;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
                sb.append("\nMB/s");
                textView.setText(StringBuilderCache.release(sb));
                textView.setTextSize(10.0f);
                return;
            }
            return;
        }
        TextView textView2 = LJ;
        if (textView2 == null) {
            return;
        }
        textView2.setText("火星");
        textView2.setTextSize(16.0f);
    }

    public final void LIZJ(FragmentActivity activity, boolean z) {
        WindowManager windowManager;
        int i;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (LIZIZ != null) {
            return;
        }
        LogUtil.LIZ("DebugBallManager", "showDebugBall");
        LIZLLL = activity.getWindowManager();
        TextView textView = null;
        if (LIZIZ == null) {
            FloatLayout floatLayout = new FloatLayout(activity);
            View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d1504, (ViewGroup) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            floatLayout.addView(viewInflate);
            LIZIZ = floatLayout;
            int screenWidth = UIUtils.getScreenWidth(activity);
            int screenHeight = UIUtils.getScreenHeight(activity);
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(screenWidth, screenHeight);
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(screenWidth, screenHeight);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.format = 1;
            layoutParams.flags = 552;
            layoutParams.gravity = 51;
            layoutParams.width = C901503Xm.LIZ(40);
            layoutParams.height = C901503Xm.LIZ(40);
            if (z) {
                i = iCoerceAtLeast;
            } else {
                i = iCoerceAtMost;
            }
            layoutParams.x = i - C901503Xm.LIZ(40);
            if (!z) {
                iCoerceAtMost = iCoerceAtLeast;
            }
            layoutParams.y = iCoerceAtMost / 2;
            LIZJ = layoutParams;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showDebugBall x:");
            WindowManager.LayoutParams layoutParams2 = LIZJ;
            if (layoutParams2 != null) {
                numValueOf = Integer.valueOf(layoutParams2.x);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" y:");
            WindowManager.LayoutParams layoutParams3 = LIZJ;
            if (layoutParams3 != null) {
                numValueOf2 = Integer.valueOf(layoutParams3.y);
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            LogUtil.LIZ("DebugBallManager", StringBuilderCache.release(sb));
            FloatLayout floatLayout2 = LIZIZ;
            if (floatLayout2 != null) {
                floatLayout2.setWindowParams(LIZJ);
            }
        }
        FloatLayout floatLayout3 = LIZIZ;
        if (floatLayout3 != null) {
            WindowManager.LayoutParams layoutParams4 = LIZJ;
            if (layoutParams4 != null) {
                if (floatLayout3.getParent() != null && (windowManager = LIZLLL) != null) {
                    WindowViewHook.onWindowViewRemoved(new Object[]{floatLayout3});
                    windowManager.removeView(floatLayout3);
                }
                WindowManager windowManager2 = LIZLLL;
                if (windowManager2 != null) {
                    WindowViewHook.onWindowViewAdded(new Object[]{floatLayout3, layoutParams4});
                    windowManager2.addView(floatLayout3, layoutParams4);
                }
            }
            floatLayout3.setAlpha(1.0f);
            TimonTransmit.android_view_View_removeCallbacks(floatLayout3, floatLayout3.c);
            TimonTransmit.android_view_View_postDelayed(floatLayout3, floatLayout3.c, 2000L);
        }
        FloatLayout floatLayout4 = LIZIZ;
        if (floatLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(floatLayout4, new ACListenerS40S0100000_2(activity, 2295));
        }
        C19793912Pu.LJIJI = this;
        FloatLayout floatLayout5 = LIZIZ;
        if (floatLayout5 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatLayout5, R.id._3ei_res_0x7f0abf0e);
        }
        LJ = textView;
    }
}
