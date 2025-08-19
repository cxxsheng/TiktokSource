package X;

import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.NearbyCityBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976550bPW {
    public static final NearbyCities.CityBean LIZ(NearbyCityBean nearbyCityBean) {
        Intrinsics.checkNotNullParameter(nearbyCityBean, "<this>");
        Object objLIZ = C021T.LIZ(C021S.LJIIIIZZ(nearbyCityBean), NearbyCities.CityBean.class);
        Intrinsics.checkNotNullExpressionValue(objLIZ, "fromJson(...)");
        return (NearbyCities.CityBean) objLIZ;
    }
}
