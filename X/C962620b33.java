package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.LayerMaskCoverConfig;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.LayerMaskCoverSize;
import kotlin.Result;
import kotlin.ResultKt;

@ABKey("layerMask_cover_config")
/* renamed from: X.0b33, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962620b33 {
    public static final C959570ay8 LIZ;

    static {
        Object objCreateFailure;
        LayerMaskCoverConfig layerMaskCoverConfig = new LayerMaskCoverConfig(new LayerMaskCoverSize(3, 4), new LayerMaskCoverSize(4, 3));
        try {
            LayerMaskCoverConfig layerMaskCoverConfig2 = (LayerMaskCoverConfig) ABManager.getInstance().getValueSafely(true, "layerMask_cover_config", 31744, LayerMaskCoverConfig.class, layerMaskCoverConfig);
            if (layerMaskCoverConfig2 != null) {
                layerMaskCoverConfig = layerMaskCoverConfig2;
            }
            LayerMaskCoverSize minSize = layerMaskCoverConfig.getMinSize();
            if (minSize == null) {
                minSize = new LayerMaskCoverSize(1, 1);
            }
            LayerMaskCoverSize maxSize = layerMaskCoverConfig.getMaxSize();
            if (maxSize == null) {
                maxSize = new LayerMaskCoverSize(1, 1);
            }
            objCreateFailure = new C959570ay8((minSize.getWidth() * 1.0f) / minSize.getHeight(), (maxSize.getWidth() * 1.0f) / maxSize.getHeight());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.des6.ex.LayerMaskFeedCoverAB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C959570ay8 c959570ay8 = new C959570ay8(0);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = c959570ay8;
        }
        LIZ = (C959570ay8) objCreateFailure;
    }
}
