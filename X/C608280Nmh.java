package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.repository.tab.entity.WindowChildCategoryVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0Nmh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608280Nmh extends FrameLayout {
    public static final int f = ViewCompat.generateViewId();
    public static final int g = ViewCompat.generateViewId();
    public static final int h = ViewCompat.generateViewId();
    public final AppCompatTextView a;
    public final AppCompatTextView b;
    public final AppCompatTextView c;
    public final int d;
    public final View e;

    public final AppCompatTextView LIZLLL(int i) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        appCompatTextView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(appCompatTextView, "com.bytedance.android.window.shop.widget.childcategory.HorizontalWeightedGroupView$ChildCategoryView.makeTextView()");
        appCompatTextView.setMaxLines(1);
        appCompatTextView.setTextSize(1, 12.0f);
        return appCompatTextView;
    }

    public final void LIZ(WindowChildCategoryVO.ChildCategoryVO vo) {
        WindowChildCategoryVO.ChildCategoryItemVO unselectedItem;
        Intrinsics.checkNotNullParameter(vo, "vo");
        if (vo.getSelected()) {
            unselectedItem = vo.getSelectedItem();
        } else {
            unselectedItem = vo.getUnselectedItem();
        }
        LIZIZ(this.a, unselectedItem.getPrefix());
        LIZIZ(this.b, unselectedItem.getTitle());
        LIZIZ(this.c, unselectedItem.getSuffix());
        LIZJ(unselectedItem.getBgColor(), true);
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.childcategory.HorizontalWeightedGroupView$ChildCategoryView", "com_bytedance_android_window_shop_widget_childcategory_HorizontalWeightedGroupView$ChildCategoryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C608280Nmh(Context ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        AppCompatTextView appCompatTextViewLIZLLL = LIZLLL(f);
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        appCompatTextViewLIZLLL.setPadding(0, 0, eCDensityUtil.getDp(2), 0);
        this.a = appCompatTextViewLIZLLL;
        AppCompatTextView appCompatTextViewLIZLLL2 = LIZLLL(g);
        this.b = appCompatTextViewLIZLLL2;
        AppCompatTextView appCompatTextViewLIZLLL3 = LIZLLL(h);
        appCompatTextViewLIZLLL3.setPadding(eCDensityUtil.getDp(2), 0, 0, 0);
        this.c = appCompatTextViewLIZLLL3;
        this.d = RangesKt___RangesKt.coerceAtLeast(eCDensityUtil.getDp(Double.valueOf(0.5d)), 1);
        View view = new View(getContext());
        this.e = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(appCompatTextViewLIZLLL);
        linearLayout.addView(appCompatTextViewLIZLLL2);
        linearLayout.addView(appCompatTextViewLIZLLL3);
        addView(linearLayout, layoutParams);
    }

    public static void LIZIZ(AppCompatTextView appCompatTextView, WindowChildCategoryVO.ChildCategoryTextVO childCategoryTextVO) {
        String text;
        int textColor;
        if (childCategoryTextVO == null || (text = childCategoryTextVO.getText()) == null) {
            text = "";
        }
        appCompatTextView.setText(text);
        if (childCategoryTextVO != null) {
            textColor = childCategoryTextVO.getTextColor();
        } else {
            textColor = 0;
        }
        appCompatTextView.setTextColor(textColor);
    }

    public final void LIZJ(final int i, boolean z) {
        if (this.e.getHeight() > 0) {
            View view = this.e;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setStroke(this.d, -119723);
            gradientDrawable.setCornerRadius(getHeight() / 2.0f);
            gradientDrawable.setColor(i);
            view.setBackground(gradientDrawable);
            return;
        }
        if (!z) {
            return;
        }
        TimonTransmit.android_view_View_post(this.e, new Runnable() { // from class: X.0Nml
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ(i, false);
            }
        });
    }
}
