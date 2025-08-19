package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0zp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915000zp9 {

    @SerializedName("cube_config")
    public final String LIZ;

    @SerializedName("pre_create_count")
    public Integer LIZIZ;

    @SerializedName("append_config_query")
    public final Boolean LIZJ;

    @SerializedName("pre_load_list")
    public final List<String> LIZLLL;

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public C1915000zp9() {
        this(null, 0, Boolean.TRUE, new ArrayList());
    }

    public final void LJ(Integer num) {
        this.LIZIZ = num;
    }

    public C1915000zp9(String str, Integer num, Boolean bool, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = bool;
        this.LIZLLL = list;
    }
}
