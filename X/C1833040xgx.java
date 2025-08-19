package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0xgx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833040xgx {

    @SerializedName("menu_title")
    public String LIZ;

    @SerializedName("select_type_title")
    public String LIZIZ;

    @SerializedName("rule_description")
    public String LIZJ;

    @SerializedName("select_title")
    public String LIZLLL;

    @SerializedName("select_menu")
    public List<C1832960xgp> LJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final List<C1832960xgp> LJ() {
        return this.LJ;
    }

    public final String toString() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the menuTitle ");
        sb.append(this.LIZ);
        sb.append(" selectTypeTitle ");
        sb.append(this.LIZIZ);
        sb.append(" selectTitle ");
        sb.append(this.LIZLLL);
        sb.append(" select_menu size ");
        List<C1832960xgp> list = this.LJ;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("  ");
        return StringBuilderCache.release(sb);
    }
}
