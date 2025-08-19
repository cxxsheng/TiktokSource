package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15YX, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15YX implements Comparable<C15YX> {

    @SerializedName("property_id")
    public long a;

    @SerializedName("name")
    public String b;

    @SerializedName("properties")
    public List<String> c;

    @SerializedName("is_required")
    public boolean d;

    @SerializedName("title_required")
    public boolean e;

    @SerializedName("is_selected")
    public boolean f;

    @SerializedName("value_ids")
    public List<String> g;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String h;

    @SerializedName("is_multi_selected")
    public boolean i;

    public final void LJIIL() {
        this.d = true;
    }

    public final void LJIILIIL() {
        this.f = true;
    }

    public final String LIZIZ() {
        return this.h;
    }

    public final String LIZJ() {
        return this.b;
    }

    public final List<String> LIZLLL() {
        return this.c;
    }

    public final long LJ() {
        return this.a;
    }

    public final boolean LJFF() {
        return this.e;
    }

    public final List<String> LJI() {
        return this.g;
    }

    public final boolean LJII() {
        return this.i;
    }

    public final boolean LJIIIIZZ() {
        return this.d;
    }

    public final boolean LJIIIZ() {
        return this.f;
    }

    public final void LJIIJ(String str) {
        this.b = str;
    }

    public final void LJIIJJI(List<String> list) {
        this.c = list;
    }

    public final void LJIILJJIL(List<String> list) {
        this.g = list;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C15YX c15yx) {
        C15YX other = c15yx;
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.a != 1687 && other.a != 1687) {
            if (this.e && this.d) {
                if (!other.e || !other.d) {
                    return -1;
                }
            } else {
                if (!this.d) {
                    return other.d ? 1 : 0;
                }
                if (other.e && other.d) {
                    return 1;
                }
                if (other.d) {
                    return 0;
                }
                return -1;
            }
        }
        return 0;
    }
}
