package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0uvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726910uvm {

    @SerializedName("group_member_count")
    public int LIZ = 3;

    @SerializedName("activity_rule_des")
    public String LIZIZ = C0FEA.LIZ(R.string.__res_0x7f1148b3);

    @SerializedName("finish_activity_des")
    public String LIZJ = C0FEA.LIZ(R.string.__res_0x7f113fdc);

    @SerializedName("back_to_main_activity_page_des")
    public String LIZLLL = C0FEA.LIZ(R.string.__res_0x7f113ba1);

    @SerializedName("enable_rtc_msg")
    public int LJ = 1;

    @SerializedName("white_msg_type_list")
    public List<Integer> LJFF;

    @SerializedName("black_msg_type_list")
    public List<Integer> LJI;

    @SerializedName("schema")
    public String LJII;

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final boolean LIZ() {
        if (this.LJ == 1) {
            return true;
        }
        return false;
    }

    public final String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(C0FEA.LIZ(R.string.__res_0x7f113fdd));
        return StringBuilderCache.release(sb);
    }

    public C1726910uvm() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);
        this.LJFF = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(1);
        arrayList2.add(1006);
        arrayList2.add(1001);
        arrayList2.add(9999);
        this.LJI = arrayList2;
    }

    public final void LJI(String str) {
        this.LIZIZ = str;
    }

    public final void LJII(String str) {
        this.LIZLLL = str;
    }

    public final void LJIIIIZZ(String str) {
        this.LIZJ = str;
    }

    public final boolean LJFF(int i) {
        if (this.LJI.contains(Integer.valueOf(i))) {
            return false;
        }
        if (!this.LJFF.contains(0) && !this.LJFF.contains(Integer.valueOf(i))) {
            return false;
        }
        return true;
    }
}
