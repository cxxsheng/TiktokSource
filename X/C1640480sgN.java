package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0sgN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640480sgN {

    @SerializedName("enable")
    public int LIZ;

    @SerializedName("gift_delay")
    public long LIZIZ;

    @SerializedName("enable_immediate")
    public boolean LIZLLL;

    @SerializedName("asset_delay")
    public long LJ;

    @SerializedName("open_gift_cancel")
    public boolean LJII;

    @SerializedName("gift_short_delay")
    public long LIZJ = 2000;

    @SerializedName("launch_gift_enable")
    public boolean LJFF = true;

    @SerializedName("launch_asset_enable")
    public boolean LJI = true;

    public final long LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final long LJ() {
        return this.LIZIZ;
    }

    public final long LJFF() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final boolean LJII() {
        return this.LJFF;
    }

    public final boolean LJIIIIZZ() {
        return this.LJII;
    }

    public final void LIZ() {
        this.LIZ = 0;
        this.LIZIZ = 0L;
        this.LJ = 0L;
        this.LJFF = true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableStatus=");
        sb.append(this.LIZ);
        sb.append(", giftDelay=");
        sb.append(this.LIZIZ);
        sb.append(", assetDelay=");
        sb.append(this.LJ);
        sb.append(", launchDelayGiftLis=");
        sb.append(this.LJFF);
        sb.append(", launchDelayAssetList=");
        sb.append(this.LJI);
        sb.append(", openGiftCancelDelay=");
        sb.append(this.LJII);
        return StringBuilderCache.release(sb);
    }
}
