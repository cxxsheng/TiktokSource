package X;

import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactoryAdapter;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotXTabExtensionsFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cGQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009350cGQ {
    public static final HotSpotXTabExtensionsFactory LIZ(FullFeedExtensionsFactory fullFeedExtensionsFactory) {
        FullFeedExtensionsFactory fullFeedExtensionsFactory2;
        FullFeedExtensionsFactoryAdapter fullFeedExtensionsFactoryAdapter;
        Intrinsics.checkNotNullParameter(fullFeedExtensionsFactory, "<this>");
        if (fullFeedExtensionsFactory instanceof HotSpotXTabExtensionsFactory) {
            return (HotSpotXTabExtensionsFactory) fullFeedExtensionsFactory;
        }
        if ((fullFeedExtensionsFactory instanceof FullFeedExtensionsFactoryAdapter) && (fullFeedExtensionsFactoryAdapter = (FullFeedExtensionsFactoryAdapter) fullFeedExtensionsFactory) != null) {
            fullFeedExtensionsFactory2 = fullFeedExtensionsFactoryAdapter.a;
        } else {
            fullFeedExtensionsFactory2 = null;
        }
        if (!(fullFeedExtensionsFactory2 instanceof HotSpotXTabExtensionsFactory)) {
            return null;
        }
        return (HotSpotXTabExtensionsFactory) fullFeedExtensionsFactory2;
    }
}
