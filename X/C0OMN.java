package X;

import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;

/* renamed from: X.0OMN, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OMN extends ECEventV3 {
    public C0OMN(String str, String str2, String str3, String str4, long j) {
        super("livesdk_product_explain_duration");
        this.LIZJ.LIZJ("room_id", str);
        this.LIZJ.LIZJ("anchor_id", str2);
        this.LIZJ.LIZJ("commodity_id", str3);
        this.LIZJ.LIZJ("commodity_type", str4);
        this.LIZJ.LIZIZ(j, "duration");
    }
}
