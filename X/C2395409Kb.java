package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.09Kb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2395409Kb extends C09FV {
    public final C2396509Km d = new OnBreakPointChangeListener() { // from class: X.09Km
        @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
        public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
            Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
            this.a.b0();
        }
    };
    public Observer<BreakPointUpdate> e;

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.a = null;
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.e;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        this.e = null;
    }

    public final void b0() {
        ConstraintLayout.LayoutParams layoutParams;
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() || IPadCommonServiceDelegate.INSTANCE.LJII()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lt5);
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                layoutParams = (ConstraintLayout.LayoutParams) layoutParams2;
                if (layoutParams != null) {
                    MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 88, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.dimensionRatio = null;
                }
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
    }

    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        Intrinsics.checkNotNullParameter(model, "model");
        b0();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
        if (!(lifecycleOwner instanceof LifecycleOwner)) {
            lifecycleOwner = null;
        }
        BreakPointConfig breakPointConfig = new BreakPointConfig(lifecycleOwner);
        breakPointConfig.setOrientation(3);
        C2396509Km c2396509Km = this.d;
        duxWindowAdaptManager.getClass();
        this.e = DuxWindowAdaptManager.LIZ(breakPointConfig, c2396509Km);
    }
}
