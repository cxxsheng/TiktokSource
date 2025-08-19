package X;

import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C553401yz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String jsbName, long j, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(jsbName, "jsbName");
        C1866710yZG.LJFF("im_jsb_monitor", MapsKt__MapsKt.mapOf(TuplesKt.to("jsb_name", jsbName), TuplesKt.to("params", str), TuplesKt.to("error_code", String.valueOf(i)), TuplesKt.to("error", str2), TuplesKt.to("ext", str3), TuplesKt.to("duration", String.valueOf(j))));
    }
}
