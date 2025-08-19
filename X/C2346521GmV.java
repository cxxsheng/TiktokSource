package X;

import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.ErrorType;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.NodeType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GmV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2346521GmV extends C2346561GmZ {
    public final ErrorType LIZJ;
    public final int LIZLLL;
    public final String LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2346521GmV(Action action, ErrorType errorType, int i, String errorMsg) {
        super(action, NodeType.FAILURE);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZJ = errorType;
        this.LIZLLL = i;
        this.LJ = errorMsg;
    }
}
