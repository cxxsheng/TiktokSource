package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.update.ab.UpdateDotFrequencyExp;
import com.ss.android.ugc.aweme.update.storage.UpdateApkInfoManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.102R, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C102R {
    public static final C102R LIZ = new C102R();

    public static boolean LIZ(AbstractC192212101n redDotModel) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(redDotModel, "redDotModel");
        C192207101i c192207101iLIZ = UpdateDotFrequencyExp.LIZ(redDotModel);
        if (c192207101iLIZ != null) {
            int iLIZIZ = c192207101iLIZ.LIZIZ();
            UpdateApkInfoManager.LIZ.getClass();
            C19765312Eu c19765312EuLIZIZ = UpdateApkInfoManager.LIZIZ();
            if (c19765312EuLIZIZ == null) {
                ALog.d("UpdateRedDotInfoManager", "NewVersion: updateInfo null");
            } else {
                long jLongValue = ((Number) UpdateApkInfoManager.LJ.getValue()).longValue();
                Integer numLJIIIIZZ = c19765312EuLIZIZ.LJIIIIZZ();
                if (numLJIIIIZZ != null) {
                    iIntValue = numLJIIIIZZ.intValue();
                } else {
                    iIntValue = 0;
                }
                long j = iIntValue;
                if (j <= jLongValue) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("NewVersion error，currentVersion: ");
                    sb.append(jLongValue);
                    sb.append(" targetVersion: ");
                    sb.append(iIntValue);
                    ALog.d("UpdateRedDotInfoManager", StringBuilderCache.release(sb));
                } else {
                    long j2 = j - jLongValue;
                    if (j2 < iLIZIZ * 100000) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("NewVersion error，currentVersion: ");
                        sb2.append(jLongValue);
                        sb2.append(" targetVersion: ");
                        sb2.append(iIntValue);
                        sb2.append(" gapVersion ");
                        sb2.append(j2);
                        ALog.d("UpdateRedDotInfoManager", StringBuilderCache.release(sb2));
                    } else {
                        String id = redDotModel.LIZ;
                        C192206101h c192206101hLIZ = c192207101iLIZ.LIZ();
                        if (c192206101hLIZ != null) {
                            Intrinsics.checkNotNullParameter(id, "id");
                            Keva keva = UpdateApkInfoManager.LIZIZ;
                            int i = keva.getInt(UpdateApkInfoManager.LIZ(id), 0);
                            if (i >= c192206101hLIZ.LIZ()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("show_time_");
                                sb3.append(id);
                                long j3 = keva.getLong(StringBuilderCache.release(sb3), 0L);
                                TimeManager timeManager = TimeManager.INSTANCE;
                                timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                                long currentTime = timeManager.getCurrentTime();
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("id ");
                                sb4.append(id);
                                sb4.append(". showNum ");
                                sb4.append(i);
                                sb4.append(" limitCount ");
                                sb4.append(c192206101hLIZ.LIZ());
                                sb4.append(" lastShowTime ");
                                sb4.append(j3);
                                sb4.append(" currentTime ");
                                sb4.append(currentTime);
                                sb4.append(" exitTime ");
                                sb4.append(c192206101hLIZ.LIZIZ());
                                ALog.d("UpdateRedDotInfoManager", StringBuilderCache.release(sb4));
                                if (currentTime - j3 < c192206101hLIZ.LIZIZ() * 1000) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("id ");
            sb5.append(redDotModel.LIZ);
            sb5.append(" version not out.");
            ALog.d("UpdateRedDotInfoManager", StringBuilderCache.release(sb5));
            return false;
        }
        AbstractC192212101n abstractC192212101n = redDotModel.LIZIZ;
        if (abstractC192212101n != null) {
            boolean zLIZ = LIZ(abstractC192212101n);
            if (!zLIZ) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("id ");
                sb6.append(redDotModel.LIZ);
                sb6.append(". dependId ");
                sb6.append(abstractC192212101n.LIZ);
                sb6.append(" can't show.");
                ALog.d("UpdateRedDotInfoManager", StringBuilderCache.release(sb6));
            }
            return zLIZ;
        }
        return true;
    }
}
