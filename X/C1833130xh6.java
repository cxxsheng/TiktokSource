package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0xh6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833130xh6 {

    @SerializedName("group_num_left")
    public final Integer LIZ;

    @SerializedName("group_count_max_limit")
    public final Integer LIZIZ = 10;

    @SerializedName("default_audit_switch")
    public final Integer LIZJ;

    @SerializedName("default_live_auto_sync")
    public final Integer LIZLLL;

    @SerializedName("default_item_auto_sync")
    public final Integer LJ;

    @SerializedName("legal_url")
    public final String LJFF;

    @SerializedName("fans_group_icon")
    public final String LJI;

    @SerializedName("interest_group_icon")
    public final String LJII;

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateFansGroupInfo groupNumLeft: ");
        sb.append(this.LIZ);
        sb.append("defaultAuditSwitch: ");
        sb.append(this.LIZJ);
        sb.append("defaultLiveAutoSyncSwitch: ");
        sb.append(this.LIZLLL);
        sb.append("defaultItemAutoSyncSwitch ");
        sb.append(this.LJ);
        sb.append("legalUrl: ");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }
}
