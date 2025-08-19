package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.19bn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21615219bn {
    void LIZIZ(IFeedViewHolder iFeedViewHolder);

    void LIZJ(Context context, Aweme aweme);

    void LJIIIIZZ(Context context, Aweme aweme, String str);

    void LJIILIIL(FragmentActivity fragmentActivity);

    void clear();

    boolean hasAdPhone();

    boolean hasLandPage();

    boolean hasOpenUrl();

    boolean isAd();

    boolean isDownloadMode();

    boolean isRealAuthor();
}
