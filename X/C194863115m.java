package X;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.115m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194863115m {

    @SerializedName("phone_number")
    @Expose
    public List<String> LIZ;

    @SerializedName("name")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.LIZ, this.LIZIZ});
    }

    public final void LIZJ(String str) {
        this.LIZIZ = str;
    }

    public final void LIZLLL(List<String> list) {
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C194863115m.class != obj.getClass()) {
            return false;
        }
        C194863115m c194863115m = (C194863115m) obj;
        List<String> list = this.LIZ;
        List<String> list2 = c194863115m.LIZ;
        if (list == list2 || (list != null && list.equals(list2))) {
            String str = this.LIZIZ;
            String str2 = c194863115m.LIZIZ;
            if (str == str2 || (str != null && str.equals(str2))) {
                return true;
            }
            return false;
        }
        return false;
    }
}
