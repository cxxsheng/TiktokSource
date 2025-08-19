package X;

import com.bytedance.android.gamecp.host_api.model.abtest.ClientABTestKey;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.124p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197388124p {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZIZ(ClientABTestKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C19680711sY.LIZ(key, false);
    }

    public static Object LIZ(ClientABTestKey key, String str) {
        C19758012Bz c19758012Bz;
        C124W c124w;
        C197376124d c197376124d;
        Intrinsics.checkNotNullParameter(key, "key");
        Object objLIZ = C19680711sY.LIZ(key, true);
        if (str != null) {
            String key2 = key.LIZ;
            Intrinsics.checkNotNullExpressionValue(key2, "key");
            String strLIZIZ = C19680711sY.LIZIZ(key2);
            C197358123l c197358123lLIZJ = CGInstanceManagerV2.LIZJ(str);
            if (c197358123lLIZJ != null && (c19758012Bz = c197358123lLIZJ.LIZ) != null && (c124w = (C124W) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(C124W.class))) != null && (c197376124d = c124w.o) != null) {
                String key3 = key.LIZ;
                Intrinsics.checkNotNullExpressionValue(key3, "key");
                c197376124d.LIZ.LJL("dygame_tech_cg_experiment_exposure", MapsKt__MapsKt.mapOf(TuplesKt.to("ab_key", key3), TuplesKt.to("cg_vid", String.valueOf(strLIZIZ))));
            }
        }
        return objLIZ;
    }
}
