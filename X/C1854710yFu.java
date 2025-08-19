package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yFu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854710yFu {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    @SerializedName("btn_desc")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1854710yFu)) {
            return false;
        }
        C1854710yFu c1854710yFu = (C1854710yFu) obj;
        return Intrinsics.areEqual(this.LIZ, c1854710yFu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1854710yFu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1854710yFu.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMIncentiveChatInviteRecallConfig(title=");
        sb.append(this.LIZ);
        sb.append(", desc=");
        sb.append(this.LIZIZ);
        sb.append(", btnDesc=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1854710yFu() {
        this(PlatformAbility.LIZIZ.getApplication().getApplicationContext().getString(R.string.__res_0x7f113bf2), PlatformAbility.LIZIZ.getApplication().getApplicationContext().getString(R.string.__res_0x7f1142ac), PlatformAbility.LIZIZ.getApplication().getApplicationContext().getString(R.string.__res_0x7f113bf1));
    }

    public C1854710yFu(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
