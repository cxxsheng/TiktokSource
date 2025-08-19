package X;

import com.bytedance.android.livesdk.dislike.ItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06cA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1685906cA extends C07MS {
    public final C1771506py LIZJ;
    public final C1656606Tx LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1685906cA(C1771506py shareFansHelper, C1656606Tx shareFansAction, ItemType identity) {
        super(identity, shareFansAction);
        Intrinsics.checkNotNullParameter(shareFansHelper, "shareFansHelper");
        Intrinsics.checkNotNullParameter(shareFansAction, "shareFansAction");
        Intrinsics.checkNotNullParameter(identity, "identity");
        this.LIZJ = shareFansHelper;
        this.LIZLLL = shareFansAction;
    }
}
