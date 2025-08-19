package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VRE, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VRE extends C0VRI {
    public final String LIZIZ;
    public final String LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0VRE(String appName, String nickname) {
        super(3);
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        this.LIZIZ = appName;
        this.LIZJ = nickname;
    }
}
