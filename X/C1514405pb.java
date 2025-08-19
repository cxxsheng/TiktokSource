package X;

import com.ss.android.ugc.aweme.common.widget.datepicker.NumberPicker;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.NonRecurrNumberPicker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.05pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1514405pb implements C0X4M {
    public final /* synthetic */ AbstractActivityC1514205pZ a;

    public C1514405pb(AbstractActivityC1514205pZ abstractActivityC1514205pZ) {
        this.a = abstractActivityC1514205pZ;
    }

    @Override // X.C0X4M
    public final void LIZ(NumberPicker numberPicker, int i, int i2) {
        AbstractActivityC1514205pZ abstractActivityC1514205pZ = this.a;
        abstractActivityC1514205pZ.l = i2;
        abstractActivityC1514205pZ.Y3();
        this.a.c4();
        NonRecurrNumberPicker nonRecurrNumberPickerH4 = this.a.H4();
        final AbstractActivityC1514205pZ abstractActivityC1514205pZ2 = this.a;
        TimonTransmit.android_view_View_post(nonRecurrNumberPickerH4, new Runnable() { // from class: X.05pc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractActivityC1514205pZ abstractActivityC1514205pZ3 = abstractActivityC1514205pZ2;
                if (abstractActivityC1514205pZ3.e && abstractActivityC1514205pZ3.o4() == null) {
                    AbstractActivityC1514205pZ abstractActivityC1514205pZ4 = abstractActivityC1514205pZ2;
                    if (!abstractActivityC1514205pZ4.a && !abstractActivityC1514205pZ4.c) {
                        abstractActivityC1514205pZ4.P4(true);
                    }
                    AbstractActivityC1514205pZ abstractActivityC1514205pZ5 = abstractActivityC1514205pZ2;
                    abstractActivityC1514205pZ5.W4(abstractActivityC1514205pZ5.F4());
                }
            }
        });
    }
}
