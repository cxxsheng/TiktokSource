package X;

import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.smartslice.InfiniNetworkSmartSliceController;
import com.ss.android.ugc.aweme.smartslice.NetworkSmartSliceConfiguration;
import com.ss.android.ugc.aweme.smartslice.SmartSliceModel;
import com.ss.android.ugc.aweme.smartslice.UploadCachedLog;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ta3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753320Ta3 {
    @JvmStatic
    public static List LIZ(CreationData creationData) {
        String str;
        UploadSettingConfig uploadSettingConfig;
        float f;
        Float value;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        InfiniNetworkSmartSliceController.LIZ.getValue().getClass();
        SmartService smartService = (SmartService) NetworkSmartSliceConfiguration.LIZ.getValue();
        if (smartService == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        boolean zEnable = smartService.enable();
        boolean zLIZ = NetworkSmartSliceConfiguration.LIZ();
        if (zEnable && zLIZ) {
            SmartSliceModel smartSliceModelLIZIZ = NetworkSmartSliceConfiguration.LIZIZ();
            if (smartSliceModelLIZIZ == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("country", "CN");
            if (creationData.getEditContextModel().getOrigin() == 1) {
                str = "shoot";
            } else {
                str = "upload";
            }
            linkedHashMap.put("content_source", str);
            float fFloatValue = 0.0f;
            linkedHashMap.put("is_multi_video", Float.valueOf(0.0f));
            linkedHashMap.put("os_api", Integer.valueOf(Build.VERSION.SDK_INT));
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLIZ = UploadCachedLog.LIZ();
            long j = -1;
            if (jLIZ != -1) {
                j = (jCurrentTimeMillis - jLIZ) / 1000;
            }
            linkedHashMap.put("last_time_diff", Long.valueOf(j));
            C2317371Fga.LJIILLIIL.getClass();
            linkedHashMap.put("internet_speed", Integer.valueOf(C20049013Px.LIZLLL()));
            linkedHashMap.put("upload_probe_speed", Float.valueOf(creationData.getPublishMobData().getUploadSpeedInfo().getSpeed()));
            linkedHashMap.put("last_upload_speed", Long.valueOf(UploadCachedLog.LIZIZ(-1024L) / 1024));
            UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), C1382910lyw.LIZ(), UploadAuthKeyConfig.class);
            if (uploadAuthKeyConfig != null) {
                uploadSettingConfig = uploadAuthKeyConfig.b;
            } else {
                uploadSettingConfig = null;
            }
            float f2 = -1.0f;
            if (uploadSettingConfig != null) {
                f = uploadSettingConfig.e;
            } else {
                f = -1.0f;
            }
            linkedHashMap.put("hw_encode_score", Float.valueOf(f));
            if (uploadSettingConfig != null) {
                f2 = uploadSettingConfig.d;
            }
            linkedHashMap.put("sw_encode_score", Float.valueOf(f2));
            C1295020jhB.LIZIZ(linkedHashMap);
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("input params: ");
            sb.append(linkedHashMap);
            C1G59.LJIILJJIL(c0ghi, "UploadSmartSlice", StringBuilderCache.release(sb));
            SmartInputData smartInputData = new SmartInputData(0, 1, null);
            smartInputData.LIZLLL().putAll(linkedHashMap);
            SmartOutputData smartOutputDataRunSync = smartService.runSync(smartInputData);
            if (smartOutputDataRunSync != null && (value = smartOutputDataRunSync.getValue()) != null) {
                fFloatValue = value.floatValue();
            }
            int i = (int) fFloatValue;
            int validTimesBaseNumber = smartSliceModelLIZIZ.getValidTimesBaseNumber();
            int validMinSliceSize = smartSliceModelLIZIZ.getValidMinSliceSize();
            int validMaxSliceSize = smartSliceModelLIZIZ.getValidMaxSliceSize();
            int i2 = i % validTimesBaseNumber;
            if (i2 != 0) {
                if (smartSliceModelLIZIZ.getNearestUpper()) {
                    i += validTimesBaseNumber;
                }
                i -= i2;
            }
            int iMax = Math.max(validMinSliceSize, Math.min(validMaxSliceSize, i));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("adjust slice size, ml output slice size = ");
            sb2.append(fFloatValue);
            sb2.append(", adjust to = ");
            sb2.append(iMax);
            C1G59.LJIILJJIL(c0ghi, "UploadSmartSlice", StringBuilderCache.release(sb2));
            return CollectionsKt__CollectionsJVMKt.listOf(new C753410TaC(iMax));
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
