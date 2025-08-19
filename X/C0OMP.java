package X;

import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;

/* renamed from: X.0OMP, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OMP extends ECEventV3 {
    public C0OMP(String str, String str2, long j) {
        super("livesdk_product_card_time");
        this.LIZJ.LIZJ("anchor_id", str);
        this.LIZJ.LIZJ("room_id", str2);
        this.LIZJ.LIZIZ(j, "duration");
    }
}
