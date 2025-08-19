package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean.SequenceItemProviderWrapper;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.SequenceStatisticsCenter;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.03Sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C888003Sh {
    public final JSONArray LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return SequenceStatisticsCenter.a.LIZIZ(key);
    }

    public final void LIZ(String itemName, C917820Zsn provider) {
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(provider, "provider");
        SequenceStatisticsCenter.a.LIZ(itemName, provider);
        ConcurrentHashSet<C809502zC> concurrentHashSet = C809902zG.LIZIZ;
        C809902zG.LIZIZ.add(new C809502zC(itemName, new SequenceItemProviderWrapper(provider)));
    }
}
