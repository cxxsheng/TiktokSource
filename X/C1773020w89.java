package X;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.RoundedFrameLayout;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0w89, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773020w89 {
    public static CameraLayoutCalculator LIZ;
    public static Integer LIZIZ;
    public static Integer LIZJ;
    public static final MutableStateFlow<C370590EYc> LIZLLL;
    public static final MutableStateFlow LJ;

    static {
        MutableStateFlow<C370590EYc> MutableStateFlow = StateFlowKt.MutableStateFlow(new C370590EYc());
        LIZLLL = MutableStateFlow;
        LJ = MutableStateFlow;
    }

    public static float LIZ() {
        CameraLayoutCalculator cameraLayoutCalculator = LIZ;
        if (cameraLayoutCalculator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            cameraLayoutCalculator = null;
        }
        return cameraLayoutCalculator.LJIIL();
    }

    public static int LIZIZ() {
        CameraLayoutCalculator cameraLayoutCalculator = LIZ;
        if (cameraLayoutCalculator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            cameraLayoutCalculator = null;
        }
        return cameraLayoutCalculator.LJIIIZ();
    }

    public static Rect LIZJ() {
        CameraLayoutCalculator cameraLayoutCalculator = LIZ;
        if (cameraLayoutCalculator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            cameraLayoutCalculator = null;
        }
        return cameraLayoutCalculator.LJII();
    }

    public static int LIZLLL() {
        CameraLayoutCalculator cameraLayoutCalculator = LIZ;
        if (cameraLayoutCalculator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            cameraLayoutCalculator = null;
        }
        return cameraLayoutCalculator.LJIILIIL();
    }

    public static Rect LJ() {
        CameraLayoutCalculator cameraLayoutCalculator = LIZ;
        if (cameraLayoutCalculator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            cameraLayoutCalculator = null;
        }
        return cameraLayoutCalculator.LIZLLL();
    }

    public static int LJFF() {
        CameraLayoutCalculator cameraLayoutCalculator = LIZ;
        if (cameraLayoutCalculator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            cameraLayoutCalculator = null;
        }
        return cameraLayoutCalculator.LIZJ();
    }

    public static int LJI() {
        CameraLayoutCalculator cameraLayoutCalculator = LIZ;
        if (cameraLayoutCalculator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            cameraLayoutCalculator = null;
        }
        return cameraLayoutCalculator.LIZIZ();
    }

    public static void LJIIJ(View view) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        CameraLayoutCalculator cameraLayoutCalculator = LIZ;
        if (cameraLayoutCalculator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            cameraLayoutCalculator = null;
        }
        marginLayoutParams.bottomMargin = cameraLayoutCalculator.LJI();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
    }

    public static void LJIIIZ(View view, NowCameraRatio nowCameraRatio) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (nowCameraRatio == NowCameraRatio.One2One) {
            marginLayoutParams.topMargin = LIZJ().top;
            marginLayoutParams.leftMargin = LIZJ().left;
            marginLayoutParams.width = LIZJ().width();
            marginLayoutParams.height = LIZJ().height();
        } else {
            marginLayoutParams.topMargin = LJ().top;
            marginLayoutParams.leftMargin = LJ().left;
            marginLayoutParams.width = LJ().width();
            marginLayoutParams.height = LJ().height();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        if (view instanceof RoundedFrameLayout) {
            ((RoundedFrameLayout) view).setRadius(LIZ());
        }
    }

    public static void LJIIIIZZ(Activity activity, int i, int i2) {
        CameraLayoutCalculator cameraLayoutCalculator = LIZ;
        CameraLayoutCalculator cameraLayoutCalculator2 = null;
        if (cameraLayoutCalculator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            cameraLayoutCalculator = null;
        }
        cameraLayoutCalculator.LJIIJ(i, i2, activity);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is16:9=");
        CameraLayoutCalculator cameraLayoutCalculator3 = LIZ;
        if (cameraLayoutCalculator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            cameraLayoutCalculator3 = null;
        }
        sb.append(cameraLayoutCalculator3.LJIIIIZZ());
        sb.append(" appScreenHeight=");
        sb.append(i2);
        sb.append(" primaryCameraPosition=");
        sb.append(LJ());
        sb.append(" secondaryCameraPosition=");
        CameraLayoutCalculator cameraLayoutCalculator4 = LIZ;
        if (cameraLayoutCalculator4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            cameraLayoutCalculator4 = null;
        }
        sb.append(cameraLayoutCalculator4.LJIIJJI());
        sb.append(" recordButtonBottomMargin=");
        CameraLayoutCalculator cameraLayoutCalculator5 = LIZ;
        if (cameraLayoutCalculator5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
        } else {
            cameraLayoutCalculator2 = cameraLayoutCalculator5;
        }
        sb.append(cameraLayoutCalculator2.getRecordButtonBottomMargin());
        sb.append(" zoomButtonBottomMargin=");
        sb.append(LJI());
        sb.append(" cameraRoundedCornerRadius=");
        sb.append(LIZ());
        C1771850w6G.LIZ("NowCameraLayoutHelper", StringBuilderCache.release(sb));
        LIZLLL.setValue(new C370590EYc());
    }

    public static void LJII(final FragmentActivity activity, final int i, final int i2, boolean z) {
        Integer num;
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initialize width=");
        sb.append(i);
        sb.append(" height=");
        sb.append(i2);
        sb.append(" originWidth=");
        sb.append(LIZIZ);
        sb.append(" originHeight=");
        sb.append(LIZJ);
        C1771850w6G.LJI("NowCameraLayoutHelper", StringBuilderCache.release(sb));
        if (!z) {
            if (i > 0 && i2 > 0) {
                Integer num2 = LIZIZ;
                if (num2 != null && num2.intValue() == i && (num = LIZJ) != null && num.intValue() == i2) {
                    return;
                }
            } else {
                return;
            }
        }
        LJIIIIZZ(activity, i, i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0w8A
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver(), this);
                View viewFindViewById = activity.findViewById(R.id.content);
                if (viewFindViewById == null) {
                    return;
                }
                CameraLayoutCalculator cameraLayoutCalculator = C1773020w89.LIZ;
                C1773020w89.LIZIZ = Integer.valueOf(viewFindViewById.getWidth());
                C1773020w89.LIZJ = Integer.valueOf(viewFindViewById.getHeight());
                if (i2 == viewFindViewById.getHeight() && i == viewFindViewById.getWidth()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("appScreenHeight == viewHeight(");
                    sb2.append(viewFindViewById.getHeight());
                    sb2.append(')');
                    C1771850w6G.LIZ("NowCameraLayoutHelper", StringBuilderCache.release(sb2));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("appScreenWidth=");
                sb3.append(i);
                sb3.append(" viewWidth=");
                sb3.append(viewFindViewById.getWidth());
                sb3.append(" appScreenHeight=");
                sb3.append(i2);
                sb3.append(" viewHeight=");
                sb3.append(viewFindViewById.getHeight());
                sb3.append(" reinitialize");
                C1771850w6G.LIZ("NowCameraLayoutHelper", StringBuilderCache.release(sb3));
                C1773020w89.LJIIIIZZ(activity, viewFindViewById.getWidth(), viewFindViewById.getHeight());
            }
        });
    }
}
