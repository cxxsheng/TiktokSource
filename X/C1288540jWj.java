package X;

import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import org.json.JSONObject;

/* renamed from: X.0jWj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288540jWj implements InterfaceC1288560jWl {
    public static final C1288540jWj LIZ = new C1288540jWj();

    @Override // X.InterfaceC1288560jWl
    public final void onEventV3(String str, JSONObject jSONObject) {
        IAppLogDepend iAppLogDepend;
        if (jSONObject != null && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            iAppLogDepend.onEventV3Json(str, jSONObject);
        }
    }
}
