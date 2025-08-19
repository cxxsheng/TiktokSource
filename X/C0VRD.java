package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VRD, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VRD extends C0VRI {
    public final C801500VPl LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0VRD(C801500VPl userInfo, boolean z, String appName) {
        super(1);
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.LIZIZ = userInfo;
        this.LIZJ = z;
        this.LIZLLL = appName;
    }
}
