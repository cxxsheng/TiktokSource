package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.push.BaseJson;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.android.statistics.supporter.model.DataType;
import com.ss.android.message.util.ToolUtils;
import org.json.JSONException;

/* renamed from: X.0Hdf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449800Hdf extends BaseJson implements InterfaceC449890Hdo {
    public final Context a;

    public C449800Hdf(Context context) {
        this.a = context;
    }

    public final boolean LJJ(String str, String str2, String str3, DataType dataType, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, long j5) throws JSONException {
        boolean z4;
        boolean z5;
        long j6;
        boolean zLIZLLL = z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[updateData] dataType:");
        sb.append(dataType.name());
        sb.append(" processName:");
        sb.append(str2);
        sb.append(" processId:");
        sb.append(str);
        sb.append(" sessionId:");
        sb.append(str3);
        sb.append(" curIsAlive:");
        sb.append(z);
        sb.append(" messageIsBackground:");
        sb.append(z3);
        sb.append(" curIsBackground:");
        sb.append(zLIZLLL);
        sb.append(" networkTimeCost:");
        sb.append(j5);
        sb.append(" messageTimeStamp:");
        sb.append(j2);
        sb.append(" messageSendTimeStamp:");
        sb.append(j3);
        C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", StringBuilderCache.release(sb));
        long j7 = j - j2;
        long j8 = j - j3;
        if (!z) {
            C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", "[updateData] set aliveDuration=0 because  curIsAlive is false");
            j7 = 0;
        }
        if (j8 <= j5 + j4 + ((C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ()).LIZIZ.LJIILL && z) {
            z4 = false;
        } else {
            z4 = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[updateData] alreadyDozed:");
        sb2.append(z4);
        sb2.append(" aliveDuration:");
        sb2.append(j7);
        sb2.append(" loopDuration:");
        sb2.append(j8);
        sb2.append(" loopInterval:");
        sb2.append(j4);
        C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", StringBuilderCache.release(sb2));
        if (z4) {
            zLIZLLL = C0HBG.LIZLLL();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[updateData] alreadyDozed is true update curIsBackground to ");
            sb3.append(zLIZLLL);
            C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", StringBuilderCache.release(sb3));
        }
        C449760Hdb c449760HdbLIZ = ((C449740HdZ) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZ()).LIZ(zLIZLLL);
        C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", "-------[updateData] start handle aliveData-------");
        C449820Hdh c449820Hdh = new C449820Hdh(str, str2, dataType, c449760HdbLIZ);
        if (z3) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[updateData] add bgAliveDuration:");
            sb4.append(j7);
            C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", StringBuilderCache.release(sb4));
            c449820Hdh.e = j7;
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[updateData] add fgAliveDuration:");
            sb5.append(j7);
            C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", StringBuilderCache.release(sb5));
            c449820Hdh.d = j7;
        }
        if (!z4) {
            if (z3) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("[updateData] add bgActualAliveDuration:");
                sb6.append(j7);
                C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", StringBuilderCache.release(sb6));
                c449820Hdh.g = j7;
            } else {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("[updateData] add fgActualAliveDuration:");
                sb7.append(j7);
                C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", StringBuilderCache.release(sb7));
                c449820Hdh.f = j7;
            }
        } else {
            C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", "[updateData] alreadyDozed is true, so need't update actualAliveDuration");
        }
        ((C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ()).LJIIIIZZ(c449820Hdh);
        C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", "-------[updateData] start handle dozeData-------");
        if (z4) {
            C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", "[updateData] alreadyDozed is true, so find the valid dozeDuration,invoke finalizeDozeData");
            StringBuilder sb8 = StringBuilderCache.get();
            z5 = true;
            sb8.append("明确探测到");
            sb8.append(str3);
            sb8.append("被冻结了");
            C0HZA.LIZIZ("PushStatisticsQATag", StringBuilderCache.release(sb8));
            C449770Hdc c449770Hdc = (C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ();
            c449770Hdc.getClass();
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("un_doze_duration_");
            sb9.append(str3);
            String strRelease = StringBuilderCache.release(sb9);
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("[finalizeDozeData]dozeDataSpKey:");
            sb10.append(strRelease);
            C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", StringBuilderCache.release(sb10));
            String string = c449770Hdc.LIZJ.getString(strRelease, "");
            if (!TextUtils.isEmpty(string)) {
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("mark   ");
                sb11.append(strRelease);
                sb11.append(" as valid doze data,loopInterval:");
                sb11.append(j4);
                C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", StringBuilderCache.release(sb11));
                C449830Hdi c449830Hdi = new C449830Hdi(string);
                c449830Hdi.e = true;
                c449830Hdi.g = ((C449740HdZ) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZ()).LIZ(zLIZLLL);
                if (j4 == c449770Hdc.LJ() && c449830Hdi.c == DataType.PROCESS) {
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append("find valid doze duration:");
                    sb12.append(c449830Hdi.d);
                    C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", StringBuilderCache.release(sb12));
                    c449770Hdc.LJII(c449830Hdi.d);
                }
                String strLJIJJ = c449830Hdi.LJIJJ();
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append("将 ");
                sb13.append(strRelease);
                sb13.append("文件里的值由");
                sb13.append(string);
                sb13.append(" 更新为 ");
                sb13.append(strLJIJJ);
                C0HZA.LIZIZ("PushStatisticsQATag", StringBuilderCache.release(sb13));
                c449770Hdc.LIZJ.edit().putString(strRelease, strLJIJJ).apply();
            }
        } else {
            z5 = false;
            if (zLIZLLL) {
                C449830Hdi c449830Hdi2 = new C449830Hdi(str3, str2, dataType, c449760HdbLIZ);
                if (z3) {
                    C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", "[updateData] alreadyDozed is false and message is in backGround and cur is in backGround, add duration to sp");
                    c449830Hdi2.d = j7;
                } else {
                    StringBuilder sb14 = StringBuilderCache.get();
                    sb14.append("[updateData] alreadyDozed is false and message is in foreGround and cur is in backGround, init dozeDataModel for ");
                    sb14.append(str3);
                    C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", StringBuilderCache.release(sb14));
                    c449830Hdi2.d = 0L;
                }
                ((C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ()).LJIIIIZZ(c449830Hdi2);
            } else {
                C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", "[updateData] alreadyDozed is false and cur is in foreGround, so remove Doze data from sp");
                C449830Hdi c449830Hdi3 = new C449830Hdi(str3, str2, dataType, c449760HdbLIZ);
                if (z3 && ToolUtils.LJJIFFI(this.a)) {
                    String string2 = ((C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ()).LIZJ.getString(c449830Hdi3.LJIIJ(), "");
                    if (!TextUtils.isEmpty(string2)) {
                        j6 = new C449830Hdi(string2).d + c449830Hdi3.d;
                    } else {
                        j6 = c449830Hdi3.d;
                    }
                    StringBuilder sb15 = StringBuilderCache.get();
                    sb15.append("[updateData]notDozeDuration:");
                    sb15.append(j6);
                    C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", StringBuilderCache.release(sb15));
                    C449770Hdc c449770Hdc2 = (C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ();
                    long jLIZLLL = c449770Hdc2.LIZLLL();
                    StringBuilder sb16 = StringBuilderCache.get();
                    sb16.append("[onProcessNotDoze]notDozeDuration:");
                    sb16.append(j6);
                    sb16.append(" loopInterval: ");
                    sb16.append(j4);
                    sb16.append(" maxUndozeDuration:");
                    sb16.append(jLIZLLL);
                    C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", StringBuilderCache.release(sb16));
                    if (j6 > 0 && jLIZLLL > 0 && j4 == c449770Hdc2.LJ() && c449830Hdi3.c == DataType.PROCESS && j6 >= jLIZLLL) {
                        StringBuilder sb17 = StringBuilderCache.get();
                        sb17.append("[onProcessNotDoze]find valid doze duration from onProcessNotDoze:");
                        sb17.append(j6);
                        C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", StringBuilderCache.release(sb17));
                        c449770Hdc2.LJII(jLIZLLL);
                    }
                }
                C449770Hdc c449770Hdc3 = (C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ();
                c449770Hdc3.getClass();
                String strLJIIJ = c449830Hdi3.LJIIJ();
                StringBuilder sb18 = StringBuilderCache.get();
                sb18.append("remove  ");
                sb18.append(strLJIIJ);
                sb18.append(" from sp");
                C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", StringBuilderCache.release(sb18));
                c449770Hdc3.LIZJ.edit().remove(strLJIIJ).apply();
            }
        }
        C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", "-------[updateData] start handle killProcessData-------");
        if (dataType == DataType.PROCESS) {
            C449840Hdj c449840Hdj = new C449840Hdj(str, str2, dataType, c449760HdbLIZ);
            if (zLIZLLL) {
                if (z3) {
                    C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", "[updateData] message is in backGround and cur is in backGround, add duration to sp");
                    c449840Hdj.d = j7;
                    ((C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ()).LJIIIIZZ(c449840Hdj);
                } else {
                    C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", "[updateData]message is in foreGround and cur is in backGround, do nothing");
                    return z5;
                }
            } else {
                C0HZA.LIZIZ("PushStatisticsTag-->StatisticsDataServiceImpl", "[updateData]cur is in foreGround, so set ProcessKill duration to init status");
                ((C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ()).LJIIIIZZ(c449840Hdj);
                return z5;
            }
        }
        return z5;
    }
}
