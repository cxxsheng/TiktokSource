package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceVideoInfoManager;
import com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantAwardManager;
import com.ss.android.ugc.pendant_base.enhance_pendant.feed.EnhanceVideoData;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter;
import com.ss.android.ugc.pendant_base.presenter.exp.PendantProgressOptExp;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0fRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1131780fRt extends C1129760fOd implements InterfaceC1129440fO7, InterfaceC1102320egN, InterfaceC1131990fSE {
    public final C1131790fRu b = new C1131790fRu();

    @Override // X.InterfaceC1129440fO7
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1102320egN
    public final void fX0() {
    }

    @Override // X.InterfaceC1129440fO7
    public final String LJIJ() {
        return this.b.LJI;
    }

    @Override // X.InterfaceC1129440fO7
    public final float LJIJJ() {
        return this.b.LJFF;
    }

    @Override // X.InterfaceC1129440fO7
    public final void LJJ() {
        this.b.LJIIIZ = 0L;
    }

    @Override // X.InterfaceC1129440fO7
    public final float getCurrentCount() {
        return this.b.LIZJ;
    }

    @Override // X.InterfaceC1129440fO7
    public final long getTotalCount() {
        return this.b.LJ;
    }

    @Override // X.InterfaceC1129440fO7
    public final void stopTimer() {
        this.b.LIZJ();
    }

    @Override // X.InterfaceC1129440fO7
    public final void LIZIZ() {
        C1131790fRu c1131790fRu = this.b;
        Disposable disposable = c1131790fRu.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
        c1131790fRu.LJIIIIZZ = null;
    }

    @Override // X.InterfaceC1128750fN0
    public final float getProgress() {
        float fCoerceIn;
        C1131790fRu c1131790fRu = this.b;
        c1131790fRu.getClass();
        int iIntValue = ((Number) PendantProgressOptExp.LIZ.getValue()).intValue();
        if (iIntValue != 1 && iIntValue != 2) {
            fCoerceIn = c1131790fRu.LIZJ / c1131790fRu.LJ;
        } else {
            fCoerceIn = RangesKt___RangesKt.coerceIn(c1131790fRu.LIZLLL, 0.0f, 100.0f) / 100.0f;
        }
        return Math.min(1.0f, fCoerceIn);
    }

    public void uT() {
        C1129430fO6 c1129430fO6B;
        InterfaceC1129480fOB interfaceC1129480fOB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(":on progress full");
        C1128530fMe.LIZ(StringBuilderCache.release(sb));
        BasePendantPresenter basePendantPresenterLJJI = LJJI();
        if (basePendantPresenterLJJI != null && (c1129430fO6B = basePendantPresenterLJJI.b()) != null && (interfaceC1129480fOB = c1129430fO6B.LIZLLL) != null) {
            interfaceC1129480fOB.LIZ();
        }
    }

    @Override // X.InterfaceC1129440fO7
    public final void LJ(float f) {
        this.b.LIZJ = f;
    }

    public void LJIILLIIL(long j) {
        C1131790fRu.LIZIZ(this.b);
    }

    @Override // X.InterfaceC1129440fO7
    public final void updateTotalCount(long j) {
        this.b.LJ = j;
    }

    @Override // X.InterfaceC1131990fSE
    public final void LJIL(String videoTag) {
        Intrinsics.checkNotNullParameter(videoTag, "videoTag");
        if (EnhanceVideoInfoManager.LIZLLL(videoTag)) {
            EnhanceVideoInfoManager.LJII(true);
        }
    }

    public void onProgressUpdate(float f) {
        BasePendantPresenter basePendantPresenterLJJI = LJJI();
        if (basePendantPresenterLJJI != null) {
            basePendantPresenterLJJI.updateProgress(f);
        }
    }

    @Override // X.InterfaceC1129440fO7
    public final void LJIIIIZZ(InterfaceC1131990fSE callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1131790fRu c1131790fRu = this.b;
        c1131790fRu.getClass();
        if (!((ArrayList) c1131790fRu.LJII).contains(callback)) {
            ((ArrayList) c1131790fRu.LJII).add(callback);
        }
    }

    @Override // X.InterfaceC1129440fO7
    public final void LJIILJJIL(InterfaceC1102320egN callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1131790fRu c1131790fRu = this.b;
        c1131790fRu.getClass();
        if (!((ArrayList) c1131790fRu.LIZ).contains(callback)) {
            ((ArrayList) c1131790fRu.LIZ).add(callback);
        }
    }

    @Override // X.InterfaceC1131990fSE
    public final void LJFF(String videoTag) {
        IVideoPendant iVideoPendantLIZIZ;
        IVideoPendant iVideoPendantLIZIZ2;
        int iLIZ;
        Intrinsics.checkNotNullParameter(videoTag, "videoTag");
        ConcurrentHashMap<String, EnhanceVideoData> concurrentHashMap = EnhanceVideoInfoManager.LIZ;
        ConcurrentHashMap<String, EnhanceVideoData> concurrentHashMap2 = EnhanceVideoInfoManager.LIZ;
        EnhanceVideoData enhanceVideoData = concurrentHashMap2.get(videoTag);
        if (enhanceVideoData != null) {
            int i = enhanceVideoData.LIZLLL + 1;
            enhanceVideoData.LIZLLL = i;
            if (enhanceVideoData.LJ == 0) {
                enhanceVideoData.LJ = i;
            }
        }
        if (EnhanceVideoInfoManager.LIZLLL(videoTag)) {
            Lazy lazy = VideoPendantAwardManager.LIZ;
            EnhanceVideoData enhanceVideoData2 = concurrentHashMap2.get(videoTag);
            if (enhanceVideoData2 != null && (iLIZ = enhanceVideoData2.LIZ()) != 0) {
                VideoPendantAwardManager.LIZJ += iLIZ;
                VideoPendantAwardManager.LIZIZ += iLIZ;
                GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
                InterfaceC1132130fSS interfaceC1132130fSS = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
                if (interfaceC1132130fSS != null) {
                    interfaceC1132130fSS.LJLLLL(VideoPendantAwardManager.LIZIZ, false);
                }
                InterfaceC1132130fSS interfaceC1132130fSS2 = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
                if (interfaceC1132130fSS2 != null) {
                    interfaceC1132130fSS2.LJJZ(iLIZ);
                }
                InterfaceC1132130fSS interfaceC1132130fSS3 = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
                if (interfaceC1132130fSS3 != null) {
                    interfaceC1132130fSS3.LJJLIIIJLJLI();
                }
            }
        }
        if (!EnhanceVideoInfoManager.LIZLLL(videoTag)) {
            EnhanceVideoInfoManager.LJII(false);
            boolean z = C1134510fWI.LIZ;
            C1134510fWI.LIZ = false;
            IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
            if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ2 = iPendantFactoryLJII.LIZIZ()) != null) {
                iVideoPendantLIZIZ2.stopPendantCount();
            }
            IPendantFactory iPendantFactoryLJII2 = PendantFactoryImpl.LJII();
            if (iPendantFactoryLJII2 != null && (iVideoPendantLIZIZ = iPendantFactoryLJII2.LIZIZ()) != null) {
                iVideoPendantLIZIZ.startPendantCount();
            }
        }
    }

    @Override // X.InterfaceC1129440fO7
    public final void LJIIJ(float f, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C1131790fRu c1131790fRu = this.b;
        c1131790fRu.LJFF = f;
        c1131790fRu.getClass();
        c1131790fRu.LJI = from;
    }

    @Override // X.InterfaceC1129440fO7
    public final void LJIIZILJ(long j, String videoTag) {
        Intrinsics.checkNotNullParameter(videoTag, "videoTag");
        this.b.LIZ(j, videoTag);
    }
}
