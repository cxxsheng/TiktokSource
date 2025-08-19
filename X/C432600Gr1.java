package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.Category;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailItemFragment;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432600Gr1 {
    public static MvDetailItemFragment LIZ(NewMvItem feedItem, Category category, int i, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        MvDetailItemFragment mvDetailItemFragment = new MvDetailItemFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("new_mv_item", feedItem);
        bundle.putParcelable("key_category", category);
        bundle.putInt("key_position", i);
        bundle.putString("key_mv_source", str);
        bundle.putString("key_from_group_id", str2);
        bundle.putString("enter_from", str3);
        bundle.putString("enter_method", str4);
        mvDetailItemFragment.setArguments(bundle);
        return mvDetailItemFragment;
    }
}
