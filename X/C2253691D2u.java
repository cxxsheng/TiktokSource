package X;

import com.ss.android.ugc.aweme.feed.recommend.event.UpdateSource;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D2u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253691D2u {
    public final String LIZ;
    public final List<User> LIZIZ;
    public final Integer LIZJ;
    public final UpdateSource LIZLLL;

    public C2253691D2u(String aid, List<User> list, Integer num, UpdateSource source) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = aid;
        this.LIZIZ = list;
        this.LIZJ = num;
        this.LIZLLL = source;
    }
}
