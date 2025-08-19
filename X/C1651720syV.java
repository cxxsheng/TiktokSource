package X;

import com.bytedance.android.livesdk.gift.model.IScrollPageNameInfo;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0syV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651720syV {

    @SerializedName("tab_name")
    public String LIZ;

    @SerializedName("type")
    public int LIZIZ;

    @SerializedName("red_dot")
    public boolean LIZJ;

    @SerializedName("has_new_gift")
    public boolean LIZLLL;

    @SerializedName("scroll_page_info")
    public List<? extends IScrollPageNameInfo> LJ;

    public final void LIZIZ() {
        this.LIZLLL = false;
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final void LIZJ(boolean z) {
        this.LIZJ = z;
    }

    public final void LIZLLL(List<? extends IScrollPageNameInfo> list) {
        this.LJ = list;
    }

    public final void LJ(String str) {
        this.LIZ = str;
    }

    public final void LJFF(int i) {
        this.LIZIZ = i;
    }
}
