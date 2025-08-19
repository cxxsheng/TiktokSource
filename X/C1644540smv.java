package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0smv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644540smv implements Comparable<C1644540smv> {

    @SerializedName("group_count")
    public int a;

    @SerializedName("group_text")
    public String b;

    @Override // java.lang.Comparable
    public final int compareTo(C1644540smv c1644540smv) {
        return this.a - c1644540smv.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1644540smv)) {
            return false;
        }
        C1644540smv c1644540smv = (C1644540smv) obj;
        if (c1644540smv.a != this.a || !TextUtils.equals(c1644540smv.b, this.b)) {
            return false;
        }
        return true;
    }
}
