package X;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10zX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19469210zX<T> extends AbstractC19469610zb {
    public final List<T> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final List<User> LIZLLL;

    public C19469210zX() {
        this(false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), false);
    }

    public C19469210zX(boolean z, List list, List oftenWatchUserList, boolean z2) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(oftenWatchUserList, "oftenWatchUserList");
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = oftenWatchUserList;
    }
}
