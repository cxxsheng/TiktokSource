package X;

import com.ss.android.ugc.aweme.discover.api.LiveReservationApi;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gi8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343811Gi8 {
    public static final /* synthetic */ C2343811Gi8 LIZ = new C2343811Gi8();
    public static final LiveReservationApi.RealApi LIZIZ;

    static {
        Object objCreate = SearchApi.LIZJ("https://webcast.amemv.com").create(LiveReservationApi.RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (LiveReservationApi.RealApi) objCreate;
    }
}
