package X;

import Y.ARunnableS175S0200000_44;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ad.rewarded.api.ITemplateReadCallback;
import com.bytedance.android.ad.rewarded.lynx.ITemplateReadTask;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.ss.android.ad.lynx.api.ITemplateCreator;
import com.ss.android.ad.lynx.api.model.TemplateDataInfo;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.StyleInfo;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.18tW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21470318tW implements ITemplateReadTask {
    public final StyleInfo LIZ;
    public final BaseAd LIZIZ;
    public final AtomicBoolean LIZJ = new AtomicBoolean();
    public final AtomicBoolean LIZLLL = new AtomicBoolean();
    public final ITemplateCreator LJ = (ITemplateCreator) BDAServiceManager.getService(ITemplateCreator.class);
    public boolean LJFF;
    public final boolean LJI;

    @Override // com.bytedance.android.ad.rewarded.lynx.ITemplateReadTask
    public final void cancel() {
        this.LIZLLL.set(true);
    }

    @Override // com.bytedance.android.ad.rewarded.lynx.ITemplateReadTask
    public final TemplateDataInfo LIZ() {
        this.LIZIZ.getMonitorParams().setDynamicTempLoadBeginCurTime(System.currentTimeMillis());
        return LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7 A[PHI: r2
      0x00f7: PHI (r2v1 com.ss.android.ad.lynx.api.model.TemplateDataInfo) = 
      (r2v0 com.ss.android.ad.lynx.api.model.TemplateDataInfo)
      (r2v0 com.ss.android.ad.lynx.api.model.TemplateDataInfo)
      (r2v4 com.ss.android.ad.lynx.api.model.TemplateDataInfo)
     binds: [B:47:0x00ca, B:49:0x00ce, B:56:0x00f5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ad.lynx.api.model.TemplateDataInfo LIZIZ() {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21470318tW.LIZIZ():com.ss.android.ad.lynx.api.model.TemplateDataInfo");
    }

    @Override // com.bytedance.android.ad.rewarded.lynx.ITemplateReadTask
    public final void executeAsync(ITemplateReadCallback iTemplateReadCallback, LifecycleOwner lifecycleOwner) {
        this.LIZIZ.getMonitorParams().setDynamicTempLoadBeginCurTime(System.currentTimeMillis());
        BDARExecutors.INSTANCE.background().execute(new ARunnableS175S0200000_44(this, iTemplateReadCallback, 0));
    }

    public C21470318tW(BaseAd baseAd, StyleInfo styleInfo, boolean z) {
        this.LIZIZ = baseAd;
        this.LIZ = styleInfo;
        this.LJI = z;
    }
}
