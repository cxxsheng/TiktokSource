package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tjs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681090tjs extends AbstractC1681100tjt {
    public final List<Aweme> LIZ;
    public final boolean LIZIZ;

    public C1681090tjs() {
        this(CollectionsKt__CollectionsKt.emptyList(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1681090tjs(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
