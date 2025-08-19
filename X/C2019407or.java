package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.entrance.detailpage.FeedSearchBarViewVisModel;

/* renamed from: X.07or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2019407or {
    public static FeedSearchBarViewVisModel LIZ(Context context) {
        if (context instanceof FragmentActivity) {
            return (FeedSearchBarViewVisModel) ViewModelProviders.of((FragmentActivity) context).get(FeedSearchBarViewVisModel.class);
        }
        return null;
    }
}
