package X;

import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.157k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205105157k {

    @SerializedName("aweme_ids")
    public Set<String> LIZ;

    @SerializedName("apply_friend_uids")
    public Set<String> LIZIZ;

    @SerializedName("aweme_lite_info")
    public C412510Fzi LIZJ;

    @SerializedName("familiar_history_type")
    public Integer LIZLLL;

    @SerializedName("friend_tab_avatar_info")
    public C2200651Axo LJ;

    @SerializedName("familiar_avatar_info_list")
    public List<C2200651Axo> LJFF;

    @SerializedName("social_count_pull_type")
    public Integer LJI;

    @SerializedName("familiar_count_context")
    public String LJII;

    @SerializedName("cf_avatar_info_list")
    public List<C2200651Axo> LJIIIIZZ;

    @SerializedName("count_type")
    public int LJIIIZ;

    @SerializedName("familiar_filter_avatar_ids")
    public Set<String> LJIIJ;

    public final void LJIIJJI() {
        this.LJ = null;
    }

    public final Set<String> LIZ() {
        return this.LIZ;
    }

    public final C412510Fzi LIZIZ() {
        return this.LIZJ;
    }

    public final List<C2200651Axo> LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final int LJ() {
        return this.LJIIIZ;
    }

    public final Set<String> LJFF() {
        return this.LJIIJ;
    }

    public final Integer LJI() {
        return this.LIZLLL;
    }

    public final Integer LJII() {
        return this.LJI;
    }

    public final C2200651Axo LJIIIIZZ() {
        return this.LJ;
    }

    public final Set<String> LJIIIZ() {
        return this.LIZIZ;
    }

    public final Set<String> LJIIJ() {
        List<C2200651Axo> list = this.LJIIIIZZ;
        if (list != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Set<String> setLJ = ((C2200651Axo) it.next()).LJ();
                if (setLJ == null) {
                    setLJ = SetsKt__SetsKt.emptySet();
                }
                linkedHashSet.addAll(setLJ);
            }
            return linkedHashSet;
        }
        return SetsKt__SetsKt.emptySet();
    }
}
