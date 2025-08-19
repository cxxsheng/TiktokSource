package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.10Kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19269810Kf {

    @SerializedName("collection_type")
    public int LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("count")
    public long LIZJ;

    @SerializedName("last_update_time")
    public long LIZLLL;

    @SerializedName("is_ahead")
    public boolean LJ;

    public final int LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final void LJFF() {
        this.LIZJ = 1L;
    }

    public final CollectionType LIZLLL() {
        C19269910Kg c19269910Kg = CollectionType.Companion;
        int i = this.LIZ;
        c19269910Kg.getClass();
        return C19269910Kg.LIZIZ(i);
    }

    public C19269810Kf() {
        this(1, "", 0L, 0L, false);
    }

    public C19269810Kf(int i) {
        this(i, "", 0L, 0L, false);
    }

    public C19269810Kf(int i, String str) {
        this(i, str, 0L, 0L, false);
    }

    public C19269810Kf(int i, String str, long j) {
        this(i, str, j, 0L, false);
    }

    public C19269810Kf(int i, String str, long j, long j2) {
        this(i, str, j, j2, false);
    }

    public C19269810Kf(int i, String str, long j, long j2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = z;
    }
}
