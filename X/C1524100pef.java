package X;

import com.bytedance.android.monitorV2.entity.CustomInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524100pef {
    public static final /* synthetic */ int LIZ = 0;

    public static CustomInfo LIZ(C1524140pej c1524140pej) {
        CustomInfo.Builder builder = new CustomInfo.Builder(c1524140pej.LIZ);
        builder.setUrl(null);
        builder.setCategory(c1524140pej.LIZIZ);
        builder.setMetric(c1524140pej.LIZJ);
        builder.setSample(c1524140pej.LIZLLL);
        builder.setBid("bullet_custom_bid");
        String str = c1524140pej.LJ;
        if (str != null) {
            builder.setBid(str);
        }
        CustomInfo customInfoBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(customInfoBuild, "builder.build()");
        return customInfoBuild;
    }
}
