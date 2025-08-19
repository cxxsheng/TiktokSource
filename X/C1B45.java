package X;

import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashSet;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B45, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1B45 {
    public static final HashSet<PullType> LJIIJ;
    public boolean LIZ;
    public int LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ = true;
    public PullType LJFF = PullType.LOAD_MORE;
    public int LJI = -1;
    public boolean LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;

    public abstract Map<String, String> LIZ();

    public abstract Map<String, String> LIZJ();

    public abstract String LIZLLL();

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    static {
        HashSet<PullType> hashSet = new HashSet<>();
        LJIIJ = hashSet;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        hashSet.add(PullType.PRELOAD);
        hashSet.add(PullType.FIRST_PAGE_PRELOAD);
        hashSet.add(PullType.NO_DID_PRELOAD);
        hashSet.add(PullType.FIRST_DID_REFRESH);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x029c  */
    /* JADX WARN: Type inference failed for: r0v55, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2202831B3e LIZIZ() {
        /*
            Method dump skipped, instructions count: 671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1B45.LIZIZ():X.1B3e");
    }

    public final void LJ(PullType pullType) {
        Intrinsics.checkNotNullParameter(pullType, "<set-?>");
        this.LJFF = pullType;
    }
}
