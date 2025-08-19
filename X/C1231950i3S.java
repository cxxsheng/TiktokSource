package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i3S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231950i3S {
    public final String LIZ;
    public final Aweme LIZIZ;
    public final List<Aweme> LIZJ;
    public final String LIZLLL;
    public final Map<String, Object> LJ;
    public final List<String> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1231950i3S(String interestLabel, Aweme aweme, List<? extends Aweme> awemeList, String eventType, Map<String, ? extends Object> logExtra, List<String> interestInitItem) {
        Intrinsics.checkNotNullParameter(interestLabel, "interestLabel");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(interestInitItem, "interestInitItem");
        this.LIZ = interestLabel;
        this.LIZIZ = aweme;
        this.LIZJ = awemeList;
        this.LIZLLL = eventType;
        this.LJ = logExtra;
        this.LJFF = interestInitItem;
    }
}
