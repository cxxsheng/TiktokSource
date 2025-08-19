package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKT {
    public static final C0XKT LIZ = new C0XKT();
    public static final Rect LIZIZ = new Rect();

    public static boolean LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Point point = new Point();
        Context context = view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getSize(point);
        Rect rect = new Rect(0, 0, point.x, point.y);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, new int[2]);
        return view.getLocalVisibleRect(rect);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    public static DmtTextView LIZ(Context context, int i) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(context, "context");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LIZ.getClass();
            dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120a45));
            callResult.value = Unit.INSTANCE;
        } else {
            dmtTextView = null;
        }
        callScope.getCallResult();
        if (dmtTextView != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
            dmtTextView.setText(i);
        }
        Intrinsics.checkNotNull(dmtTextView);
        return dmtTextView;
    }

    public static void LIZJ(AbstractC19287710Rc fragment, int i, String str, String str2, boolean z, Bundle arguments) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        arguments.putInt("type", i);
        arguments.putString("uid", str);
        arguments.putString("sec_user_id", str2);
        arguments.putBoolean("is_my_profile", z);
        arguments.putBoolean("should_refresh_on_init_data", false);
        fragment.setArguments(arguments);
    }
}
