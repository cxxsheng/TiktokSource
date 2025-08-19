package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ihs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477890Ihs {
    public final C479470IkQ LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public C477890Ihs(C479470IkQ postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.LIZ = postData;
        this.LIZIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LIZJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LIZLLL = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }
}
