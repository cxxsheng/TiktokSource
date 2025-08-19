package X;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0DYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345090DYa extends FrameLayout implements InterfaceC601020Naz {
    public final LifecycleOwner a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public TextView e;
    public View f;
    public int g;
    public View h;
    public FrameLayout i;
    public String j;
    public Long k;

    public final LifecycleOwner getLifecycleOwner() {
        return this.a;
    }

    private final int getPaddingContent() {
        return ((Number) this.c.getValue()).intValue();
    }

    private final int getPaddingRoot() {
        return ((Number) this.b.getValue()).intValue();
    }

    private final int getTriangleWidth() {
        return ((Number) this.d.getValue()).intValue();
    }

    @Override // X.InterfaceC601020Naz
    public final void LJIIL() {
        Context context;
        Context contextPluginContext;
        Point pointScreenSize;
        boolean z;
        int iCoerceAtMost;
        int i;
        ViewGroup viewGroup;
        View view = this.h;
        FrameLayout frameLayout = this.i;
        String str = this.j;
        Long l = this.k;
        if (frameLayout != null && (context = frameLayout.getContext()) != null && (contextPluginContext = PluginResourcesKt.pluginContext(context, true)) != null && (pointScreenSize = ECUIExtensionsKt.screenSize(contextPluginContext)) != null && view != null) {
            int width = view.getWidth();
            if (str != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                C345110DYc c345110DYc = new C345110DYc(str, iArr[0] + (width / 2));
                setupInternal(c345110DYc);
                int i2 = this.g;
                int i3 = c345110DYc.LIZIZ;
                int i4 = pointScreenSize.x;
                if (i3 > i4 / 2) {
                    z = true;
                    i3 = i4 - i3;
                } else {
                    z = false;
                }
                int i5 = i2 / 2;
                if (i3 <= i5) {
                    iCoerceAtMost = 0;
                } else {
                    iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i3 - i5, i4 - i2);
                }
                ViewParent parent = getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                if (z) {
                    i = 8388613;
                } else {
                    i = 8388611;
                }
                layoutParams.gravity = i | 80;
                if (z) {
                    layoutParams.rightMargin = iCoerceAtMost;
                } else {
                    layoutParams.leftMargin = iCoerceAtMost;
                }
                layoutParams.bottomMargin = RangesKt___RangesKt.coerceAtLeast((pointScreenSize.y - ECUIExtensionsKt.navigationOrGestureBarHeight(contextPluginContext)) - iArr[1], 0);
                frameLayout.addView(this, layoutParams);
                this.k = l;
                FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(contextPluginContext);
                if (fragmentActivityFindFragmentActivity != null) {
                    final ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(fragmentActivityFindFragmentActivity, 1025);
                    C600710NaU.LIZ.LIZ(this.a).LIZLLL();
                    Long l2 = this.k;
                    if (l2 != null) {
                        long jLongValue = l2.longValue();
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ECStoreTipsView_onDismiss");
                        transmitHandler.postDelayed(new Runnable() { // from class: X.0DYb
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewGroup viewGroup2;
                                C345090DYa c345090DYa = this.a;
                                ViewParent parent2 = c345090DYa.getParent();
                                if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, c345090DYa);
                                }
                                Function0<Unit> function0 = aLambdaS838S0100000_7;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                            }
                        }, jLongValue);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.v.ECStoreTipsView", "com_bytedance_android_shopping_store_home_view_ECStoreTipsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setupInternal(C345110DYc c345110DYc) {
        LinearLayout.LayoutParams layoutParams;
        boolean z;
        View view = null;
        if (this.e == null || this.f == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View view$default = IAsyncInflater.DefaultImpls.getView$default(ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(context, true)), R.layout.__res_0x7f0d0eba, null, false, 6, null);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$default, R.id.g97);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$default, R.id.g98);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            addView(view$default);
        }
        TextView textView = this.e;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("text");
            textView = null;
        }
        int iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(BalanceExecutionNormalLow.ID));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Point pointScreenSize = ECUIExtensionsKt.screenSize(PluginResourcesKt.pluginContext(context2, true));
        if (pointScreenSize != null) {
            textView.setText(c345110DYc.LIZ);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-449234108);
            gradientDrawable.setCornerRadius(DimensUtilKt.getDpFloat(8));
            int i = C363000E4x.LIZ;
            textView.setBackground(gradientDrawable);
            float fMeasureText = textView.getPaint().measureText(c345110DYc.LIZ);
            int paddingRoot = (getPaddingRoot() + getPaddingContent()) * 2;
            iLIZIZ = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(((int) (fMeasureText + 0.5f)) + paddingRoot, paddingRoot), pointScreenSize.x);
            View view2 = this.f;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("triangle");
                view2 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                int i2 = c345110DYc.LIZIZ;
                int i3 = pointScreenSize.x;
                if (i2 > i3 / 2) {
                    z = true;
                    i2 = i3 - i2;
                } else {
                    z = false;
                }
                if (i2 >= iLIZIZ / 2) {
                    layoutParams.gravity = 1;
                    layoutParams.leftMargin = 0;
                    layoutParams.rightMargin = 0;
                } else {
                    int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((i2 - (getTriangleWidth() / 2)) - getPaddingRoot(), 0);
                    if (!z) {
                        layoutParams.gravity = 3;
                        layoutParams.leftMargin = iCoerceAtLeast;
                    } else {
                        layoutParams.gravity = 5;
                        layoutParams.rightMargin = iCoerceAtLeast;
                    }
                }
                View view3 = this.f;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("triangle");
                } else {
                    view = view3;
                }
                view.requestLayout();
            }
        }
        this.g = iLIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C345090DYa(Context context, LifecycleOwner lifecycleOwner) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(context, 236));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(context, 235));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(context, 237));
    }
}
