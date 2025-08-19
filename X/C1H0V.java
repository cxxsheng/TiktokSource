package X;

import com.bytedance.multi.rpc.annotation.ContentType;
import com.bytedance.multi.rpc.annotation.HttpMethod;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H0V, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H0V {
    public final String LIZ;
    public final HttpMethod LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Object LJ;

    public C1H0V(String mUrl, HttpMethod mMethod, ContentType mContentType, Map<String, ? extends Object> mQuery, Map<String, ? extends Object> mHeader, Object obj) {
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        Intrinsics.checkNotNullParameter(mMethod, "mMethod");
        Intrinsics.checkNotNullParameter(mContentType, "mContentType");
        Intrinsics.checkNotNullParameter(mQuery, "mQuery");
        Intrinsics.checkNotNullParameter(mHeader, "mHeader");
        this.LIZ = mUrl;
        this.LIZIZ = mMethod;
        this.LIZJ = mQuery;
        this.LIZLLL = mHeader;
        this.LJ = obj;
    }
}
