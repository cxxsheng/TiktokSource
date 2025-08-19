package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardCommonExperiment;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.DisableFrequencyControlStrategy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l8H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350260l8H extends AbstractC2236911Ca6 {
    public static final C1350260l8H LJ = new C1350260l8H();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1350260l8H() {
        CreationFeedCardCommonExperiment creationFeedCardCommonExperiment = CreationFeedCardCommonExperiment.LIZ;
        DisableFrequencyControlStrategy.LIZ();
        super(creationFeedCardCommonExperiment, false);
    }

    @Override // X.AbstractC2236911Ca6
    public final Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("creation_feed_card_common_keva_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
