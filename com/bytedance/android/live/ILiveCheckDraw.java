package com.bytedance.android.live;

import O.O;
import X.C290150BIs;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.view.LiveFrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;

/* loaded from: classes52.dex */
public final class ILiveCheckDraw {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(2));

    public static boolean LIZ(View view) {
        Object objCreateFailure;
        Lazy lazy;
        Class<?> cls;
        if (view == null) {
            return true;
        }
        try {
            lazy = LIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ILiveCheckDraw", "enableDrawView", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!((C290150BIs) lazy.getValue()).LIZ()) {
            return true;
        }
        if (((C290150BIs) lazy.getValue()).LIZIZ() && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 0 && viewGroup.getBackground() == null && viewGroup.getForeground() == null && !viewGroup.isFocused() && ((cls = view.getClass()) == FrameLayout.class || cls == LiveFrameLayout.class)) {
                return false;
            }
        }
        if (((C290150BIs) lazy.getValue()).LIZJ() && view.getAnimation() == null && (view.getWidth() == 0 || view.getHeight() == 0)) {
            return false;
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALogger.e("ILiveCheckDraw", O.C("enableDrawView error:", thM1869exceptionOrNullimpl.getMessage()));
        }
        return true;
    }
}
