package X;

import com.bytedance.ies.android.base.runtime.depend.INetworkDepend;
import com.bytedance.ies.android.base.runtime.network.RequestMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qdD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561640qdD {
    public static AbstractC1518490pVc LIZ(RequestMethod method, C1561650qdE request) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(request, "request");
        INetworkDepend iNetworkDepend = C1561650qdE.LJIIIIZZ;
        if (iNetworkDepend != null) {
            return iNetworkDepend.requestForString(method, request);
        }
        return null;
    }
}
