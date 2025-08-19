package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ItB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484900ItB {
    public static final /* synthetic */ int LIZIZ = 0;
    public final JSONObject LIZ;

    public C484900ItB(String nickName, String avatarUrl, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.LIZ = _rawJson_;
    }
}
