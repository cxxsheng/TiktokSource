package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.CreateEnableImageDynamic;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0yxM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881650yxM {
    public final InterfaceC1881510yx8 LIZ;
    public final InfiniWindowsPreviewApi LIZIZ;
    public final Function0<Integer> LIZJ;
    public final InterfaceC1881720yxT LIZLLL;
    public boolean LJ;
    public int LJFF;

    public final void LIZLLL() {
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniTextReadProxy:resetAnim] readTextDuration:");
        sb.append(this.LJFF);
        sb.append(" needEnsureReadFinish:");
        sb.append(this.LJ);
        sb.append(" current pos:");
        sb.append(this.LIZJ.invoke().intValue());
        C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
        if (this.LJ && this.LJFF == -1) {
            this.LJ = false;
            int iIntValue = this.LIZJ.invoke().intValue();
            int iLJ = this.LIZ.LJ(this.LIZIZ.r5());
            this.LIZ.LJII(this.LIZLLL.LIZIZ(iIntValue, this.LIZ.LJIILL(this.LIZIZ.r5()), iLJ), iIntValue, iLJ);
        }
    }

    public static boolean LIZJ(InterfaceC741680SwN infiniPack) {
        Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
        if (CreateEnableImageDynamic.LIZ() && InfiniPackDataReviewerExtKt.LJJLIIJ(infiniPack.getData()) && InfiniPackDataReviewerExtKt.LJJI(infiniPack.getData())) {
            return true;
        }
        return false;
    }

    public static int LIZ(int i, InterfaceC741680SwN interfaceC741680SwN) {
        if (interfaceC741680SwN != null && LIZJ(interfaceC741680SwN)) {
            return RangesKt___RangesKt.coerceAtLeast(interfaceC741680SwN.getPlayDuration(), i) + 300;
        }
        return i;
    }

    public static int LIZIZ(int i, InterfaceC741680SwN interfaceC741680SwN) {
        if (interfaceC741680SwN != null && LIZJ(interfaceC741680SwN)) {
            return RangesKt___RangesKt.coerceAtLeast(interfaceC741680SwN.getPlayDuration(), i);
        }
        return i;
    }

    public C1881650yxM(InterfaceC1881510yx8 strategy, InfiniWindowsPreviewApi previewApi, Function0<Integer> getPlayPosition, InterfaceC1881720yxT musicBeatManager) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(getPlayPosition, "getPlayPosition");
        Intrinsics.checkNotNullParameter(musicBeatManager, "musicBeatManager");
        this.LIZ = strategy;
        this.LIZIZ = previewApi;
        this.LIZJ = getPlayPosition;
        this.LIZLLL = musicBeatManager;
        this.LJFF = -1;
    }
}
