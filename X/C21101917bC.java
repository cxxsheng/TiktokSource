package X;

import android.text.TextUtils;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.reflect.KProperty;

/* renamed from: X.17bC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21101917bC {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("max_show_times")
    public int LIZIZ = 10;

    @SerializedName("default_gap_times")
    public int LIZJ = 2;

    @SerializedName("gap_days")
    public int LIZLLL = 1;

    @SerializedName("notice_text")
    public String LJ = "平台严禁未成年人打赏消费";

    @SerializedName("level_to_gap_times")
    public List<Integer> LJFF;

    @SerializedName("level_to_max_show_times")
    public List<Integer> LJI;

    @SerializedName("level_to_gap_days")
    public List<Integer> LJII;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        Integer num;
        int iLJIL = C1649330sue.LJIL();
        List<Integer> list = this.LJII;
        if (list != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(list, iLJIL)) != null) {
            return num.intValue();
        }
        return this.LIZLLL;
    }

    public final int LIZJ() {
        Integer num;
        int iLJIL = C1649330sue.LJIL();
        List<Integer> list = this.LJFF;
        if (list != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(list, iLJIL)) != null) {
            return num.intValue();
        }
        return this.LIZJ;
    }

    public final int LIZLLL() {
        int iIntValue;
        Integer num;
        int iLJIL = C1649330sue.LJIL();
        List<Integer> list = this.LJI;
        if (list != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(list, iLJIL)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.LIZIZ;
        }
        if (C1646450sq0.LJFF().LIZIZ()) {
            return iIntValue + C1646450sq0.LJFF().LIZJ();
        }
        return iIntValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJ() {
        if (C1646450sq0.LJFF().LIZIZ() && C1646450sq0.LJFF().LIZ().length() > 0) {
            Preference preference = C1649330sue.LJLILLLLZI;
            KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
            if (((String) preference.getValue(null, kPropertyArr[79])).length() != 0 && !TextUtils.equals((String) preference.getValue(null, kPropertyArr[79]), this.LJ)) {
                return this.LJ;
            }
            return C1646450sq0.LJFF().LIZ();
        }
        return this.LJ;
    }
}
