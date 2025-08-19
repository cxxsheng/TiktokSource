package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2;
import com.ss.android.ugc.aweme.experiment.MeasureOnceOpt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0juQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303230juQ implements InterfaceC1301930jsK {
    public C1303230juQ() {
        MeasureOnceRelativeLayout2.setOptimizeConfig(new InterfaceC831300WcX() { // from class: X.0juP
            @Override // X.InterfaceC831300WcX
            public final boolean enableOptimize() {
                if (MeasureOnceOpt.LIZ() == 3) {
                    return true;
                }
                return false;
            }
        });
    }

    @Override // X.InterfaceC1301930jsK
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        if (Intrinsics.areEqual(str, "RelativeLayout")) {
            return new MeasureOnceRelativeLayout2(context, attributeSet);
        }
        return null;
    }
}
