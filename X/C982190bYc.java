package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.UserItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982190bYc {
    public final boolean LIZ;
    public final List<Aweme> LIZIZ;
    public final boolean LIZJ;
    public final List<UserItem> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C982190bYc(boolean z, List<? extends Aweme> diffList, boolean z2, List<UserItem> list) {
        Intrinsics.checkNotNullParameter(diffList, "diffList");
        this.LIZ = z;
        this.LIZIZ = diffList;
        this.LIZJ = z2;
        this.LIZLLL = list;
    }
}
