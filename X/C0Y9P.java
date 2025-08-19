package X;

import com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y9P, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y9P {
    public static final SearchAutoPlayScrollStateObserver LIZ(Function1<? super SearchAutoPlayScrollStateObserver, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        SearchAutoPlayScrollStateObserver searchAutoPlayScrollStateObserver = new SearchAutoPlayScrollStateObserver();
        init.invoke(searchAutoPlayScrollStateObserver);
        return searchAutoPlayScrollStateObserver;
    }
}
