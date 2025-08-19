package X;

import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionList;

/* renamed from: X.0Osj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637500Osj implements InterfaceC637510Osk<Integer> {
    public final int a;

    @Override // X.InterfaceC637510Osk
    public final Integer getValue() {
        return Integer.valueOf(this.a);
    }

    public C637500Osj(ECPromotionList eCPromotionList) {
        int i;
        if (eCPromotionList == null) {
            i = 0;
        } else {
            i = eCPromotionList.p;
        }
        this.a = i;
    }
}
