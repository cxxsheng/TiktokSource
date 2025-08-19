package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kYL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327980kYL {

    @SerializedName("lv")
    public String LIZ;

    @SerializedName("id")
    public Long LIZIZ;

    @SerializedName("cn")
    public String LIZJ;

    @SerializedName("code")
    public String LIZLLL;

    @SerializedName("c")
    public List<C400140Ffl> LJ;

    public final List<C400140Ffl> LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C1327980kYL() {
        this.LIZIZ = 0L;
        this.LJ = new ArrayList();
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LIZIZ = 0L;
        this.LJ = new ArrayList();
    }

    public C1327980kYL(String code, String str, String level) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(level, "level");
        this.LIZIZ = 0L;
        this.LJ = new ArrayList();
        this.LIZJ = str;
        this.LIZLLL = code;
        this.LIZ = level;
        this.LIZIZ = 0L;
        this.LJ = new ArrayList();
    }
}
