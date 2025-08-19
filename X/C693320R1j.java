package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C693320R1j {
    public static final C693320R1j LIZ = new C693320R1j();

    public final String LIZ(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        String json = GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), any);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
