package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BC6, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BC6 extends C1B8Z {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public String LIZLLL;

    public C1BC6(String eventType, Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = eventType;
        this.LIZLLL = "like";
    }
}
