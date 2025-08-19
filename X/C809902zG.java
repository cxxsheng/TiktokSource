package X;

import com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.Collection;

/* renamed from: X.02zG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C809902zG implements ISequenceItemProviderService {
    public static final ConcurrentHashSet<C809502zC> LIZIZ = new ConcurrentHashSet<>();

    @Override // com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService
    public final Collection<C809502zC> LIZ() {
        return LIZIZ;
    }
}
