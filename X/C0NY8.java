package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NY8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NY8 implements QModel {
    public static final /* synthetic */ int g = 0;

    @SerializedName("name")
    public String a = "";

    @SerializedName("data")
    public String b = "";

    @SerializedName("module_url")
    public String c = "";

    @SerializedName("container_type")
    public int d;

    @SerializedName("rules")
    public List<C0NZL> e;

    @SerializedName("cover_bottom_tab")
    public boolean f;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final int LIZ() {
        return this.d;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public final String LIZJ() {
        return this.c;
    }

    public final String LIZLLL() {
        return this.a;
    }

    public final List<C0NZL> LJ() {
        return this.e;
    }

    public final void LJFF(int i) {
        this.d = i;
    }

    public final void LJI(boolean z) {
        this.f = z;
    }

    public final void LJII(String str) {
        this.b = str;
    }

    public final void LJIIIIZZ(String str) {
        this.c = str;
    }

    public final void LJIIJJI(List<C0NZL> list) {
        this.e = list;
    }

    public final void LJIIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }
}
