package X;

import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352310Dko {
    public static final C350410Dhk LIZ(DownLinkDataResponse downLinkDataResponse) {
        Intrinsics.checkNotNullParameter(downLinkDataResponse, "<this>");
        C350410Dhk c350410Dhk = new C350410Dhk(downLinkDataResponse.getYataData(), null, null);
        c350410Dhk.setStatusCode(downLinkDataResponse.getStatusCode());
        c350410Dhk.setStatusMsg(downLinkDataResponse.getStatusMsg());
        c350410Dhk.setSuccessToast(downLinkDataResponse.getSuccessToast());
        c350410Dhk.setHeaders(downLinkDataResponse.getHeaders());
        return c350410Dhk;
    }

    public static final C351390DjK LIZIZ(DownLinkDataResponse downLinkDataResponse) {
        Intrinsics.checkNotNullParameter(downLinkDataResponse, "<this>");
        C351390DjK c351390DjK = new C351390DjK(downLinkDataResponse.getYataData(), null);
        c351390DjK.setStatusCode(downLinkDataResponse.getStatusCode());
        c351390DjK.setStatusMsg(downLinkDataResponse.getStatusMsg());
        c351390DjK.setSuccessToast(downLinkDataResponse.getSuccessToast());
        c351390DjK.setHeaders(downLinkDataResponse.getHeaders());
        return c351390DjK;
    }
}
