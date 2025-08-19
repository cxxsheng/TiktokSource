package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NP3, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NP3 extends C0NPE {
    public List<? extends C607030Nkg> j;
    public final int k;
    public final List<Integer> l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NP3(List<? extends C607030Nkg> pendingVoList, int i) {
        super(2505);
        Intrinsics.checkNotNullParameter(pendingVoList, "pendingVoList");
        this.j = pendingVoList;
        this.k = i;
        this.l = CollectionsKt__CollectionsKt.mutableListOf(7, 10, 10, Integer.valueOf(UserPublishActiveness.INVALID_VALUE));
    }
}
