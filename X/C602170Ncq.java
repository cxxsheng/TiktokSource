package X;

import com.bytedance.android.shopping.store.home.event.ChangeStateType;
import com.bytedance.android.shopping.store.viewmodel.ShopStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ncq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602170Ncq implements C090S {
    public final int LIZ;
    public final ChangeStateType LIZIZ;
    public final ShopStatus LIZJ;

    public C602170Ncq(int i, ChangeStateType changeType, ShopStatus shopStatus) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        this.LIZ = i;
        this.LIZIZ = changeType;
        this.LIZJ = shopStatus;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C602170Ncq(int i, ShopStatus shopStatus, int i2) {
        ChangeStateType changeStateType;
        if ((i2 & 2) != 0) {
            changeStateType = ChangeStateType.HAND;
        } else {
            changeStateType = null;
        }
        this(i, changeStateType, (i2 & 4) != 0 ? null : shopStatus);
    }
}
