package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Zdz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908640Zdz extends AbstractC911030Zhq {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C908640Zdz(String token, JSONObject params, InterfaceC911610Zim callback) {
        super(token, callback, "user_quit_room", params);
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}
