package X;

import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorPermitDataBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16t4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20957916t4 extends AbstractC20957116sw {
    public final C20987816xt LIZJ;
    public final IAnchorPermitDataBridge LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20957916t4(C20987816xt permitParams, IAnchorPermitData iAnchorPermitData) {
        super(8, "PermitResultEvent");
        Intrinsics.checkNotNullParameter(permitParams, "permitParams");
        this.LIZJ = permitParams;
        this.LIZLLL = iAnchorPermitData;
    }
}
