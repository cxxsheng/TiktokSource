package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ItA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484890ItA {
    public static final /* synthetic */ int LIZIZ = 0;
    public final JSONObject LIZ;

    public C484890ItA(String nickName, String avatarUrl, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.LIZ = _rawJson_;
    }
}
