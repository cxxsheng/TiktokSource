package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFriendsFeedCardCommonExperiment;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.DisableFamiliarFrequencyControlStrategy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332490kfc extends AbstractC2236911Ca6 {
    public static final C1332490kfc LJ = new C1332490kfc();

    public C1332490kfc() {
        super(CreationFriendsFeedCardCommonExperiment.LIZ, DisableFamiliarFrequencyControlStrategy.LIZ());
    }

    @Override // X.AbstractC2236911Ca6
    public final Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("creation_feed_card_friends_keva_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
