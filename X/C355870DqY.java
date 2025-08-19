package X;

import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355870DqY {
    public static final C02MT LIZ(DownLinkDataResponse downLinkDataResponse) {
        Intrinsics.checkNotNullParameter(downLinkDataResponse, "<this>");
        C02MT c02mt = new C02MT(downLinkDataResponse.getYataData());
        c02mt.LIZLLL(downLinkDataResponse.getStatusMsg());
        c02mt.LIZJ(downLinkDataResponse.getStatusCode());
        return c02mt;
    }
}
