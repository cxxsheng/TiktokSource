package X;

import com.bytedance.android.live.base.IService;
import org.json.JSONObject;

/* renamed from: X.0aNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC936960aNf extends IService {
    boolean LJJJIL(String str);

    void LLILLJJLI(long j, long j2, String str);

    void LLLJ(String str);

    void ensureNotReachHere(Throwable th, String str);

    void monitorCommonLog(String str, JSONObject jSONObject);

    void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2);

    void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    void monitorStatusRate(String str, int i, JSONObject jSONObject);
}
