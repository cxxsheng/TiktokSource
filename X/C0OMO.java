package X;

import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;

/* renamed from: X.0OMO, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OMO extends ECEventV3 {
    public C0OMO(String str, String str2, String str3, long j) {
        super("livesdk_product_entrance_time");
        this.LIZJ.LIZJ("anchor_id", str);
        this.LIZJ.LIZJ("room_id", str2);
        this.LIZJ.LIZJ("follow_status", str3);
        this.LIZJ.LIZIZ(j, "duration");
    }
}
