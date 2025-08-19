package X;

import android.os.Bundle;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11x8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19709111x8 extends DiffUtil.Callback {
    public final List<GameFeedTabInfo> a;
    public final List<GameFeedTabInfo> b;
    public final int c = 0;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        int size;
        int i = this.c;
        List<GameFeedTabInfo> list = this.b;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        return i + size;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        int size;
        int i = this.c;
        List<GameFeedTabInfo> list = this.a;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        return i + size;
    }

    public C19709111x8(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        GameFeedTabInfo gameFeedTabInfo;
        GameFeedTabInfo gameFeedTabInfo2;
        Boolean bool;
        int i3 = this.c;
        if (i < i3 && i2 < i3) {
            return true;
        }
        List<GameFeedTabInfo> list = this.a;
        Boolean bool2 = null;
        if (list != null) {
            gameFeedTabInfo = list.get(i - i3);
        } else {
            gameFeedTabInfo = null;
        }
        List<GameFeedTabInfo> list2 = this.b;
        if (list2 != null) {
            gameFeedTabInfo2 = list2.get(i2 - this.c);
        } else {
            gameFeedTabInfo2 = null;
        }
        if (gameFeedTabInfo != null) {
            bool = gameFeedTabInfo.c;
        } else {
            bool = null;
        }
        if (gameFeedTabInfo2 != null) {
            bool2 = gameFeedTabInfo2.c;
        }
        return Intrinsics.areEqual(bool, bool2);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        String str;
        String str2;
        String str3;
        GameFeedTabInfo gameFeedTabInfo;
        GameFeedTabInfo gameFeedTabInfo2;
        GameFeedTabInfo gameFeedTabInfo3;
        GameFeedTabInfo gameFeedTabInfo4;
        int i3 = this.c;
        if (i < i3 && i2 < i3) {
            return true;
        }
        int i4 = i - i3;
        int i5 = i2 - i3;
        List<GameFeedTabInfo> list = this.a;
        String str4 = null;
        if (list != null && (gameFeedTabInfo4 = list.get(i4)) != null) {
            str = gameFeedTabInfo4.a;
        } else {
            str = null;
        }
        List<GameFeedTabInfo> list2 = this.b;
        if (list2 != null && (gameFeedTabInfo3 = list2.get(i5)) != null) {
            str2 = gameFeedTabInfo3.a;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str, str2)) {
            List<GameFeedTabInfo> list3 = this.a;
            if (list3 != null && (gameFeedTabInfo2 = list3.get(i4)) != null) {
                str3 = gameFeedTabInfo2.b;
            } else {
                str3 = null;
            }
            List<GameFeedTabInfo> list4 = this.b;
            if (list4 != null && (gameFeedTabInfo = list4.get(i5)) != null) {
                str4 = gameFeedTabInfo.b;
            }
            if (Intrinsics.areEqual(str3, str4)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final Object getChangePayload(int i, int i2) {
        GameFeedTabInfo gameFeedTabInfo;
        GameFeedTabInfo gameFeedTabInfo2;
        Boolean bool;
        boolean zBooleanValue;
        Boolean bool2;
        List<GameFeedTabInfo> list = this.a;
        Boolean bool3 = null;
        if (list != null) {
            gameFeedTabInfo = list.get(i - this.c);
        } else {
            gameFeedTabInfo = null;
        }
        List<GameFeedTabInfo> list2 = this.b;
        if (list2 != null) {
            gameFeedTabInfo2 = list2.get(i2 - this.c);
        } else {
            gameFeedTabInfo2 = null;
        }
        Bundle bundle = new Bundle();
        if (gameFeedTabInfo != null) {
            bool = gameFeedTabInfo.c;
        } else {
            bool = null;
        }
        if (gameFeedTabInfo2 != null) {
            bool3 = gameFeedTabInfo2.c;
        }
        if (!Intrinsics.areEqual(bool, bool3)) {
            if (gameFeedTabInfo2 != null && (bool2 = gameFeedTabInfo2.c) != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                zBooleanValue = false;
            }
            bundle.putBoolean("select_status", zBooleanValue);
        }
        return bundle;
    }
}
