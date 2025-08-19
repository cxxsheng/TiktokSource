package X;

import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13rs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20186113rs {
    public static final Map<String, IResolution> LIZ;
    public static final IResolution LIZIZ;
    public static final Map<IResolution, String> LIZJ;
    public static final C2280008pn LIZLLL;

    static {
        Map<String, IResolution> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("HDR", IResolution.HDR), TuplesKt.to("超清 4K", IResolution.FourK), TuplesKt.to("超清 2K", IResolution.TwoK), TuplesKt.to("高清 1080P", IResolution.ExtremelyHigh), TuplesKt.to("高清 720P", IResolution.SuperHigh), TuplesKt.to("标清 480P", IResolution.High), TuplesKt.to("标清 360P", IResolution.Standard));
        LIZ = mapMapOf;
        IResolution iResolution = mapMapOf.get("高清 720P");
        Intrinsics.checkNotNull(iResolution);
        LIZIZ = iResolution;
        ArrayList arrayList = new ArrayList(mapMapOf.size());
        for (Map.Entry<String, IResolution> entry : mapMapOf.entrySet()) {
            arrayList.add(TuplesKt.to(entry.getValue(), entry.getKey()));
        }
        LIZJ = MapsKt__MapsKt.toMap(arrayList);
        LIZLLL = C2280008pn.a;
    }

    public static String LIZ(IResolution iResolution) {
        String str = LIZJ.get(iResolution);
        if (str == null) {
            return "高清 720P";
        }
        return str;
    }

    public static IResolution LIZIZ(String str) {
        IResolution iResolution = LIZ.get(str);
        if (iResolution == null) {
            return LIZIZ;
        }
        return iResolution;
    }
}
