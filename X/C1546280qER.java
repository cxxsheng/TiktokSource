package X;

import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.card.base.BaseHybridComponent;
import com.bytedance.android.annie.container.dialog.BaseDialogFragment;
import com.bytedance.android.live.revenue.platform.hybrid.impl.component.BaseHybridComponent$Companion$tryConvert$1;
import com.bytedance.android.live.revenue.platform.hybrid.impl.component.BaseHybridComponent$Companion$tryConvert$2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qER, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546280qER {
    @JvmStatic
    public static AbstractC1546300qET LIZIZ(IHybridComponent component) {
        Function1 function1;
        Intrinsics.checkNotNullParameter(component, "component");
        BaseHybridComponent baseHybridComponentLIZ = LIZ(component);
        if (baseHybridComponentLIZ != null) {
            int i = C1546270qEQ.LIZ[component.hybridType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    function1 = BaseHybridComponent$Companion$tryConvert$2.INSTANCE;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                function1 = BaseHybridComponent$Companion$tryConvert$1.INSTANCE;
            }
            return (AbstractC1546300qET) function1.invoke(baseHybridComponentLIZ);
        }
        return null;
    }

    @JvmStatic
    public static BaseHybridComponent LIZ(IHybridComponent iHybridComponent) {
        IHybridComponent hybridComponent;
        if (iHybridComponent instanceof BaseHybridComponent) {
            return (BaseHybridComponent) iHybridComponent;
        }
        if (iHybridComponent instanceof HybridCard) {
            IHybridComponent mCurrentHybridComponent = ((HybridCard) iHybridComponent).getMCurrentHybridComponent();
            if (mCurrentHybridComponent != null) {
                return LIZ(mCurrentHybridComponent);
            }
            return null;
        }
        if (iHybridComponent instanceof BaseDialogFragment) {
            IHybridComponent hybridComponent2 = ((HybridDialog) iHybridComponent).getHybridComponent();
            if (hybridComponent2 != null) {
                return LIZ(hybridComponent2);
            }
            return null;
        }
        if (iHybridComponent instanceof HybridDialog) {
            IHybridComponent hybridComponent3 = ((HybridDialog) iHybridComponent).getHybridComponent();
            if (hybridComponent3 != null) {
                return LIZ(hybridComponent3);
            }
            return null;
        }
        if ((iHybridComponent instanceof HybridFragment) && (hybridComponent = ((HybridFragment) iHybridComponent).getHybridComponent()) != null) {
            return LIZ(hybridComponent);
        }
        return null;
    }
}
