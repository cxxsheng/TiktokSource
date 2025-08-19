package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.18VD, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18VD extends C18VP {
    void LIZ();

    void LIZLLL(Aweme aweme, View view, IFeedViewHolder iFeedViewHolder);

    void LJIIIIZZ(View view, Fragment fragment, Aweme aweme);

    void onActivityResume(Activity activity);

    void onAppEnterBackground();
}
