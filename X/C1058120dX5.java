package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.experiment.CmtPanelHeightExperiment;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0dX5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1058120dX5 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ() {
        if (!C1068910doU.LIZIZ.LJ() && C1059240dYt.LIZ()) {
            C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
            if (c2396821IlR.LJIIIZ()) {
                if (c2396821IlR.LJIILJJIL() || IPadMultiScreenDelegate.INSTANCE.LJIIJ(null)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static int LIZ(Context context) {
        Activity currentActivity;
        int height;
        int iCoerceAtLeast;
        float fFloatValue;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!(context instanceof Activity) || (currentActivity = (Activity) context) == null) {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (currentActivity != null && (window = currentActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content)) != null) {
            height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        } else {
            height = 0;
        }
        if (C214200lN.LIZ == 1 && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            iCoerceAtLeast = DuxWindowAdaptManager.LJI(null).LIZLLL - UIUtils.getStatusBarHeight(context);
        } else {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(UIUtils.getScreenHeight(context), height - UIUtils.getStatusBarHeight(context));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("screenContentHeight is ");
        sb.append(height);
        sb.append("screenHeight ");
        sb.append(iCoerceAtLeast);
        sb.append(' ');
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        Lazy lazy = CmtPanelHeightExperiment.LIZ;
        if (((Number) lazy.getValue()).floatValue() > 0.0f && ((Number) lazy.getValue()).floatValue() <= 1.0f) {
            fFloatValue = ((Number) lazy.getValue()).floatValue();
        } else {
            fFloatValue = 0.68f;
        }
        return (int) (iCoerceAtLeast * fFloatValue);
    }
}
