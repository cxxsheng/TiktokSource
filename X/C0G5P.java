package X;

import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.api.PublishPermissionApi;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5P, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5P {
    public static final /* synthetic */ C0G5P LIZ = new C0G5P();
    public static final String LIZIZ = AVApiImpl.LIZ().LIZIZ();

    public static PublishPermissionApi LIZ() {
        String API_URL_PREFIX_SI = LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        return (PublishPermissionApi) CreativeNetworkFactory.LIZ(API_URL_PREFIX_SI, PublishPermissionApi.class, 1304, null);
    }
}
