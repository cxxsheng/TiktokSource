package X;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08sJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2295608sJ extends DiffUtil.Callback {
    public final List<Aweme> a;
    public final List<Aweme> b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return true;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        List<Aweme> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        List<Aweme> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2295608sJ(List<? extends Aweme> list, List<? extends Aweme> list2) {
        this.a = list;
        this.b = list2;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        Aweme aweme;
        Aweme aweme2;
        String aid;
        Long lValueOf;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        MixStruct mixInfo2;
        MixStatisStruct mixStatisStruct2;
        String aid2;
        List<Aweme> list = this.a;
        Long lValueOf2 = null;
        if (list != null) {
            aweme = list.get(i);
        } else {
            aweme = null;
        }
        List<Aweme> list2 = this.b;
        if (list2 != null) {
            aweme2 = list2.get(i2);
        } else {
            aweme2 = null;
        }
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        String str = "";
        if (aid == null) {
            aid = "";
        }
        if (aweme2 != null && (aid2 = aweme2.getAid()) != null) {
            str = aid2;
        }
        if (Intrinsics.areEqual(aid, str)) {
            if (aweme != null && (mixInfo2 = aweme.getMixInfo()) != null && (mixStatisStruct2 = mixInfo2.statis) != null) {
                lValueOf = Long.valueOf(mixStatisStruct2.currentEpisode);
            } else {
                lValueOf = null;
            }
            if (aweme2 != null && (mixInfo = aweme2.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
                lValueOf2 = Long.valueOf(mixStatisStruct.currentEpisode);
            }
            if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
