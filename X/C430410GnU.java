package X;

import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.cocreate.api.ICoSearchApi;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GnU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430410GnU {
    public static final /* synthetic */ C430410GnU LIZ = new C430410GnU();

    public static ICoSearchApi LIZ() {
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        return (ICoSearchApi) CreativeNetworkFactory.LIZ(strLIZIZ, ICoSearchApi.class, 1314, null);
    }
}
