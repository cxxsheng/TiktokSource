package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.util.List;

/* renamed from: X.0RWh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701360RWh {
    public final String LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public final Music LIZLLL;
    public final AVMusic LJ;
    public boolean LJFF;
    public final boolean LJI;
    public final String LJII;
    public boolean LJIIIIZZ;
    public final List<String> LJIIIZ;
    public boolean LJIIJ;
    public final List<TaskMentionedUser> LJIIJJI;
    public boolean LJIIL;
    public String LJIILIIL;
    public int LJIILJJIL;

    public final AVMusic LIZ() {
        return this.LJ;
    }

    public final Music LIZIZ() {
        return this.LIZLLL;
    }

    public final void LIZLLL(String str) {
        this.LJIILIIL = str;
    }

    public static boolean LIZJ(int i, List list) {
        if (list != null) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                Integer num = (Integer) list.get(i2);
                if (num != null && num.intValue() == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public C701360RWh(String str, String str2, Music music, AVMusic aVMusic, String str3, String str4, List<String> list, List<TaskMentionedUser> list2, List<Integer> list3) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZLLL = music;
        this.LJ = aVMusic;
        this.LJII = str4;
        this.LJIIIZ = list;
        this.LJIIJJI = list2;
        if (!TextUtils.isEmpty(str2) && !LIZJ(4, list3)) {
            z = false;
        } else {
            z = true;
        }
        this.LIZJ = z;
        if ((music != null || aVMusic != null) && !LIZJ(3, list3)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.LJFF = z2;
        if (!TextUtils.isEmpty(str3) && !LIZJ(5, list3)) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.LJI = z3;
        if (!TextUtils.isEmpty(str4) && !LIZJ(9, list3)) {
            z4 = false;
        } else {
            z4 = true;
        }
        this.LJIIIIZZ = z4;
        if (!CollectionUtils.isEmpty(list) && !LIZJ(2, list3)) {
            z5 = false;
        } else {
            z5 = true;
        }
        this.LJIIJ = z5;
        this.LJIIL = CollectionUtils.isEmpty(list2) || LIZJ(7, list3);
    }
}
