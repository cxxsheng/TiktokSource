package X;

import com.bytedance.aweme.fluent.view.FluentCostComponent;
import com.bytedance.aweme.fluent.view.IFluentView;

/* renamed from: X.14Po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20302914Po {
    public static Long LIZ(IFluentView iFluentView) {
        FluentCostComponent mFluentCostComponent = iFluentView.getMFluentCostComponent();
        if (mFluentCostComponent != null) {
            return Long.valueOf(mFluentCostComponent.getMCreateCost());
        }
        return null;
    }

    public static Integer LIZIZ(IFluentView iFluentView) {
        FluentCostComponent mFluentCostComponent = iFluentView.getMFluentCostComponent();
        if (mFluentCostComponent != null) {
            return Integer.valueOf(mFluentCostComponent.getDrawCount());
        }
        return null;
    }

    public static Integer LIZJ(IFluentView iFluentView) {
        FluentCostComponent mFluentCostComponent = iFluentView.getMFluentCostComponent();
        if (mFluentCostComponent != null) {
            return Integer.valueOf(mFluentCostComponent.getLayoutCount());
        }
        return null;
    }

    public static Integer LIZLLL(IFluentView iFluentView) {
        FluentCostComponent mFluentCostComponent = iFluentView.getMFluentCostComponent();
        if (mFluentCostComponent != null) {
            return Integer.valueOf(mFluentCostComponent.getMeasureCount());
        }
        return null;
    }
}
