package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0IcD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474380IcD {
    public final String LIZ;
    public JSONArray LIZIZ;
    public final String LIZJ;

    public C474380IcD(String routeId, String appId, String mpType) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(mpType, "mpType");
        this.LIZ = mpType;
        this.LIZIZ = new JSONArray();
        int iHashCode = mpType.hashCode();
        String str = "micro_game";
        if (iHashCode == 1355178125 ? !mpType.equals("micro_game") : iHashCode == 1590178303 ? !mpType.equals("interaction_game") : !(iHashCode == 1908893825 && mpType.equals("sc_game"))) {
            str = "micro_app";
        }
        this.LIZJ = str;
    }
}
