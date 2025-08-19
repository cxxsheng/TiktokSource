package X;

import com.ss.android.ugc.aweme.common.widget.datepicker.NumberPicker;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.NonRecurrNumberPicker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.05pa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1514305pa implements C0X4M {
    public final /* synthetic */ AbstractActivityC1514205pZ a;

    public C1514305pa(AbstractActivityC1514205pZ abstractActivityC1514205pZ) {
        this.a = abstractActivityC1514205pZ;
    }

    @Override // X.C0X4M
    public final void LIZ(NumberPicker numberPicker, int i, int i2) {
        AbstractActivityC1514205pZ abstractActivityC1514205pZ = this.a;
        abstractActivityC1514205pZ.i = i2;
        abstractActivityC1514205pZ.Y3();
        this.a.c4();
        AbstractActivityC1514205pZ abstractActivityC1514205pZ2 = this.a;
        if (!abstractActivityC1514205pZ2.b && !abstractActivityC1514205pZ2.c) {
            NonRecurrNumberPicker nonRecurrNumberPickerH4 = abstractActivityC1514205pZ2.H4();
            final AbstractActivityC1514205pZ abstractActivityC1514205pZ3 = this.a;
            TimonTransmit.android_view_View_post(nonRecurrNumberPickerH4, new Runnable() { // from class: X.05pd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractActivityC1514205pZ abstractActivityC1514205pZ4 = abstractActivityC1514205pZ3;
                    if (abstractActivityC1514205pZ4.e && abstractActivityC1514205pZ4.o4() == null) {
                        abstractActivityC1514205pZ3.P4(false);
                    }
                }
            });
        }
    }
}
