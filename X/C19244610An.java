package X;

import android.content.Context;
import android.util.AttributeSet;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.GridNormalSection;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10An, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19244610An {
    public final Context LIZ;
    public final GridNormalSection LIZIZ;

    public static void LIZIZ(C19244610An c19244610An) {
        int resId = c19244610An.LIZIZ.getResId();
        GridNormalSection gridNormalSection = c19244610An.LIZIZ;
        Context context = c19244610An.LIZ;
        gridNormalSection.getClass();
        gridNormalSection.setMContainerView(BasePadChannelSection.LJI(context, resId));
        c19244610An.LIZIZ.LJIILLIIL();
    }

    public final void LIZ(Boolean bool) {
        boolean zBooleanValue;
        LifecycleOwner lifecycleOwner;
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && (lifecycleOwner = ContextExtKt.getLifecycleOwner(this.LIZ)) != null) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig(lifecycleOwner);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.10Ar
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                    Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                    this.a.LIZIZ.LJIIIIZZ(windowSizeWithPageSize.getHorizontalBreakPoint());
                }
            };
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
        GridNormalSection gridNormalSection = this.LIZIZ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        gridNormalSection.D = zBooleanValue;
    }

    public C19244610An(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new GridNormalSection(context, attributeSet);
    }

    public final void LIZJ(int i, int i2, Integer num) {
        GridNormalSection gridNormalSection = this.LIZIZ;
        gridNormalSection.b1 = i;
        gridNormalSection.g1 = i2;
        if (num != null) {
            i = num.intValue();
        }
        gridNormalSection.p1 = i;
    }
}
