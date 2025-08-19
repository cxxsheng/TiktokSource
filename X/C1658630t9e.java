package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aggregation.repository.InfiniteMixFeedRepository;
import com.ss.android.ugc.aweme.aggregation.repository.MixFeedRepository;
import com.ss.android.ugc.aweme.aggregation.repository.PlayletFeedRepository;
import com.ss.android.ugc.aweme.aggregation.repository.StoryFeedPagedRepo;
import com.ss.android.ugc.aweme.aggregation.repository.StoryFeedProfileRepo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1658630t9e {
    public static InterfaceC1658610t9c LIZ(C1658570t9Y params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("params type is ");
        sb.append(params.LIZ);
        CrashlyticsWrapper.log("Moment_debug", StringBuilderCache.release(sb));
        String str = "";
        switch (C1658580t9Z.LIZ[params.LIZ.ordinal()]) {
            case 1:
                if (params.LIZLLL == 4) {
                    Aweme aweme = params.LIZIZ;
                    String str2 = params.LIZJ;
                    if (str2 != null) {
                        str = str2;
                    }
                    return new StoryFeedProfileRepo(str, params.LIZLLL, params.LJ, aweme);
                }
                Aweme aweme2 = params.LIZIZ;
                String str3 = params.LIZJ;
                if (str3 != null) {
                    str = str3;
                }
                return new StoryFeedPagedRepo(params.LIZLLL, params.LJ, params.LJFF, aweme2, str);
            case 2:
                Aweme aweme3 = params.LIZIZ;
                String str4 = params.LIZJ;
                if (str4 != null) {
                    str = str4;
                }
                return new StoryFeedPagedRepo(params.LIZLLL, params.LJ, params.LJFF, aweme3, str);
            case 3:
                return new MixFeedRepository(params.LIZIZ, params.LJ);
            case 4:
                return new InfiniteMixFeedRepository(params.LIZIZ, params.LJ);
            case 5:
                return new PlayletFeedRepository(params.LIZIZ, params.LJ);
            case 6:
                C1ISK c1isk = C1ISK.LIZIZ;
                Aweme aweme4 = params.LIZIZ;
                String str5 = params.LIZJ;
                if (str5 != null) {
                    str = str5;
                }
                Object objLJFF = c1isk.LJFF(params.LIZLLL, params.LJ, params.LJFF, aweme4, str);
                Intrinsics.checkNotNull(objLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.feed.api.story.repository.IFeedRepository");
                return (InterfaceC1658610t9c) objLJFF;
            default:
                return new InterfaceC1658610t9c() { // from class: X.0t9f
                };
        }
    }
}
