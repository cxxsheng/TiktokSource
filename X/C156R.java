package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.ss.android.ugc.aweme.live.experiments.LiveRelativeLayoutOpt;
import com.ss.android.ugc.aweme.live.ui.LiveMeasureOnceRelativeLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.156R, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C156R implements InterfaceC1301930jsK {
    public C156R() {
        LiveMeasureOnceRelativeLayout.setOptimizeConfig(new C14OI() { // from class: X.14OH
            @Override // X.C14OI
            public final boolean enableOptimize() {
                if (((Number) LiveRelativeLayoutOpt.LIZ.getValue()).intValue() == 1) {
                    return true;
                }
                return false;
            }
        });
    }

    @Override // X.InterfaceC1301930jsK
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        if (Intrinsics.areEqual(str, "RelativeLayout")) {
            return new LiveMeasureOnceRelativeLayout(context, attributeSet);
        }
        return null;
    }
}
