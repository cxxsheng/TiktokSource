package X;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdBaseResponse;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.19D5, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19D5 {
    public static DrawAdBaseResponse LIZ(SsResponse ssResponse, Function0 createT) {
        String value;
        Intrinsics.checkNotNullParameter(ssResponse, "<this>");
        Intrinsics.checkNotNullParameter(createT, "createT");
        DrawAdBaseResponse drawAdBaseResponse = (DrawAdBaseResponse) ssResponse.body();
        if (drawAdBaseResponse == null) {
            drawAdBaseResponse = (DrawAdBaseResponse) createT.invoke();
        }
        List<Header> listHeaders = ssResponse.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
        Iterator<Header> it = listHeaders.iterator();
        while (true) {
            if (it.hasNext()) {
                Header next = it.next();
                if (StringsKt__StringsJVMKt.equals(next.getName(), "X-Tt-Logid", true)) {
                    value = next.getValue();
                    break;
                }
            } else {
                value = null;
                break;
            }
        }
        drawAdBaseResponse.setHeaderRequestId(value);
        drawAdBaseResponse.setHttpCode(ssResponse.code());
        drawAdBaseResponse.setHttpMessage(ssResponse.message());
        return drawAdBaseResponse;
    }
}
