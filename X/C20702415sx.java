package X;

import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfoResponse;

/* renamed from: X.15sx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20702415sx extends C20702515sy<C20702715t0, InterfaceC20702615sz> implements InterfaceC410620Fwf {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC410620Fwf
    public final void onSuccess() {
        V v = this.b;
        if (v != 0) {
            CouponInfoResponse couponInfoResponse = (CouponInfoResponse) ((C0G8J) this.a).b;
            if (couponInfoResponse == null) {
                new Exception();
                ((InterfaceC20702615sz) v).k1();
            } else {
                ((InterfaceC20702615sz) v).LLLZIL(couponInfoResponse);
            }
        }
    }

    @Override // X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        V v = this.b;
        if (v != 0) {
            ((InterfaceC20702615sz) v).k1();
        }
    }

    public C20702415sx(C20702715t0 c20702715t0, InterfaceC20702615sz interfaceC20702615sz) {
        super(c20702715t0, interfaceC20702615sz);
        c20702715t0.LIZ(this);
    }
}
