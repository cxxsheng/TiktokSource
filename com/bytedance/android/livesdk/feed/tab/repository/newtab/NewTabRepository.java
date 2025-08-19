package com.bytedance.android.livesdk.feed.tab.repository.newtab;

import X.C2284821EOn;
import X.C773160UEl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class NewTabRepository extends C2284821EOn {
    public static final Lazy<NewTabRepository> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(39));
    public static final Lazy<NewTabRepository> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(40));

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewTabRepository(C773160UEl local, NewTabDataSource remote) {
        super(local, remote);
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(remote, "remote");
    }
}
