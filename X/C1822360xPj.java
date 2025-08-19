package X;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822360xPj {
    public static final void LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        UIUtils.setViewVisibility(view, 8);
    }

    public static final void LJI(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        UIUtils.setViewVisibility(view, 0);
    }

    public static final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewParent parent = view.getParent();
        if (parent != null) {
            ViewGroup viewGroup = (ViewGroup) parent;
            viewGroup.endViewTransition(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
    }

    public static final <T extends Number> float LJII(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return UIUtils.dip2Px(XQContext.INSTANCE.getContextSecurity(), t2.floatValue());
    }

    public static final int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            return displayMetrics.heightPixels;
        }
        return UIUtils.getScreenHeight(context);
    }

    public static final int LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            return displayMetrics.widthPixels;
        }
        return UIUtils.getScreenWidth(context);
    }

    public static final <T> void LJ(MutableLiveData<T> mutableLiveData, T t2) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        if (XQContext.INSTANCE.isMainThread()) {
            mutableLiveData.setValue(t2);
        } else {
            mutableLiveData.postValue(t2);
        }
    }

    public static final void LJIIIIZZ(Function0 normalLogic, Function1 function1) {
        Intrinsics.checkNotNullParameter(normalLogic, "normalLogic");
        try {
            normalLogic.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.xf.ut.vie30", "trcat1", "java/lang/Throwable", ProfileManager.VERSION);
            if (function1 != null) {
                function1.invoke(th);
            }
        }
    }

    public static final void LIZLLL(ViewGroup viewGroup, MemberInfoDisplayView memberInfoDisplayView, int i, FrameLayout.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(lp, "lp");
        try {
            viewGroup.addView(memberInfoDisplayView, i, lp);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.xf.ut.vie30", "safeAddView", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
