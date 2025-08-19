package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0bD0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968790bD0 {

    @SerializedName("schema")
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZIZ;

    @SerializedName("expire_at")
    public long LIZJ;

    @SerializedName("restriction_mode")
    public int LIZLLL;

    @SerializedName("allow_pages")
    public List<String> LJ;

    @SerializedName("block_pages")
    public List<String> LJFF;

    @SerializedName("is_android_feed_enabled")
    public boolean LJI;

    public final Object[] LJFF() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C968790bD0) {
            return CheckNpe.checkEqual(((C968790bD0) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RedirecttoModel:%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final List<String> LIZ() {
        return this.LJ;
    }

    public final List<String> LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LJI;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public C968790bD0() {
        this("", "", -1L, 0, new ArrayList(), new ArrayList(), false);
    }

    public C968790bD0(String str, String str2, long j, int i, List<String> list, List<String> list2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = i;
        this.LJ = list;
        this.LJFF = list2;
        this.LJI = z;
    }
}
