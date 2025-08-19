package X;

import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0t3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1654910t3e {
    void LJ(C1025120cfr c1025120cfr);

    void LJFF(int i, boolean z, boolean z2);

    void bind(Aweme aweme, int i);

    IFeedViewHolder getCurrentViewHolder();

    IFeedViewHolder getViewHolderByAwemeId(String str);

    void notifyDataSetChanged();

    void onDestroyView();

    void unBind();
}
