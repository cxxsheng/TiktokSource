package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04tf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1284804tf {

    @SerializedName("popup_name")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("options")
    public final List<C1284704te> LIZJ;

    @SerializedName("button_text")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1284804tf)) {
            return false;
        }
        C1284804tf c1284804tf = (C1284804tf) obj;
        return Intrinsics.areEqual(this.LIZ, c1284804tf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1284804tf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1284804tf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1284804tf.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C1284704te> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClosePendantPopupConfig(popupName=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", optionsList=");
        sb.append(this.LIZJ);
        sb.append(", btnText=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final List<C1284704te> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1284804tf() {
        this(null, null, null, null);
    }

    public C1284804tf(String str, String str2, List<C1284704te> list, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = str3;
    }
}
