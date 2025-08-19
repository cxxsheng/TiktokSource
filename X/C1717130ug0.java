package X;

import android.content.Context;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.Range;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ug0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717130ug0 {

    @SerializedName("text")
    public String LIZ;

    @SerializedName("id")
    public String LIZIZ;

    @SerializedName("type")
    public int LIZJ;

    @SerializedName("range")
    public Range LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> LJ;

    @SerializedName("user_type")
    public int LJFF;

    public final void LJIIIIZZ() {
        this.LJFF = 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1717130ug0)) {
            return false;
        }
        C1717130ug0 c1717130ug0 = (C1717130ug0) obj;
        return Intrinsics.areEqual(this.LIZ, c1717130ug0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1717130ug0.LIZIZ) && this.LIZJ == c1717130ug0.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionDataSpan(text=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Range LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C1717130ug0() {
        this(null, null, 0);
    }

    public final boolean LJI() {
        if (this.LJFF == 1) {
            return true;
        }
        return false;
    }

    public final void LJII(Range range) {
        this.LIZLLL = range;
    }

    public static Object LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f2));
    }

    public C1717130ug0(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1717130ug0(String str, String str2, int i, Map<String, String> ext) {
        this(str, str2, i);
        Intrinsics.checkNotNullParameter(ext, "ext");
        this.LJ = ext;
    }
}
