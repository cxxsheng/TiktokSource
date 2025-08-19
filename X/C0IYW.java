package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IYW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IYW {
    public static final /* synthetic */ int LJI = 0;
    public final long LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;
    public final long LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;

    public C0IYW(long j, List<String> shortLimitExceptAppId, List<String> shortLimitExceptScene, long j2, List<String> longLimitExceptAppId, List<String> longLimitExceptScene) {
        Intrinsics.checkNotNullParameter(shortLimitExceptAppId, "shortLimitExceptAppId");
        Intrinsics.checkNotNullParameter(shortLimitExceptScene, "shortLimitExceptScene");
        Intrinsics.checkNotNullParameter(longLimitExceptAppId, "longLimitExceptAppId");
        Intrinsics.checkNotNullParameter(longLimitExceptScene, "longLimitExceptScene");
        this.LIZ = j;
        this.LIZIZ = shortLimitExceptAppId;
        this.LIZJ = shortLimitExceptScene;
        this.LIZLLL = j2;
        this.LJ = longLimitExceptAppId;
        this.LJFF = longLimitExceptScene;
    }
}
