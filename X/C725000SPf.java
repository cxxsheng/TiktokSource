package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725000SPf {
    public static final C725000SPf LIZLLL = new C725000SPf("cut", 1, CollectionsKt__CollectionsKt.arrayListOf("back", "point_cut", "point_range", "split", "speed", "volume", "delete", "rotate", "reverse", "reshoot"));
    public static final C725000SPf LJ = new C725000SPf("music", 1, CollectionsKt__CollectionsKt.arrayListOf("back", "replace", "volume", "fade", "split", "delete", "speed"));
    public static final C725000SPf LJFF = new C725000SPf("text", 1, CollectionsKt__CollectionsKt.arrayListOf("back", "add_text", "subtitle", "add_sticker"));
    public static final C725000SPf LJI = new C725000SPf("sticker", 1, CollectionsKt__CollectionsKt.arrayListOf("back", "add_text", "subtitle", "add_sticker"));
    public static final C725000SPf LJII = new C725000SPf("subtitle", 0, CollectionsKt__CollectionsKt.arrayListOf("back", "edit", "style", "delete"));
    public static final C725000SPf LJIIIIZZ = new C725000SPf("add_text", 0, CollectionsKt__CollectionsKt.arrayListOf("back", "edit", "read_text", "style", "copy", "delete", "apply_current", "apply_all"));
    public static final C725000SPf LJIIIZ = new C725000SPf("add_sticker", 0, CollectionsKt__CollectionsKt.arrayListOf("back", "replace", "copy", "mirror", "delete", "apply_current", "apply_all"));
    public static final C725000SPf LJIIJ = new C725000SPf(BottomBarLocalPosition.EFFECT.getConfigName(), 1, CollectionsKt__CollectionsKt.arrayListOf(BottomBarLocalPosition.BACK.getConfigName(), BottomBarLocalPosition.GRAPHIC_EFFECT.getConfigName(), BottomBarLocalPosition.PERSONAL_EFFECT.getConfigName()));

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("style")
    public final int LIZIZ;

    @SerializedName("value")
    public final ArrayList<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C725000SPf)) {
            return false;
        }
        C725000SPf c725000SPf = (C725000SPf) obj;
        return Intrinsics.areEqual(this.LIZ, c725000SPf.LIZ) && this.LIZIZ == c725000SPf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c725000SPf.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        ArrayList<String> arrayList = this.LIZJ;
        return iHashCode + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomBarExpConfig(name=");
        sb.append(this.LIZ);
        sb.append(", style=");
        sb.append(this.LIZIZ);
        sb.append(", value=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final ArrayList<String> LIZJ() {
        return this.LIZJ;
    }

    public C725000SPf(String name, int i, ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = i;
        this.LIZJ = arrayList;
    }
}
