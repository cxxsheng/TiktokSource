package X;

import android.content.Context;
import android.text.Layout;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS433S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0X7D, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X7D {
    public static final Integer LJIIJ(String str) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.ut.ViewExtKt", "toColor", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (Integer) objCreateFailure;
    }

    public static final int LJ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return MathKt__MathJVMKt.roundToInt(LIZJ(context, i));
    }

    public static final void LJFF(final RelativeLayout rootView, final View view) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        rootView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.08ca
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View v, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Intrinsics.checkNotNullParameter(v, "v");
                rootView.removeOnLayoutChangeListener(this);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ysr);
                if (textView == null) {
                    return;
                }
                Layout layout = textView.getLayout();
                Intrinsics.checkNotNullExpressionValue(layout, "titleTv.layout");
                int lineCount = layout.getLineCount();
                if (lineCount > 0 && layout.getEllipsisCount(lineCount - 1) > 0) {
                    View view2 = view;
                    if (view2 != null) {
                        view2.getLayoutParams().width = view2.getWidth();
                    }
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                    layoutParams.addRule(14);
                    layoutParams.addRule(6, R.id.yss);
                    layoutParams.addRule(8, R.id.yss);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                    C2198208cb.LJ(textView);
                    textView.setMaxLines(UserPublishActiveness.INVALID_VALUE);
                    textView.setGravity(17);
                    C2198208cb.LIZ(textView, rootView);
                }
            }
        });
    }

    public static final float LIZIZ(float f, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return LIZJ(context, f);
    }

    public static final float LIZJ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static final int LIZLLL(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return LJ(context, i);
    }

    public static final void LJI(C2141208Kh c2141208Kh, Function2 onClick) {
        Intrinsics.checkNotNullParameter(c2141208Kh, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c2141208Kh, new C0X7E(c2141208Kh, onClick));
    }

    public static final int LJII(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (int) Math.ceil(f / context.getResources().getDisplayMetrics().density);
    }

    public static final void LJIIIZ(View view, View view2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(view2, "view");
        ViewParent parent = view.getParent();
        if (parent == null) {
            SplashAdLogger.aLogE$default(SplashAdLogger.SHOW, "replaceSelfWithView", "parent is null", 0L, 4, null);
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup viewGroup = (ViewGroup) parent;
        int iIndexOfChild = viewGroup.indexOfChild(view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup, view);
        if (layoutParams != null) {
            viewGroup.addView(view2, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view2, iIndexOfChild);
        }
    }

    public static final void LIZ(ViewGroup viewGroup, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        if (!Intrinsics.areEqual(viewGroup.getContentDescription(), charSequence)) {
            viewGroup.setFocusable(true);
            viewGroup.setImportantForAccessibility(0);
            viewGroup.setContentDescription(charSequence);
        }
        AFLambdaS433S0000000_20 each = AFLambdaS433S0000000_20.get$arr$(12);
        Intrinsics.checkNotNullParameter(each, "each");
        if (viewGroup.getChildCount() > 0) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                Integer numValueOf = Integer.valueOf(i);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(i)");
                each.invoke(numValueOf, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    public static final <T extends View> T LJIIIIZZ(ViewStub viewStub, T view) {
        Intrinsics.checkNotNullParameter(viewStub, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        if (viewStub.getParent() == null) {
            return null;
        }
        try {
            ViewParent parent = viewStub.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            int iIndexOfChild = viewGroup.indexOfChild(viewStub);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup, viewStub);
            ViewGroup.LayoutParams layoutParams = viewStub.getLayoutParams();
            if (layoutParams != null) {
                viewGroup.addView(view, iIndexOfChild, layoutParams);
                return view;
            }
            viewGroup.addView(view, iIndexOfChild);
            return view;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.ViewExtKt", "replaceSelfWithDetailView", "java/lang/Exception", ProfileManager.VERSION);
            SplashAdLogger.aLogE$default(SplashAdLogger.SHOW, "replaceSelfWithDetailView", e.getMessage(), 0L, 4, null);
            return null;
        }
    }

    public static RelativeLayout LJIIJJI(boolean z, RelativeLayout parent, View child) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Context context = parent.getContext();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setClipChildren(false);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (z) {
            layoutParams.addRule(2, R.id.ys4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams);
        parent.addView(relativeLayout);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        Intrinsics.checkNotNullExpressionValue(context, "context");
        layoutParams2.leftMargin = LJ(context, 15);
        layoutParams2.rightMargin = LJ(context, 15);
        if (z) {
            layoutParams2.bottomMargin = LJ(context, 24);
        } else {
            layoutParams2.bottomMargin = LJ(context, 56);
        }
        layoutParams2.addRule(14);
        layoutParams2.addRule(12);
        relativeLayout.addView(child, layoutParams2);
        return relativeLayout;
    }
}
