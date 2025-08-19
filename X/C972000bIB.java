package X;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bIB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972000bIB extends AbstractC1004080c7v {
    public final List<Pair<String, Integer>> LJ;

    @Override // X.AbstractC1004080c7v
    public final String LIZ(int i) {
        return this.LJ.get(i).getFirst();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C972000bIB(List configs) {
        super("体验一下", "我知道了", "长辈模式");
        Intrinsics.checkNotNullParameter(configs, "configs");
        this.LJ = configs;
    }
}
