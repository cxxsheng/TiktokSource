package X;

import com.ss.android.ugc.aweme.bizmodule.common.detail.GuessLikeInnerFeedParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997670bxa {
    public final String LIZ;
    public final String LIZIZ;
    public final GuessLikeInnerFeedParam LIZJ;
    public final List<String> LIZLLL;

    public C997670bxa(String sessionId, String enterFrom, GuessLikeInnerFeedParam feedParam) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.LIZ = sessionId;
        this.LIZIZ = enterFrom;
        this.LIZJ = feedParam;
        this.LIZLLL = CollectionsKt__CollectionsKt.mutableListOf("enter_method", "enter_from_merge", "enter_from", "is_other_channel", "source", "enter_from_ad_type");
    }
}
