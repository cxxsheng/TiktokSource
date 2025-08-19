package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ijo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479090Ijo {
    public final C479100Ijp LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public C479090Ijo(C479100Ijp postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.LIZ = postData;
        this.LIZIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LIZJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LIZLLL = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }
}
