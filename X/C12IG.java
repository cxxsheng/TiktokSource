package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogButtonConsumeStyle;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogStyle;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12IG, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12IG {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    @SerializedName("style")
    public final int LIZJ;

    @SerializedName("count_down")
    public final int LIZLLL;

    @SerializedName("consume_type")
    public final int LJ;
    public DynamicPopViewDialogStyle LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12IG)) {
            return false;
        }
        C12IG c12ig = (C12IG) obj;
        return Intrinsics.areEqual(this.LIZ, c12ig.LIZ) && Intrinsics.areEqual(this.LIZIZ, c12ig.LIZIZ) && this.LIZJ == c12ig.LIZJ && this.LIZLLL == c12ig.LIZLLL && this.LJ == c12ig.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeDynamicPopViewDialogButtonConfig(title=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", countDownDismissTime=");
        sb.append(this.LIZLLL);
        sb.append(", consumeType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C12IG() {
        this(null, null, 0, 0, DynamicPopViewDialogButtonConsumeStyle.NOTHING.getValue());
    }

    public final PopViewClickType LIZIZ() {
        if (this.LJ == DynamicPopViewDialogButtonConsumeStyle.CONSUME.getValue()) {
            return PopViewClickType.ACCEPT;
        }
        return PopViewClickType.HOLD;
    }

    public final DynamicPopViewDialogStyle LIZ() {
        DynamicPopViewDialogStyle dynamicPopViewDialogStyle;
        if (this.LJFF == null) {
            DynamicPopViewDialogStyle[] dynamicPopViewDialogStyleArrValues = DynamicPopViewDialogStyle.values();
            int length = dynamicPopViewDialogStyleArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    dynamicPopViewDialogStyle = dynamicPopViewDialogStyleArrValues[i];
                    if (dynamicPopViewDialogStyle.getValue() == this.LIZJ) {
                        break;
                    }
                    i++;
                } else {
                    dynamicPopViewDialogStyle = null;
                    break;
                }
            }
            this.LJFF = dynamicPopViewDialogStyle;
        }
        return this.LJFF;
    }

    public final boolean LJFF() {
        String str = this.LIZ;
        if (str == null || str.length() == 0 || LIZ() == null) {
            return false;
        }
        return true;
    }

    public C12IG(String str, String str2, int i, int i2, int i3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
    }
}
