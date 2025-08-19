package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Zhq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC911030Zhq {
    public final String LIZ;
    public final InterfaceC911610Zim LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;
    public final boolean LJ;

    public /* synthetic */ AbstractC911030Zhq(String str, InterfaceC911610Zim interfaceC911610Zim, String str2, JSONObject jSONObject) {
        this(str, interfaceC911610Zim, str2, jSONObject, true);
    }

    public AbstractC911030Zhq(String token, InterfaceC911610Zim interfaceC911610Zim, String businessName, JSONObject params, boolean z) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = token;
        this.LIZIZ = interfaceC911610Zim;
        this.LIZJ = businessName;
        this.LIZLLL = params;
        this.LJ = z;
    }
}
