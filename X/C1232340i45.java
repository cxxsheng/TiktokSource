package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.detail.ab.DetailFeedVideoPreloadOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i45, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1232340i45 {
    public boolean LIZ = true;
    public List<? extends Aweme> LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;

    public final void LIZIZ(Aweme aweme, String str, String str2, String str3) {
        if (aweme == null) {
            return;
        }
        String[] strArr = DetailFeedVideoPreloadOpt.LIZ;
        if (str3 == null || !ArraysKt___ArraysKt.contains((String[]) DetailFeedVideoPreloadOpt.LIZIZ.getValue(), str3) || this.LIZLLL || !Intrinsics.areEqual(str, str3)) {
            return;
        }
        this.LIZLLL = true;
        List<? extends Aweme> list = this.LIZIZ;
        if (list != null) {
            LIZ(this.LIZJ, str2, str3, false, list.size(), list);
        }
        this.LIZIZ = null;
    }

    public final void LIZLLL(int i, String str, String str2, List list) {
        if (list.size() < 5) {
            LIZ(0, str, str2, false, list.size(), list);
            return;
        }
        this.LIZIZ = list;
        List listSubList = list.subList(Math.max(0, i - 1), Math.min(i + 2, list.size()));
        this.LIZJ = listSubList.size();
        LIZ(0, str, str2, false, listSubList.size(), listSubList);
    }

    public static void LIZ(int i, String str, String str2, boolean z, int i2, List list) {
        if (!CollectionUtils.isEmpty(list) && C20058113Tk.LJIIIZ() && !C1232350i46.LIZ.LJIIIIZZ()) {
            if (PlayerSettingCenter.INSTANCE.getAddAllMediaListWhenDataChange()) {
                if (z && i < i2 && list != null && list.size() >= i2) {
                    C13S7.LIZ(str, str2, list.subList(i, i2), false, false);
                    return;
                } else {
                    C13S7.LIZ(str, str2, list, true, true);
                    return;
                }
            }
            if (i < i2 && list != null && list.size() >= i2) {
                boolean z2 = !z;
                C13S7.LIZ(str, str2, list.subList(i, i2), z2, z2);
            } else {
                if (!PlayerSettingCenter.getAddPreloadMediaForDefault()) {
                    return;
                }
                C13S7.LIZ(str, str2, list, true, true);
            }
        }
    }

    public final void LIZJ(int i, int i2, int i3, String str, String str2, List list, boolean z) {
        String[] strArr = DetailFeedVideoPreloadOpt.LIZ;
        if (str2 != null && ArraysKt___ArraysKt.contains((String[]) DetailFeedVideoPreloadOpt.LIZIZ.getValue(), str2)) {
            if (list == null) {
                return;
            }
            if (this.LIZ) {
                this.LIZ = false;
                if (i2 == 0) {
                    LIZLLL(i, str, str2, list);
                    return;
                } else {
                    LIZ(i2, str, str2, z, i3, list);
                    return;
                }
            }
            if (z) {
                List<? extends Aweme> list2 = this.LIZIZ;
                if (list2 != null) {
                    LIZ(0, str, str2, false, list2.size(), list2);
                    LIZ(list2.size(), str, str2, true, list.size(), list);
                    this.LIZIZ = null;
                    return;
                }
            } else if (!this.LIZLLL) {
                LIZLLL(i, str, str2, list);
                return;
            }
            LIZ(i2, str, str2, z, i3, list);
            return;
        }
        LIZ(i2, str, str2, z, i3, list);
    }
}
