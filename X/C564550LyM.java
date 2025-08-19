package X;

import android.os.Bundle;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LyM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564550LyM {
    public static final String LIZIZ(SlidesDetailParams slidesDetailParams) {
        Intrinsics.checkNotNullParameter(slidesDetailParams, "<this>");
        Bundle extraBundle = slidesDetailParams.getExtraBundle();
        if (extraBundle != null) {
            return extraBundle.getString("pre_enter_method");
        }
        return null;
    }

    public static final Pair<Integer, String> LIZ(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) e;
            Integer numValueOf = Integer.valueOf(apiServerException.getErrorCode());
            String errorMsg = apiServerException.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = e.getMessage();
            }
            return TuplesKt.to(numValueOf, errorMsg);
        }
        if (e instanceof ApiException) {
            return TuplesKt.to(Integer.valueOf(((ApiException) e).getErrorCode()), e.getMessage());
        }
        if (e instanceof CronetIOException) {
            return TuplesKt.to(Integer.valueOf(((CronetIOException) e).getStatusCode()), e.getMessage());
        }
        if (e instanceof HttpResponseException) {
            return TuplesKt.to(Integer.valueOf(((HttpResponseException) e).getStatusCode()), e.getMessage());
        }
        Throwable cause = e.getCause();
        if (cause == null) {
            return TuplesKt.to(0, e.toString());
        }
        return LIZ(cause);
    }
}
