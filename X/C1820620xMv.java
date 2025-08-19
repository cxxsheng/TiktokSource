package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820620xMv {

    @SerializedName("is_open")
    public boolean LIZ;

    @SerializedName("debug_info")
    public boolean LIZIZ;

    @SerializedName("caller_time_out")
    public long LIZJ;

    @SerializedName("callee_time_out")
    public long LIZLLL;

    @SerializedName("voip_default_preview_screen")
    public int LJ;

    @SerializedName("feature")
    public C965090b72 LJFF;

    @SerializedName("group_voip_member_limit")
    public int LJI;

    @SerializedName("group_voip_is_open")
    public boolean LJII;

    @SerializedName("group_voip_prejoin_room")
    public boolean LJIIIIZZ;

    @SerializedName("after_join_time_out")
    public long LJIIIZ;

    @SerializedName("voip_call_polling_room_interval")
    public long LJIIJ;

    @SerializedName("voip_call_polling_pull_switch")
    public boolean LJIIJJI;

    @SerializedName("show_network_bad_remind")
    public boolean LJIIL;

    @SerializedName("enable_livecore_modularization")
    public boolean LJIILIIL;

    @SerializedName("voip_call_guide_config")
    public String LJIILJJIL;

    @SerializedName("ignore_relationship_check")
    public List<String> LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1820620xMv)) {
            return false;
        }
        C1820620xMv c1820620xMv = (C1820620xMv) obj;
        return this.LIZ == c1820620xMv.LIZ && this.LIZIZ == c1820620xMv.LIZIZ && this.LIZJ == c1820620xMv.LIZJ && this.LIZLLL == c1820620xMv.LIZLLL && this.LJ == c1820620xMv.LJ && Intrinsics.areEqual(this.LJFF, c1820620xMv.LJFF) && this.LJI == c1820620xMv.LJI && this.LJII == c1820620xMv.LJII && this.LJIIIIZZ == c1820620xMv.LJIIIIZZ && this.LJIIIZ == c1820620xMv.LJIIIZ && this.LJIIJ == c1820620xMv.LJIIJ && this.LJIIJJI == c1820620xMv.LJIIJJI && this.LJIIL == c1820620xMv.LJIIL && this.LJIILIIL == c1820620xMv.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c1820620xMv.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1820620xMv.LJIILL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        int i2 = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        int i3 = (((i + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i4 = (((i3 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJ) * 31;
        C965090b72 c965090b72 = this.LJFF;
        int iHashCode = (((((i4 + (c965090b72 == null ? 0 : c965090b72.hashCode())) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        int i5 = this.LJIIIIZZ ? 1231 : 1237;
        long j3 = this.LJIIIZ;
        int i6 = (((iHashCode + i5) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJIIJ;
        int i7 = (((((((i6 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31;
        String str = this.LJIILJJIL;
        return ((i7 + (str != null ? str.hashCode() : 0)) * 31) + this.LJIILL.hashCode();
    }

    public final String toString() {
        return "VOIPConfig(isOpen=" + this.LIZ + ", debugInfo=" + this.LIZIZ + ", callerTimeOut=" + this.LIZJ + ", calleeTimeOut=" + this.LIZLLL + ", previewStyle=" + this.LJ + ", feature=" + this.LJFF + ", groupMemberLimit=" + this.LJI + ", enableGroupVoip=" + this.LJII + ", enablePreJoinRoom=" + this.LJIIIIZZ + ", afterJoinTimeOut=" + this.LJIIIZ + ", syncInterval=" + this.LJIIJ + ", voipCallPollingPullSwitch=" + this.LJIIJJI + ", shouldShowNetworkBadRemind=" + this.LJIIL + ", enableModularization=" + this.LJIILIIL + ", chatCallBubbleTips=" + this.LJIILJJIL + ", ignoreRelationshipCheckUidList=" + this.LJIILL + ')';
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final boolean LIZLLL() {
        return this.LJIILIIL;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final List<String> LJFF() {
        return this.LJIILL;
    }

    public final boolean LJI() {
        return this.LJIIL;
    }

    public final boolean LJII() {
        return this.LJIIJJI;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZ;
    }

    public C1820620xMv() {
        this(true, false, 60000L, 70000L, 0, new C965090b72(0L, "对方版本不支持"), 100, true, false, 30000L, ImSdkSlowDbOpCostLimitSettings.DEFAULT, true, false, true, null, CollectionsKt__CollectionsKt.arrayListOf("55456703574", "1997182693814364"));
    }

    public C1820620xMv(boolean z, boolean z2, long j, long j2, int i, C965090b72 c965090b72, int i2, boolean z3, boolean z4, long j3, long j4, boolean z5, boolean z6, boolean z7, String str, List<String> ignoreRelationshipCheckUidList) {
        Intrinsics.checkNotNullParameter(ignoreRelationshipCheckUidList, "ignoreRelationshipCheckUidList");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = i;
        this.LJFF = c965090b72;
        this.LJI = i2;
        this.LJII = z3;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = j3;
        this.LJIIJ = j4;
        this.LJIIJJI = z5;
        this.LJIIL = z6;
        this.LJIILIIL = z7;
        this.LJIILJJIL = str;
        this.LJIILL = ignoreRelationshipCheckUidList;
    }
}
