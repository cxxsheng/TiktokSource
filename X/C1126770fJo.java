package X;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ug_common.fromat_text.FormatTextView;
import com.ss.android.ugc.aweme.ug_common.icon.UgRemoteImageView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0fJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126770fJo implements InterfaceC1126790fJq {
    public static final C1126770fJo LIZIZ = new C1126770fJo();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Float] */
    public static float LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Float.valueOf(1.0f);
        }
        return ((Number) callScope.getCallResult().value).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r12v4, types: [android.app.Activity] */
    public final void LIZJ(FragmentActivity fragmentActivity, C1126780fJp c1126780fJp) throws Throwable {
        Integer num;
        int iRoundToInt;
        FragmentActivity fragmentActivity2 = fragmentActivity;
        if (fragmentActivity == null) {
            ?? currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            fragmentActivity2 = currentActivity;
            if (currentActivity == 0) {
                ?? topActivity = ActivityStack.getTopActivity();
                fragmentActivity2 = topActivity;
                if (topActivity == 0) {
                    return;
                }
            }
        }
        Integer num2 = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity2), R.layout.__res_0x7f0d147c, null, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j44);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        UgRemoteImageView ugRemoteImageView = (UgRemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4__res_0x7f0a44b4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FormatTextView formatTextView = (FormatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j49);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        FormatTextView formatTextView2 = (FormatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        formatTextView.setFontScale(LIZ());
        formatTextView2.setFontScale(LIZ());
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1126780fJp.LJII, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1126780fJp.LJIIIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1126780fJp.LJIIIIZZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1126780fJp.LJIIJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        C1135130fXI c1135130fXI = c1126780fJp.LIZIZ;
        if (c1135130fXI != null) {
            c1135130fXI.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        C1126820fJt c1126820fJt = c1126780fJp.LIZJ;
        if (c1126820fJt != null) {
            num = c1126820fJt.LJFF;
            num2 = c1126820fJt.LJI;
        } else {
            num = null;
        }
        ViewGroup.LayoutParams layoutParams = ugRemoteImageView.getLayoutParams();
        int iRoundToInt2 = -2;
        if (num != null && num.intValue() > 0) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = -2;
        }
        layoutParams.width = iRoundToInt;
        if (num2 != null && num2.intValue() > 0) {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        layoutParams.height = iRoundToInt2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ugRemoteImageView, layoutParams);
        ugRemoteImageView.setIcon(c1126820fJt);
        LIZIZ(formatTextView, c1126780fJp.LIZLLL, c1126780fJp.LJFF);
        LIZIZ(formatTextView2, c1126780fJp.LJ, c1126780fJp.LJI);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        int length_short = c1126780fJp.LIZ;
        ALog.i("UgToastService", "showToast, use PopupToast");
        final PopupToast popupToast = new PopupToast(fragmentActivity2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (length_short < 0 || length_short == 0) {
            length_short = popupToast.getLENGTH_SHORT();
        } else if (length_short == 1) {
            length_short = popupToast.LIZJ;
        }
        popupToast.showToast(0, 0, 17, length_short);
        if (fragmentActivity2 instanceof LifecycleOwner) {
            fragmentActivity2.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0LXz
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("popupToast dismiss due to activity destroy, ");
                    sb.append(popupToast);
                    ALog.i("UgToastService", StringBuilderCache.release(sb));
                    popupToast.hidePopupToast();
                }
            });
        }
    }

    public static void LIZIZ(FormatTextView formatTextView, C1132900fTh c1132900fTh, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (c1132900fTh != null && c1132900fTh.LIZ()) {
            ViewGroup.LayoutParams layoutParams = formatTextView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(formatTextView, marginLayoutParams);
            }
            formatTextView.setVisibility(0);
            formatTextView.setText(c1132900fTh);
            return;
        }
        formatTextView.setVisibility(8);
    }

    public final void LIZLLL(Context context, String str, boolean z) {
        Context currentActivity = context;
        if ((currentActivity != null && (currentActivity instanceof Activity)) || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null || (currentActivity = ActivityStack.getTopActivity()) != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, currentActivity, str, null, null, z ? 1 : 0, true, null, false, 204, null);
        }
    }
}
