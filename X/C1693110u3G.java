package X;

import android.widget.TextView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService;
import com.ss.android.ugc.aweme.payment.service.PaymentTagUtilService;
import com.ss.ugc.aweme.EntertainmentItemLabel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u3G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693110u3G implements IPaymentTagUtilService {
    public static final C1693110u3G LIZIZ = new C1693110u3G();
    public final /* synthetic */ IPaymentTagUtilService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
    public final TextView LIZ(DuxTextView duxTextView) {
        return this.LIZ.LIZ(duxTextView);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
    public final TextView LIZIZ(DuxTextView duxTextView, EntertainmentItemLabel labelInfo, boolean z) {
        Intrinsics.checkNotNullParameter(labelInfo, "labelInfo");
        return this.LIZ.LIZIZ(duxTextView, labelInfo, z);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
    public final TextView LIZJ(DuxTextView duxTextView) {
        return this.LIZ.LIZJ(duxTextView);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
    public final TextView LIZLLL(DuxTextView duxTextView, Aweme aweme, boolean z, Function1 function1) {
        return this.LIZ.LIZLLL(duxTextView, aweme, z, function1);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
    public final int LJ(Aweme aweme) {
        return this.LIZ.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
    public final TextView LJFF(DuxTextView duxTextView, Aweme aweme, boolean z, Function1 function1) {
        return this.LIZ.LJFF(duxTextView, aweme, z, function1);
    }

    public C1693110u3G() {
        IPaymentTagUtilService iPaymentTagUtilServiceLJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaymentTagUtilService.class, false);
        if (serviceFromMap != null) {
            iPaymentTagUtilServiceLJI = (IPaymentTagUtilService) serviceFromMap;
        } else {
            iPaymentTagUtilServiceLJI = PaymentTagUtilService.LJI();
        }
        this.LIZ = iPaymentTagUtilServiceLJI == null ? new IPaymentTagUtilService() { // from class: X.0u3H
            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
            public final TextView LIZ(DuxTextView duxTextView) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
            public final TextView LIZIZ(DuxTextView duxTextView, EntertainmentItemLabel labelInfo, boolean z) {
                Intrinsics.checkNotNullParameter(labelInfo, "labelInfo");
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
            public final TextView LIZJ(DuxTextView duxTextView) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
            public final TextView LIZLLL(DuxTextView duxTextView, Aweme aweme, boolean z, Function1 function1) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
            public final int LJ(Aweme aweme) {
                return -1;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
            public final TextView LJFF(DuxTextView duxTextView, Aweme aweme, boolean z, Function1 function1) {
                return null;
            }
        } : iPaymentTagUtilServiceLJI;
    }
}
