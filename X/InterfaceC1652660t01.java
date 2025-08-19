package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import org.json.JSONObject;

/* renamed from: X.0t01, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1652660t01 {
    boolean LIZ();

    void LIZIZ(float f);

    void LIZJ();

    void LIZLLL(boolean z);

    boolean LJ();

    void LJFF(IFeedViewHolder iFeedViewHolder);

    void LJI();

    void LJII(String str, boolean z);

    void LJIIIIZZ(boolean z);

    boolean LJIIIZ(int i, Aweme aweme);

    Aweme LJIIJ(Aweme aweme);

    void LJIIJJI(C1318760kJT c1318760kJT);

    boolean LJIIL(boolean z);

    void LJIILIIL(Aweme aweme);

    void LJIILJJIL(Aweme aweme, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8);

    void LJIILL(C1025120cfr c1025120cfr, VideoItemParams videoItemParams, InterfaceC1384330m1E interfaceC1384330m1E, IFeedViewHolder iFeedViewHolder);

    void LJIILLIIL(FeedRootModuleConfig feedRootModuleConfig);

    void LJIIZILJ(JSONObject jSONObject);

    void LJIJ(C20279914Gs c20279914Gs);

    Aweme LJIJI();

    IFeedViewHolder LJIJJ();

    boolean LJIJJLI(View view);

    IFeedViewHolder getViewHolderByAwemeId(String str);

    void onDestroy();

    void onHolderPause(int i);

    void onHolderResume(int i);

    void onInstantiateItem();

    void onPause();

    void onRecycle();

    void onResume();

    void onViewHolderSelected(int i);

    void onViewHolderUnSelected();
}
