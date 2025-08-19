package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oZt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482700oZt {
    public static final C1482700oZt LIZIZ = new C1482700oZt();
    public final /* synthetic */ C1483030oaQ LIZ = C1483030oaQ.LIZ;

    public final C2399231IpK LIZ() {
        this.LIZ.getClass();
        C2399231IpK c2399231IpK = C1483030oaQ.LIZIZ;
        if (c2399231IpK != null) {
            Gson gson = new Gson();
            Object objFromJson = GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, c2399231IpK), (Class<Object>) C2399231IpK.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson(gson.toJson(this), this::class.java)");
            return (C2399231IpK) objFromJson;
        }
        return null;
    }

    public final boolean LIZIZ() {
        String strLJJII;
        this.LIZ.getClass();
        C2399231IpK c2399231IpK = C1483030oaQ.LIZIZ;
        if (c2399231IpK != null && !Intrinsics.areEqual(c2399231IpK.LJFF(), "")) {
            C2399231IpK c2399231IpK2 = C1483030oaQ.LIZIZ;
            if (c2399231IpK2 != null) {
                strLJJII = c2399231IpK2.LJJII();
            } else {
                strLJJII = null;
            }
            if (!Intrinsics.areEqual(strLJJII, "0")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
