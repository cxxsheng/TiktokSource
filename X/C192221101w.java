package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.101w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192221101w {

    @SerializedName("read_white_list")
    public List<String> LIZ;

    @SerializedName("read_black_list")
    public List<String> LIZIZ;

    public final void LIZIZ(List<String> list) {
        this.LIZ = list;
    }

    public final boolean LIZ(String str) {
        List<String> list = this.LIZ;
        if (list != null) {
            if (!CollectionsKt___CollectionsKt.contains(list, str)) {
                return false;
            }
        } else {
            List<String> list2 = this.LIZIZ;
            if (list2 == null || CollectionsKt___CollectionsKt.contains(list2, str)) {
                return false;
            }
        }
        return true;
    }
}
