package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pv6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534290pv6 implements InterfaceC2160508Rs {
    public static final C1534290pv6 LIZ = new C1534290pv6();

    @Override // X.InterfaceC2160508Rs
    public final Object LIZ(Class originClass, Object obj, String settingsKey) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(settingsKey, "settingsKey");
        Intrinsics.checkNotNullParameter(originClass, "originClass");
        if (Intrinsics.areEqual(originClass, PoiSetting.class)) {
            PoiSetting poiSettingLIZ = C16KL.LIZ();
            if (poiSettingLIZ == null) {
                poiSettingLIZ = C16IF.LIZ;
            }
            if (poiSettingLIZ == null) {
                return null;
            }
            return poiSettingLIZ;
        }
        if (Intrinsics.areEqual(originClass, C16PI.class)) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            String[] strArr = C16PJ.LIZ;
            Object valueSafely = settingsManager.getValueSafely("poi_trade_setting", C16PI.class, null);
            if (valueSafely != null) {
                return valueSafely;
            }
            return obj;
        }
        try {
            Object objLIZ = C02AN.LIZ(originClass, settingsKey);
            if (objLIZ != null) {
                return objLIZ;
            }
            return obj;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.set1.lif18", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("LifeSettingsService", "LifeSettingsService", th);
            Object valueSafely2 = SettingsManager.getInstance().getValueSafely(settingsKey, originClass, obj);
            if (valueSafely2 == null) {
                return obj;
            }
            if (!originClass.isInstance(valueSafely2)) {
                try {
                    objCreateFailure = C02A8.LIZIZ().fromJson(C02A8.LIZIZ().toJson(valueSafely2), originClass);
                    if (objCreateFailure == null) {
                        objCreateFailure = obj;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.lo.hos.set1.lif18", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                    return objCreateFailure;
                }
                return obj;
            }
            return valueSafely2;
        }
    }
}
