package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.gamecp.cloudgame_impl.float_view.CloudGameDefaultFloatContainer;
import com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS158S0400000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.126T, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C126T {
    public static final /* synthetic */ int LIZ = 0;

    public static ICloudGameFloatLayout LIZIZ(Activity activity) {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        if (!(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof FrameLayout) || (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ICloudGameFloatLayout) {
                return (ICloudGameFloatLayout) childAt;
            }
        }
        return null;
    }

    public static CloudGameDefaultFloatContainer LIZ(Context context, FrameLayout frameLayout, GameOrientation gameOrientation, Function1 onAdsorbStateChange, Function0 function0, Function0 function02) {
        Activity activity;
        CloudGameDefaultFloatContainer cloudGameDefaultFloatContainer;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gameOrientation, "gameOrientation");
        Intrinsics.checkNotNullParameter(onAdsorbStateChange, "onAdsorbStateChange");
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        ICloudGameFloatLayout iCloudGameFloatLayoutLIZIZ = LIZIZ(activity);
        if ((iCloudGameFloatLayoutLIZIZ instanceof CloudGameDefaultFloatContainer) && (cloudGameDefaultFloatContainer = (CloudGameDefaultFloatContainer) iCloudGameFloatLayoutLIZIZ) != null) {
            return cloudGameDefaultFloatContainer;
        }
        CloudGameDefaultFloatContainer cloudGameDefaultFloatContainer2 = new CloudGameDefaultFloatContainer(activity);
        cloudGameDefaultFloatContainer2.setFloatViewAdsorbStateChangeListener(onAdsorbStateChange);
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS158S0400000_39(cloudGameDefaultFloatContainer2, (CloudGameDefaultFloatContainer) gameOrientation, (GameOrientation) function0, (Function0<Unit>) function02, (Function0<Unit>) 4));
        frameLayout.addView(cloudGameDefaultFloatContainer2, new FrameLayout.LayoutParams(-1, -1));
        return cloudGameDefaultFloatContainer2;
    }
}
