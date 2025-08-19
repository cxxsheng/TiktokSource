package X;

import androidx.fragment.app.Fragment;
import com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X9Z, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X9Z {
    public final Fragment LIZ;
    public final IDanmakuDataSource LIZIZ;
    public final C0XAI LIZJ;
    public final DanmakuConfig LIZLLL;
    public final C848230X9e LJ;
    public final C848280X9j LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0543 A[PHI: r5
      0x0543: PHI (r5v8 long) = (r5v7 long), (r5v23 long) binds: [B:210:0x053f, B:121:0x02c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0222  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C0X8O r69, long r70, long r72) {
        /*
            Method dump skipped, instructions count: 1912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0X9Z.LIZ(X.0X8O, long, long):void");
    }

    public C0X9Z(Fragment lifecycleFragment, IDanmakuDataSource danmakuSource, C0XAI model, DanmakuConfig danmakuConfig, C848230X9e danmakuActivityListHolder) {
        C848280X9j mob = C848280X9j.LIZ;
        Intrinsics.checkNotNullParameter(lifecycleFragment, "lifecycleFragment");
        Intrinsics.checkNotNullParameter(danmakuSource, "danmakuSource");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(danmakuConfig, "danmakuConfig");
        Intrinsics.checkNotNullParameter(danmakuActivityListHolder, "danmakuActivityListHolder");
        Intrinsics.checkNotNullParameter(mob, "mob");
        this.LIZ = lifecycleFragment;
        this.LIZIZ = danmakuSource;
        this.LIZJ = model;
        this.LIZLLL = danmakuConfig;
        this.LJ = danmakuActivityListHolder;
        this.LJFF = mob;
    }
}
