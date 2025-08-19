package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.ugc.aweme.commerce.NearbyModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T3t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C744900T3t {
    public static final void LIZ(EventMapBuilder uploadParam, InterfaceC744940T3x interfaceC744940T3x) {
        NearbyModel nearbyModelYr;
        String douyinCircleName;
        Intrinsics.checkNotNullParameter(uploadParam, "uploadParam");
        if (interfaceC744940T3x != null && (nearbyModelYr = interfaceC744940T3x.yr()) != null && (douyinCircleName = nearbyModelYr.getDouyinCircleName()) != null && douyinCircleName.length() != 0) {
            uploadParam.appendParam("circle_name", douyinCircleName);
        }
    }
}
