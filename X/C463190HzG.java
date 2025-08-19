package X;

import com.bytedance.common.push.BaseJson;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463190HzG extends BaseJson implements InterfaceC463320HzT {
    public final InterfaceC463320HzT a;

    public C463190HzG(InterfaceC463320HzT mIEventAbility) {
        Intrinsics.checkNotNullParameter(mIEventAbility, "mIEventAbility");
        this.a = mIEventAbility;
    }

    @Override // X.InterfaceC463320HzT
    public final void LIZ(String eventName, JSONObject params) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        add(params, "client_time", System.currentTimeMillis());
        this.a.LIZ(eventName, params);
    }
}
