package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.124y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197397124y extends C197378124f {
    public final C124W LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C197397124y(C124W cgTracker) {
        super(cgTracker);
        Intrinsics.checkNotNullParameter(cgTracker, "cgTracker");
        this.LIZ = cgTracker;
    }

    public final void LIZJ(String schema, long j, boolean z, Integer num, String str) {
        String str2;
        String string;
        Intrinsics.checkNotNullParameter(schema, "schema");
        C124W c124w = this.LIZ;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("lynx_schema", schema);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[1] = TuplesKt.to("success", str2);
        pairArr[2] = TuplesKt.to("duration", String.valueOf(j));
        String str3 = "";
        if (str == null) {
            str = "";
        }
        pairArr[3] = TuplesKt.to("err_msg", str);
        if (num != null && (string = num.toString()) != null) {
            str3 = string;
        }
        pairArr[4] = TuplesKt.to("err_code", str3);
        c124w.LJL("dygame_tech_cg_lynx_load_result", MapsKt__MapsKt.mapOf(pairArr));
    }
}
