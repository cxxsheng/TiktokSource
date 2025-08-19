package X;

import com.ss.android.ugc.aweme.services.social.composer.slabs.Filter;
import com.ss.ugc.aweme.filter.FilterConfig;

/* renamed from: X.0L7V, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L7V {
    public static final C0L7Y LIZ(Filter filter) {
        if (filter == null) {
            return null;
        }
        C0L7Y c0l7y = new C0L7Y();
        FilterConfig filterConfig = new FilterConfig("", null);
        filterConfig.setFilterId(filter.getId());
        filterConfig.setFilterIntensity(Float.valueOf(filter.getFilterIntensity()));
        c0l7y.LIZIZ(filterConfig);
        return c0l7y;
    }
}
