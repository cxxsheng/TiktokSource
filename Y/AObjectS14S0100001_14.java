package Y;

import X.C0NZ3;
import X.C601190NbG;
import X.C601200NbH;
import X.C601360NbX;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.store.home.presenter.ECShopBackgroundPresenterBrand;
import com.bytedance.android.window.shop.home.presenter.ECWindowCroppedStyleAnimationPresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class AObjectS14S0100001_14 implements Observer {
    public final int $t;
    public float f1;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS14S0100001_14 aObjectS14S0100001_14, Object obj) {
        Integer num = (Integer) obj;
        C601360NbX c601360NbX = (C601360NbX) aObjectS14S0100001_14.l0;
        float f = aObjectS14S0100001_14.f1;
        int iIntValue = num.intValue() & ViewCompat.MEASURED_SIZE_MASK;
        Intrinsics.checkNotNull(num);
        c601360NbX.M0(f, iIntValue, num.intValue());
    }

    public static final void onChanged$1(AObjectS14S0100001_14 aObjectS14S0100001_14, Object obj) {
        Integer num = (Integer) obj;
        if (num.intValue() < 0) {
            View view = ((C601200NbH) aObjectS14S0100001_14.l0).getView();
            float f = aObjectS14S0100001_14.f1;
            Intrinsics.checkNotNull(num);
            view.setY(f - num.intValue());
        }
    }

    public static final void onChanged$3(AObjectS14S0100001_14 aObjectS14S0100001_14, Object obj) {
        Integer num = (Integer) obj;
        View view = (View) ((ECShopBackgroundPresenterBrand) aObjectS14S0100001_14.l0).f7225t.getValue();
        if (view != null) {
            view.setY(aObjectS14S0100001_14.f1 - num.intValue());
        }
    }

    public static final void onChanged$5(AObjectS14S0100001_14 aObjectS14S0100001_14, Object obj) {
        Integer num = (Integer) obj;
        View view = ((C0NZ3) aObjectS14S0100001_14.l0).x;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topbarView");
            view = null;
        }
        float f = aObjectS14S0100001_14.f1;
        Intrinsics.checkNotNull(num);
        view.setY(f - num.intValue());
    }

    public static final void onChanged$6(AObjectS14S0100001_14 aObjectS14S0100001_14, Object obj) {
        ViewGroup viewGroupM0 = ((ECWindowCroppedStyleAnimationPresenter) aObjectS14S0100001_14.l0).m0();
        float f = aObjectS14S0100001_14.f1;
        Intrinsics.checkNotNull((Integer) obj);
        viewGroupM0.setY(f + r4.intValue());
    }

    public static final void onChanged$2(AObjectS14S0100001_14 aObjectS14S0100001_14, Object obj) {
        Float f = (Float) obj;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("7分屏");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前的Y:");
        sb.append(((C601200NbH) aObjectS14S0100001_14.l0).getView().getY());
        sb.append(",当前的collapseFactor:");
        sb.append(f);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (f.floatValue() >= 0.0f) {
            View view = ((C601200NbH) aObjectS14S0100001_14.l0).getView();
            float f2 = aObjectS14S0100001_14.f1;
            Intrinsics.checkNotNull(f);
            view.setY(f2 * (1 - f.floatValue()));
        }
        View view2 = ((C601200NbH) aObjectS14S0100001_14.l0).f;
        View view3 = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicator");
            view2 = null;
        }
        Intrinsics.checkNotNull(f);
        view2.setAlpha(1 - f.floatValue());
        if (f.floatValue() >= 0.9f) {
            View view4 = ((C601200NbH) aObjectS14S0100001_14.l0).f;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicator");
            } else {
                view3 = view4;
            }
            view3.setVisibility(8);
            return;
        }
        View view5 = ((C601200NbH) aObjectS14S0100001_14.l0).f;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicator");
        } else {
            view3 = view5;
        }
        view3.setVisibility(0);
    }

    public static final void onChanged$4(AObjectS14S0100001_14 aObjectS14S0100001_14, Object obj) {
        Float f = (Float) obj;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("7分屏");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前的Y:");
        sb.append(((C601190NbG) aObjectS14S0100001_14.l0).getView().getY());
        sb.append(",当前的collapseFactor:");
        sb.append(f);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (f.floatValue() >= 0.0f) {
            View view = ((C601190NbG) aObjectS14S0100001_14.l0).getView();
            float f2 = aObjectS14S0100001_14.f1;
            Intrinsics.checkNotNull(f);
            view.setY(f2 * (1 - f.floatValue()));
        }
        View view2 = ((C601190NbG) aObjectS14S0100001_14.l0).f;
        View view3 = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicator");
            view2 = null;
        }
        Intrinsics.checkNotNull(f);
        view2.setAlpha(1 - f.floatValue());
        if (f.floatValue() >= 0.9f) {
            View view4 = ((C601190NbG) aObjectS14S0100001_14.l0).f;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicator");
            } else {
                view3 = view4;
            }
            view3.setVisibility(8);
            return;
        }
        View view5 = ((C601190NbG) aObjectS14S0100001_14.l0).f;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicator");
        } else {
            view3 = view5;
        }
        view3.setVisibility(0);
    }

    public AObjectS14S0100001_14(Object obj, float f, int i) {
        this.$t = i;
        this.l0 = obj;
        this.f1 = f;
    }
}
