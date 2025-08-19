package X;

import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877210YMq {
    public static final /* synthetic */ C877210YMq LIZ = new C877210YMq();

    public static ISearchBusinessService LIZ() {
        Object orNull = ServiceManagerExt.getOrNull((Class<Object>) ISearchBusinessService.class);
        Intrinsics.checkNotNull(orNull);
        return (ISearchBusinessService) orNull;
    }

    public static ISearchBusinessService LIZIZ() {
        return (ISearchBusinessService) ServiceManagerExt.getOrNull(ISearchBusinessService.class);
    }
}
