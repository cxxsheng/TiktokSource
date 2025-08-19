package X;

import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.IMultiPKModeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.172q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210077172q {
    public static final IBattleConfigSetting LIZ(IMultiPKModeInfo iMultiPKModeInfo) {
        Intrinsics.checkNotNullParameter(iMultiPKModeInfo, "<this>");
        try {
            String battleConfigSettingStr = iMultiPKModeInfo.getBattleConfigSettingStr();
            if (battleConfigSettingStr != null && battleConfigSettingStr.length() > 0) {
                return (IBattleConfigSetting) Json.getGson().fromJson(battleConfigSettingStr, TypesJVMKt.getJavaType(Reflection.typeOf(IBattleConfigSetting.class)));
            }
            Result.m1866constructorimpl(null);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.lin.mo.imu6", "gbat1conset", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static final String LIZIZ(IMultiPKModeInfo iMultiPKModeInfo) {
        long type;
        String strRelease;
        IBattleShellConfig shellConfig;
        Intrinsics.checkNotNullParameter(iMultiPKModeInfo, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiPKModeInfo{modeTab=");
        sb.append(iMultiPKModeInfo.getModeTab());
        sb.append(", shellType=");
        IBattleConfigSetting iBattleConfigSettingLIZ = LIZ(iMultiPKModeInfo);
        if (iBattleConfigSettingLIZ != null && (shellConfig = iBattleConfigSettingLIZ.getShellConfig()) != null) {
            type = shellConfig.getType();
        } else {
            type = 0;
        }
        sb.append(type);
        sb.append(", userIdToTeamId=");
        sb.append(iMultiPKModeInfo.getRevUserIdToTeamId());
        sb.append(", version=");
        sb.append(iMultiPKModeInfo.getVersion());
        if (iMultiPKModeInfo.getSwitchSource() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(", switchSource=");
            sb2.append(iMultiPKModeInfo.getSwitchSource());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
