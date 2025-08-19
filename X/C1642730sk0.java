package X;

import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListFilterService;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sk0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642730sk0 implements C07VH {
    public final GiftListFilterService a;
    public final ArrayList<IGift> b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.clear();
    }

    public C1642730sk0(GiftListFilterService listFilterService) {
        Intrinsics.checkNotNullParameter(listFilterService, "listFilterService");
        this.a = listFilterService;
        this.b = new ArrayList<>();
    }
}
