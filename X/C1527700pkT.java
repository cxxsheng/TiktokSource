package X;

import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.google.gson.Gson;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pkT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527700pkT {
    public static final C1527700pkT LIZ = new C1527700pkT();

    public static void LIZIZ(AnnieXLynxView lynxView, C1527710pkU c1527710pkU) {
        JavaOnlyMap props;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        if (c1527710pkU != null && !c1527710pkU.LJ) {
            LynxBaseUI lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector("annie-root");
            if (lynxBaseUIFindUIByIdSelector != null && (props = lynxBaseUIFindUIByIdSelector.getProps()) != null) {
                String metaDataStr = props.getString("meta-data");
                try {
                    Gson gson = C0N5Q.LIZ;
                    Intrinsics.checkNotNullExpressionValue(metaDataStr, "metaDataStr");
                    c1527710pkU.LIZLLL = (C1527720pkV) C0N5Q.LIZ(metaDataStr, C1527720pkV.class);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann1.sol3.car.air7", "set3", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("meta-data parse failed: metaDataStr: ");
                    sb.append(metaDataStr);
                    hybridLogger.e("AirSolution", StringBuilderCache.release(sb), null, null);
                }
                Result.m1865boximpl(objCreateFailure);
            }
            C1527720pkV c1527720pkV = c1527710pkU.LIZLLL;
            if (c1527720pkV != null) {
                C1518800pW7 c1518800pW7 = c1527710pkU.LIZIZ;
                c1518800pW7.getClass();
                c1518800pW7.LIZ = c1527720pkV.LIZJ();
                c1518800pW7.LIZIZ = c1527720pkV.LIZ();
                Map<String, Object> mapLIZIZ = c1527720pkV.LIZIZ();
                if (mapLIZIZ != null) {
                    c1518800pW7.LIZJ.LIZ.putAll(mapLIZIZ);
                }
                c1527710pkU.LJ = true;
            }
        }
    }

    public static C1527710pkU LIZ(LynxBDXBridge lynxBDXBridge, AnnieXLynxView lynxView, AnnieXLynxModel lynxViewModel) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(lynxBDXBridge, "lynxBDXBridge");
        Intrinsics.checkNotNullParameter(lynxViewModel, "lynxViewModel");
        try {
            String queryParameter = lynxViewModel.getOriginalUri().getQueryParameter("air_action_strategy");
            if (queryParameter == null || Integer.parseInt(queryParameter) != 1) {
                return null;
            }
            return new C1527710pkU(lynxView, lynxBDXBridge);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.sol3.car.air3", "gair1sol2", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("air_action_strategy is illegal. schema:");
                sb.append(lynxViewModel.getOriginalUri());
                hybridLogger.e("AirSolution", StringBuilderCache.release(sb), null, null);
            }
            return null;
        }
    }
}
