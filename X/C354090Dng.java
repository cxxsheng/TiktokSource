package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0Dng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C354090Dng {

    @SerializedName("yata_param")
    public final String LIZ;

    @SerializedName("uplink_time")
    public final Long LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C354130Dnk LIZJ;

    public C354090Dng() {
        this("", 0L, null);
    }

    public C354090Dng(String str, Long l, C354130Dnk c354130Dnk) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = c354130Dnk;
    }
}
