package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Zgu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910450Zgu extends AbstractC911030Zhq {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C910450Zgu(String token, JSONObject params, InterfaceC911610Zim callback) {
        super(token, callback, "client_predict_drawer", params);
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}
