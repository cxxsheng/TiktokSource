package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.device.BulletDeviceUtils;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.experiments.CubeSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0q4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540270q4k {
    public static boolean LIZ(CubeInternalSchemaModel cubeInternalSchemaModel) {
        Object objCreateFailure;
        boolean zBooleanValue;
        if (cubeInternalSchemaModel == null) {
            return false;
        }
        C1533980pub.LIZLLL().LJ();
        if (!C16R7.LIZ.LIZJ()) {
            return false;
        }
        boolean enableIpadAdapter = CubeSettings.LIZ().getEnableIpadAdapter();
        try {
            Boolean boolQueryBooleanParam = cubeInternalSchemaModel.queryBooleanParam("enable_pad_adapter", null);
            if (boolQueryBooleanParam != null) {
                zBooleanValue = boolQueryBooleanParam.booleanValue();
            } else {
                zBooleanValue = false;
            }
            objCreateFailure = Boolean.valueOf(zBooleanValue);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.cu.ut.cub5", "enaadapad", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enable_pad_adapter get error:");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
            objCreateFailure = Boolean.FALSE;
        }
        boolean zBooleanValue2 = ((Boolean) objCreateFailure).booleanValue();
        BulletLogger.INSTANCE.printLog("enableAdapterPad : enableIpadAdapter=" + enableIpadAdapter + ",schemeEnableIpadAdapter=" + zBooleanValue2 + ',', LogLevel.I, "");
        StringBuilder sb2 = new StringBuilder("========enableAdapterPad:");
        sb2.append(enableIpadAdapter);
        sb2.append(",schemeEnableIpadAdapter:");
        sb2.append(zBooleanValue2);
        C2333271GEw.LIZLLL(sb2.toString());
        if (!enableIpadAdapter || !zBooleanValue2) {
            return false;
        }
        return true;
    }

    public static Pair LIZIZ(Context context, CubeInternalSchemaModel cubeInternalSchemaModel) {
        Pair pairLJFF;
        Integer numValueOf;
        Double dQueryDoubleParam;
        Integer numValueOf2 = null;
        if (context != null) {
            BulletDeviceUtils.INSTANCE.getClass();
            pairLJFF = BulletDeviceUtils.LJFF(context);
        } else {
            pairLJFF = null;
        }
        double dDoubleValue = 0.47368421052631576d;
        if (cubeInternalSchemaModel != null && (dQueryDoubleParam = cubeInternalSchemaModel.queryDoubleParam("pad_ratio", Double.valueOf(0.47368421052631576d))) != null) {
            dDoubleValue = dQueryDoubleParam.doubleValue();
        }
        if (pairLJFF != null) {
            int iIntValue = ((Number) pairLJFF.getFirst()).intValue();
            int iIntValue2 = ((Number) pairLJFF.getSecond()).intValue();
            numValueOf = Integer.valueOf(iIntValue2);
            numValueOf2 = Integer.valueOf((int) (numValueOf.intValue() * dDoubleValue));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("========padRatio:");
            sb.append(dDoubleValue);
            sb.append(",padRatioWidth:");
            sb.append(numValueOf2);
            sb.append(",padRatioHeight:");
            sb.append(numValueOf);
            sb.append(",screenWidth:");
            sb.append(iIntValue);
            sb.append(",screenHeight:");
            sb.append(iIntValue2);
            C2333271GEw.LIZLLL(StringBuilderCache.release(sb));
        } else {
            numValueOf = null;
        }
        return new Pair(numValueOf2, numValueOf);
    }
}
