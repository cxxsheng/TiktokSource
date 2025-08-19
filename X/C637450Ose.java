package X;

import com.bytedance.android.ec.adapter.api.state.ECRoomState;

/* renamed from: X.0Ose, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637450Ose implements InterfaceC637510Osk<Integer> {
    public final int a;

    @Override // X.InterfaceC637510Osk
    public final Integer getValue() {
        return Integer.valueOf(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public C637450Ose(ECRoomState eCRoomState) {
        ?? r0;
        if (eCRoomState == null) {
            r0 = 0;
        } else {
            r0 = eCRoomState.getExtra().getBoolean("EXTRA_BOOL_ANCHOR_HAS_COMMERCE_PERMISSION");
        }
        this.a = r0;
    }
}
