package X;

import com.bytedance.android.ec.adapter.api.state.ECRoomState;

/* renamed from: X.0Osh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637480Osh implements InterfaceC637510Osk<Integer> {
    public final int a;

    @Override // X.InterfaceC637510Osk
    public final Integer getValue() {
        return Integer.valueOf(this.a);
    }

    public C637480Osh(ECRoomState eCRoomState) {
        int i;
        if (eCRoomState == null) {
            i = 0;
        } else {
            i = eCRoomState.getExtra().getInt("EXTRA_INT_SHOW_CART");
        }
        this.a = i;
    }
}
