package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.10O4, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10O4 {

    @SerializedName("primary_type")
    public int LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("render_as_primary")
    public boolean LIZJ;

    @SerializedName("secondary_tabs")
    public List<C19269810Kf> LIZLLL;

    public final int LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final List<C19269810Kf> LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C10O4() {
        this(1, "", false, new ArrayList());
    }

    public final void LJ(List<C19269810Kf> list) {
        this.LIZLLL = list;
    }

    public C10O4(int i) {
        this(i, "", false, new ArrayList());
    }

    public C10O4(int i, String str) {
        this(i, str, false, new ArrayList());
    }

    public C10O4(int i, String str, boolean z) {
        this(i, str, z, new ArrayList());
    }

    public C10O4(int i, String str, boolean z, List<C19269810Kf> list) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = list;
    }
}
