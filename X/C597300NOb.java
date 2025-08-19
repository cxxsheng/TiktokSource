package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597300NOb implements QModel {

    @SerializedName("full_discount_activity_id")
    public String a;

    @SerializedName("promotion_tag")
    public String b;
    public boolean c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C597300NOb)) {
            return false;
        }
        C597300NOb c597300NOb = (C597300NOb) obj;
        return Intrinsics.areEqual(this.a, c597300NOb.a) && Intrinsics.areEqual(this.b, c597300NOb.b) && this.c == c597300NOb.c;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.c ? 1231 : 1237);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 101;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagDataVO(activityId=");
        sb.append(this.a);
        sb.append(", promotionTag=");
        sb.append(this.b);
        sb.append(", isSelected=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.a;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public C597300NOb() {
        this(null, null, false);
    }

    public C597300NOb(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }
}
