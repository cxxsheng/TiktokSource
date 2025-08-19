package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871780Y1t implements QModel {
    public final Aweme a;
    public final ItemMobParam b;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C871780Y1t(Aweme aweme, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.a = aweme;
        this.b = itemMobParam;
    }
}
