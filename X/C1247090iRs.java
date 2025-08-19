package X;

import androidx.collection.RenamedArrayMap;
import com.bytedance.helios.api.consumer.BPEAInfo;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247090iRs {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final boolean LJIJ;
    public final boolean LJIJI;
    public final String LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public final String LJJ;
    public final String LJJI;
    public final String LJJIFFI;
    public final String LJJII;
    public final long LJJIII;
    public final long LJJIIJ;
    public final String LJJIIJZLJL;
    public final String LJJIIZ;
    public final boolean LJJIIZI;
    public final String LJJIJ;
    public final String LJJIJIIJI;
    public final String LJJIJIIJIL;
    public final int LJJIJIL;
    public final String LJJIJL;
    public final C1247150iRy LJJIJLIJ;
    public final String LJJIL;
    public final String LJJIZ;
    public final String LJJJ;
    public final BPEAInfo LJJJI;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, Boolean.valueOf(this.LJIJ), Boolean.valueOf(this.LJIJI), this.LJIJJ, this.LJIJJLI, this.LJIL, this.LJJ, this.LJJI, this.LJJIFFI, this.LJJII, Long.valueOf(this.LJJIII), Long.valueOf(this.LJJIIJ), this.LJJIIJZLJL, this.LJJIIZ, Boolean.valueOf(this.LJJIIZI), this.LJJIJ, this.LJJIJIIJI, this.LJJIJIIJIL, Integer.valueOf(this.LJJIJIL), this.LJJIJL, this.LJJIJLIJ, this.LJJIL, this.LJJIZ, this.LJJJ, this.LJJJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1247090iRs) {
            return CheckNpe.checkEqual(((C1247090iRs) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MonitorLog:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final RenamedArrayMap LIZIZ() {
        String str;
        String str2;
        Long lValueOf;
        Long lValueOf2;
        String str3;
        String str4;
        String str5;
        String str6;
        String certToken;
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        renamedArrayMap.put("EventSource", this.LIZ);
        renamedArrayMap.put("EventId", this.LIZIZ);
        renamedArrayMap.put("EventType", this.LIZJ);
        renamedArrayMap.put("EventName", this.LIZLLL);
        renamedArrayMap.put("EventSubType", this.LJ);
        renamedArrayMap.put("EventCurrentPage", this.LJFF);
        renamedArrayMap.put("EventTriggerScene", this.LJI);
        renamedArrayMap.put("EventStartedReflectionStatus", String.valueOf(this.LJIJ));
        renamedArrayMap.put("EventRuleNames", this.LJIILLIIL);
        renamedArrayMap.put("EventALogIsUpload", this.LJIIL);
        renamedArrayMap.put("EventFrequencyNames", this.LJIJJ);
        renamedArrayMap.put("EventFrequencyApiCallCount", this.LJIJJLI);
        renamedArrayMap.put("EventWarningTypes", this.LJIL);
        renamedArrayMap.put("EventUserRegion", this.LJJ);
        renamedArrayMap.put("EventBizUserRegion", this.LJJI);
        renamedArrayMap.put("EventAnchorReportCount", this.LJIILIIL);
        if (this.LJJIIZI || Intrinsics.areEqual(this.LIZIZ, String.valueOf(102600)) || Intrinsics.areEqual(this.LIZIZ, String.valueOf(102601)) || Intrinsics.areEqual(this.LIZIZ, String.valueOf(100003)) || Intrinsics.areEqual(this.LIZIZ, String.valueOf(100012))) {
            renamedArrayMap.put("EventStartedExtraInfo", this.LJIIJ);
        }
        renamedArrayMap.put("isSystemApiTimeOut", this.LJJIIZ);
        renamedArrayMap.put("CrpCallingType", this.LJJIJ);
        renamedArrayMap.put("permissionType", this.LJJIJIIJIL);
        int i = this.LJJIJIL;
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    str = "UNKNOWN";
                } else {
                    str = "GRANTED";
                }
            } else {
                str = "DENIED";
            }
        } else {
            str = "DENIED_APP_OP";
        }
        renamedArrayMap.put("permissionResult", str);
        renamedArrayMap.put("monitorScene", this.LJJIJL);
        C1247150iRy c1247150iRy = this.LJJIJLIJ;
        String entryToken = null;
        if (c1247150iRy != null) {
            str2 = c1247150iRy.LIZ;
        } else {
            str2 = null;
        }
        renamedArrayMap.put("customAnchorCaseId", String.valueOf(str2));
        C1247150iRy c1247150iRy2 = this.LJJIJLIJ;
        if (c1247150iRy2 != null) {
            lValueOf = Long.valueOf(c1247150iRy2.LJFF);
        } else {
            lValueOf = null;
        }
        renamedArrayMap.put("customAnchorStartTime", String.valueOf(lValueOf));
        C1247150iRy c1247150iRy3 = this.LJJIJLIJ;
        if (c1247150iRy3 != null) {
            lValueOf2 = Long.valueOf(c1247150iRy3.LJI);
        } else {
            lValueOf2 = null;
        }
        renamedArrayMap.put("customAnchorStopTime", String.valueOf(lValueOf2));
        C1247150iRy c1247150iRy4 = this.LJJIJLIJ;
        if (c1247150iRy4 != null) {
            str3 = c1247150iRy4.LIZLLL;
        } else {
            str3 = null;
        }
        renamedArrayMap.put("customAnchorStartDesc", String.valueOf(str3));
        C1247150iRy c1247150iRy5 = this.LJJIJLIJ;
        if (c1247150iRy5 != null) {
            str4 = c1247150iRy5.LJ;
        } else {
            str4 = null;
        }
        renamedArrayMap.put("customAnchorStopDesc", String.valueOf(str4));
        C1247150iRy c1247150iRy6 = this.LJJIJLIJ;
        if (c1247150iRy6 != null) {
            str5 = c1247150iRy6.LIZIZ;
        } else {
            str5 = null;
        }
        renamedArrayMap.put("customAnchorStartTopPage", String.valueOf(str5));
        C1247150iRy c1247150iRy7 = this.LJJIJLIJ;
        if (c1247150iRy7 != null) {
            str6 = c1247150iRy7.LIZJ;
        } else {
            str6 = null;
        }
        renamedArrayMap.put("customAnchorStopTopPage", String.valueOf(str6));
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        renamedArrayMap.put("SettingsVersion", heliosEnvImpl.LJIIL.LJJIIJ());
        renamedArrayMap.put("dataTypes", this.LJJIL);
        renamedArrayMap.put("needFuse", this.LJJIZ);
        renamedArrayMap.put("apiId", this.LJJJ);
        BPEAInfo bPEAInfo = this.LJJJI;
        if (bPEAInfo != null) {
            certToken = bPEAInfo.getCertToken();
        } else {
            certToken = null;
        }
        renamedArrayMap.put("certToken", certToken);
        BPEAInfo bPEAInfo2 = this.LJJJI;
        if (bPEAInfo2 != null) {
            entryToken = bPEAInfo2.getEntryToken();
        }
        renamedArrayMap.put("entryToken", entryToken);
        return renamedArrayMap;
    }

    public final RenamedArrayMap LIZ() {
        String str;
        String str2;
        Long lValueOf;
        Long lValueOf2;
        String str3;
        String str4;
        String str5;
        String str6;
        String certToken;
        Map<String, Object> extra;
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        renamedArrayMap.put("EventSource", this.LIZ);
        renamedArrayMap.put("EventId", this.LIZIZ);
        renamedArrayMap.put("EventType", this.LIZJ);
        renamedArrayMap.put("EventName", this.LIZLLL);
        renamedArrayMap.put("EventSubType", this.LJ);
        renamedArrayMap.put("EventCurrentPage", this.LJFF);
        renamedArrayMap.put("EventTriggerScene", this.LJI);
        renamedArrayMap.put("EventPageStack", this.LJII);
        renamedArrayMap.put("EventStartedTime", this.LJIIIIZZ);
        renamedArrayMap.put("EventReportTime", this.LJIIIZ);
        renamedArrayMap.put("EventStartedExtraInfo", this.LJIIJ);
        renamedArrayMap.put("EventStartedReflectionStatus", String.valueOf(this.LJIJ));
        renamedArrayMap.put("EventAnchorReportCount", this.LJIILIIL);
        renamedArrayMap.put("EventTotalAnchorTimeDelay", this.LJIILJJIL);
        renamedArrayMap.put("EventALogIsUpload", this.LJIIL);
        renamedArrayMap.put("EventRuleNames", this.LJIILLIIL);
        renamedArrayMap.put("EventFrequencyNames", this.LJIJJ);
        renamedArrayMap.put("EventFrequencyApiCallCount", this.LJIJJLI);
        renamedArrayMap.put("EventWarningTypes", this.LJIL);
        renamedArrayMap.put("EventUserRegion", this.LJJ);
        renamedArrayMap.put("RegionSource", this.LJJIFFI);
        renamedArrayMap.put("EventBizUserRegion", this.LJJI);
        renamedArrayMap.put("SDKVersion", this.LJJIIJZLJL);
        renamedArrayMap.put("CallCloseTime", String.valueOf(this.LJJIII));
        renamedArrayMap.put("CloseCostTime", String.valueOf(this.LJJIIJ));
        renamedArrayMap.put("isSystemApiTimeOut", this.LJJIIZ);
        renamedArrayMap.put("CrpCallingType", this.LJJIJ);
        renamedArrayMap.put("CrpCallingEvents", this.LJJIJIIJI);
        renamedArrayMap.put("permissionType", this.LJJIJIIJIL);
        int i = this.LJJIJIL;
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    str = "UNKNOWN";
                } else {
                    str = "GRANTED";
                }
            } else {
                str = "DENIED";
            }
        } else {
            str = "DENIED_APP_OP";
        }
        renamedArrayMap.put("permissionResult", str);
        renamedArrayMap.put("monitorScene", this.LJJIJL);
        C1247150iRy c1247150iRy = this.LJJIJLIJ;
        String entryToken = null;
        if (c1247150iRy != null) {
            str2 = c1247150iRy.LIZ;
        } else {
            str2 = null;
        }
        renamedArrayMap.put("customAnchorCaseId", String.valueOf(str2));
        C1247150iRy c1247150iRy2 = this.LJJIJLIJ;
        if (c1247150iRy2 != null) {
            lValueOf = Long.valueOf(c1247150iRy2.LJFF);
        } else {
            lValueOf = null;
        }
        renamedArrayMap.put("customAnchorStartTime", String.valueOf(lValueOf));
        C1247150iRy c1247150iRy3 = this.LJJIJLIJ;
        if (c1247150iRy3 != null) {
            lValueOf2 = Long.valueOf(c1247150iRy3.LJI);
        } else {
            lValueOf2 = null;
        }
        renamedArrayMap.put("customAnchorStopTime", String.valueOf(lValueOf2));
        C1247150iRy c1247150iRy4 = this.LJJIJLIJ;
        if (c1247150iRy4 != null) {
            str3 = c1247150iRy4.LIZLLL;
        } else {
            str3 = null;
        }
        renamedArrayMap.put("customAnchorStartDesc", String.valueOf(str3));
        C1247150iRy c1247150iRy5 = this.LJJIJLIJ;
        if (c1247150iRy5 != null) {
            str4 = c1247150iRy5.LJ;
        } else {
            str4 = null;
        }
        renamedArrayMap.put("customAnchorStopDesc", String.valueOf(str4));
        C1247150iRy c1247150iRy6 = this.LJJIJLIJ;
        if (c1247150iRy6 != null) {
            str5 = c1247150iRy6.LIZIZ;
        } else {
            str5 = null;
        }
        renamedArrayMap.put("customAnchorStartTopPage", String.valueOf(str5));
        C1247150iRy c1247150iRy7 = this.LJJIJLIJ;
        if (c1247150iRy7 != null) {
            str6 = c1247150iRy7.LIZJ;
        } else {
            str6 = null;
        }
        renamedArrayMap.put("customAnchorStopTopPage", String.valueOf(str6));
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        renamedArrayMap.put("SettingsVersion", heliosEnvImpl.LJIIL.LJJIIJ());
        renamedArrayMap.put("dataTypes", this.LJJIL);
        renamedArrayMap.put("needFuse", this.LJJIZ);
        renamedArrayMap.put("apiId", this.LJJJ);
        BPEAInfo bPEAInfo = this.LJJJI;
        if (bPEAInfo != null) {
            certToken = bPEAInfo.getCertToken();
        } else {
            certToken = null;
        }
        renamedArrayMap.put("certToken", certToken);
        BPEAInfo bPEAInfo2 = this.LJJJI;
        if (bPEAInfo2 != null) {
            entryToken = bPEAInfo2.getEntryToken();
        }
        renamedArrayMap.put("entryToken", entryToken);
        BPEAInfo bPEAInfo3 = this.LJJJI;
        if (bPEAInfo3 != null && (extra = bPEAInfo3.getExtra()) != null) {
            for (Map.Entry<String, Object> entry : extra.entrySet()) {
                if (entry.getValue() instanceof String) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        renamedArrayMap.put(key, value);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                    }
                }
            }
        }
        return renamedArrayMap;
    }

    public C1247090iRs(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, boolean z, boolean z2, String str17, String str18, String str19, String str20, String str21, String str22, long j, long j2, String str23, boolean z3, String str24, String str25, String str26, int i, String str27, C1247150iRy c1247150iRy, String str28, String str29, String str30, BPEAInfo bPEAInfo, int i2, int i3) {
        String str31;
        String str32;
        String str33;
        String str34;
        String str35 = str9;
        String str36 = str8;
        String str37 = str4;
        String str38 = str7;
        String str39 = str2;
        String str40 = str6;
        BPEAInfo bPEAInfo2 = bPEAInfo;
        String str41 = str29;
        String str42 = str28;
        C1247150iRy c1247150iRy2 = c1247150iRy;
        String str43 = str27;
        String str44 = str25;
        String str45 = str24;
        long j3 = j2;
        boolean z4 = z3;
        String str46 = str23;
        long j4 = j;
        String str47 = str22;
        String str48 = str21;
        String str49 = str20;
        String str50 = str18;
        String str51 = str17;
        boolean z5 = z2;
        boolean z6 = z;
        String str52 = str15;
        String str53 = str14;
        String str54 = str13;
        String str55 = str12;
        int i4 = i;
        String str56 = str11;
        String str57 = str19;
        String str58 = str26;
        String str59 = str10;
        String str60 = (i2 & 1) != 0 ? "" : str;
        str39 = (i2 & 2) != 0 ? "" : str39;
        str37 = (i2 & 8) != 0 ? "" : str37;
        str40 = (i2 & 32) != 0 ? "" : str40;
        str38 = (i2 & 64) != 0 ? "" : str38;
        str36 = (i2 & 128) != 0 ? "" : str36;
        str35 = (i2 & 256) != 0 ? "" : str35;
        str59 = (i2 & 512) != 0 ? "" : str59;
        str56 = (i2 & 1024) != 0 ? "" : str56;
        if ((i2 & 2048) != 0) {
            str31 = "";
        } else {
            str31 = null;
        }
        str55 = (i2 & 4096) != 0 ? "" : str55;
        str54 = (i2 & 8192) != 0 ? "" : str54;
        if ((i2 & 16384) != 0) {
            str32 = "";
        } else {
            str32 = null;
        }
        str53 = (32768 & i2) != 0 ? "" : str53;
        str52 = (65536 & i2) != 0 ? "" : str52;
        z6 = (262144 & i2) != 0 ? false : z6;
        z5 = (524288 & i2) != 0 ? false : z5;
        str51 = (1048576 & i2) != 0 ? "" : str51;
        if ((2097152 & i2) != 0) {
            str33 = "";
        } else {
            str33 = null;
        }
        str50 = (4194304 & i2) != 0 ? "" : str50;
        str57 = (8388608 & i2) != 0 ? "" : str57;
        str49 = (16777216 & i2) != 0 ? "" : str49;
        str48 = (33554432 & i2) != 0 ? "" : str48;
        str47 = (67108864 & i2) != 0 ? "" : str47;
        j4 = (134217728 & i2) != 0 ? 0L : j4;
        j3 = (268435456 & i2) != 0 ? 0L : j3;
        if ((536870912 & i2) != 0) {
            str34 = "3.1.30";
        } else {
            str34 = null;
        }
        str46 = (1073741824 & i2) != 0 ? "" : str46;
        z4 = (i2 & Integer.MIN_VALUE) != 0 ? false : z4;
        str45 = (i3 & 1) != 0 ? "" : str45;
        str44 = (i3 & 2) != 0 ? "" : str44;
        str58 = (i3 & 4) != 0 ? "" : str58;
        i4 = (i3 & 8) != 0 ? -3 : i4;
        str43 = (i3 & 16) != 0 ? "" : str43;
        c1247150iRy2 = (i3 & 32) != 0 ? null : c1247150iRy2;
        str42 = (i3 & 64) != 0 ? "" : str42;
        str41 = (i3 & 128) != 0 ? "" : str41;
        String str61 = (i3 & 256) == 0 ? str30 : "";
        bPEAInfo2 = (i3 & 512) != 0 ? null : bPEAInfo2;
        this.LIZ = str60;
        this.LIZIZ = str39;
        this.LIZJ = str3;
        this.LIZLLL = str37;
        this.LJ = str5;
        this.LJFF = str40;
        this.LJI = str38;
        this.LJII = str36;
        this.LJIIIIZZ = str35;
        this.LJIIIZ = str59;
        this.LJIIJ = str56;
        this.LJIIJJI = str31;
        this.LJIIL = str55;
        this.LJIILIIL = str54;
        this.LJIILJJIL = str32;
        this.LJIILL = str53;
        this.LJIILLIIL = str52;
        this.LJIIZILJ = str16;
        this.LJIJ = z6;
        this.LJIJI = z5;
        this.LJIJJ = str51;
        this.LJIJJLI = str33;
        this.LJIL = str50;
        this.LJJ = str57;
        this.LJJI = str49;
        this.LJJIFFI = str48;
        this.LJJII = str47;
        this.LJJIII = j4;
        this.LJJIIJ = j3;
        this.LJJIIJZLJL = str34;
        this.LJJIIZ = str46;
        this.LJJIIZI = z4;
        this.LJJIJ = str45;
        this.LJJIJIIJI = str44;
        this.LJJIJIIJIL = str58;
        this.LJJIJIL = i4;
        this.LJJIJL = str43;
        this.LJJIJLIJ = c1247150iRy2;
        this.LJJIL = str42;
        this.LJJIZ = str41;
        this.LJJJ = str61;
        this.LJJJI = bPEAInfo2;
    }
}
