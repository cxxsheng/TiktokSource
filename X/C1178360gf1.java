package X;

import android.content.Context;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gf1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178360gf1 implements InterfaceC1176180gbV {
    public final TextView LIZ;
    public final Integer LIZIZ;
    public final C1178370gf2 LIZJ;

    @Override // X.InterfaceC1176180gbV
    public final void reset() {
        FragmentActivity fragmentActivity;
        PropertyManager propertyManager;
        Context context = this.LIZ.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (propertyManager = C0ZIJ.LIZIZ(fragmentActivity).a) != null) {
            propertyManager.fl1(this.LIZJ);
        }
    }

    @Override // X.InterfaceC1176180gbV
    public final void bind() {
        FragmentActivity fragmentActivity;
        PropertyManager propertyManager;
        Context context = this.LIZ.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (propertyManager = C0ZIJ.LIZIZ(fragmentActivity).a) != null) {
            propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LIZJ});
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0gf2] */
    public C1178360gf1(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.LIZ = textView;
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextSecondary));
        Integer numLIZJ = C1170870gSw.LIZJ(textView.getContext(), R.color.TextSecondary);
        if (numLIZJ != null) {
            this.LIZIZ = Integer.valueOf(numLIZJ.intValue());
        }
        final C0CVN c0cvn = new C0CVN(numValueOf);
        final C0CVN c0cvn2 = new C0CVN(this.LIZIZ);
        this.LIZJ = new PropertyHolder<C0CVN>(c0cvn, c0cvn2) { // from class: X.0gf2
            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
            public final void LJIIIIZZ(C0CVN c0cvn3) {
                C0CVN property = c0cvn3;
                Intrinsics.checkNotNullParameter(property, "property");
                Integer num = property.LIZ;
                if (num != null) {
                    C1178360gf1 c1178360gf1 = this.LJII;
                    c1178360gf1.LIZ.setTextColor(num.intValue());
                }
            }
        };
    }
}
