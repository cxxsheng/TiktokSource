package X;

import android.content.Context;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ghI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179770ghI extends PropertyHolder<Integer> {
    public final TextView[] LJII;

    public C1179770ghI() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
    public final void LJIIIIZZ(Integer num) {
        int iIntValue = num.intValue();
        for (TextView textView : this.LJII) {
            textView.setTextColor(iIntValue);
        }
    }

    public C1179770ghI(Context context, TextView[] targetView) {
        int iIntValue;
        C1185720gqt c1185720gqt = new C1185720gqt();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        Integer numLIZJ = C1170870gSw.LIZJ(context, R.color.TextPrimary);
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 0;
        }
        super(numValueOf, Integer.valueOf(iIntValue), c1185720gqt);
        this.LJII = targetView;
    }
}
