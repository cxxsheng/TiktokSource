package X;

import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12W9, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12W9 implements IAdEventDepend {
    public final C12WH LIZ;

    public C12W9(C12W8 c12w8) {
        this.LIZ = c12w8;
    }

    @Override // com.bytedance.android.ad.sdk.api.IAdEventDepend
    public final void onEventV3(String eventName, JSONObject jSONObject) {
        C12WH c12wh;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (jSONObject != null && (c12wh = this.LIZ) != null) {
            c12wh.onSendUserEvent(eventName, jSONObject);
        }
    }

    @Override // com.bytedance.android.ad.sdk.api.IAdEventDepend
    public void onAdEvent(String str, String str2, long j, long j2, JSONObject jSONObject, String str3) {
        C12WH c12wh = this.LIZ;
        if (c12wh != null) {
            c12wh.onV1Event(new C19809512Vu().LIZ());
        }
    }
}
