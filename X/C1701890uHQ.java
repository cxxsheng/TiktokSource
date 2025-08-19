package X;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uHQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701890uHQ implements IPlayletHelperService {
    public static final C1701890uHQ LIZIZ = new C1701890uHQ();
    public final /* synthetic */ IPlayletHelperService LIZ = PlayletServiceProvider.INSTANCE.getPlayletHelper();

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LIZ(Long l, Aweme aweme) {
        this.LIZ.LIZ(l, aweme);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final Object LIZIZ(Fragment fragment, C1025120cfr c1025120cfr, VideoItemParams videoItemParams) {
        return this.LIZ.LIZIZ(fragment, c1025120cfr, videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final InterfaceC1693070u3C LIZJ(FragmentActivity fragmentActivity) {
        return this.LIZ.LIZJ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LIZLLL(VideoItemParams videoItemParams) {
        this.LIZ.LIZLLL(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJ(String str) {
        return this.LIZ.LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final Aweme LJFF(FragmentActivity fragmentActivity, String str) {
        return this.LIZ.LJFF(fragmentActivity, str);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final String LJI(Fragment fragment, String str, Aweme aweme, FeedParam feedParam) {
        return this.LIZ.LJI(fragment, str, aweme, feedParam);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final String LJII(String str) {
        return this.LIZ.LJII(str);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIIIIZZ(Aweme aweme, String str, String str2, String str3) {
        this.LIZ.LJIIIIZZ(aweme, str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJIIIZ(Aweme aweme) {
        return this.LIZ.LJIIIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIIJ() {
        this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final QIPresenter LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final Map<String, String> LJIIL(Aweme aweme, String str) {
        Map<String, String> mapLJIIL = this.LIZ.LJIIL(aweme, str);
        Intrinsics.checkNotNullExpressionValue(mapLJIIL, "getEntertainmentVideoCollectMobParams(...)");
        return mapLJIIL;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIILIIL(VideoItemParams videoItemParams) {
        this.LIZ.LJIILIIL(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIILJJIL(FragmentActivity fragmentActivity, HashMap<String, String> map) {
        this.LIZ.LJIILJJIL(fragmentActivity, map);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJIILL(String str) {
        return this.LIZ.LJIILL(str);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIILLIIL(C0XEQ c0xeq) {
        this.LIZ.LJIILLIIL(c0xeq);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJIIZILJ(Aweme aweme) {
        return this.LIZ.LJIIZILJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJIJ() {
        return this.LIZ.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIJI(C0XEQ c0xeq) {
        this.LIZ.LJIJI(c0xeq);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIJJ(Aweme aweme, Long l, boolean z) {
        this.LIZ.LJIJJ(aweme, l, z);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJIJJLI(String str) {
        return this.LIZ.LJIJJLI(str);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIL(Boolean bool, Long l, String str, String str2, String str3) {
        this.LIZ.LJIL(bool, l, str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJJ(int i) {
        this.LIZ.LJJ(i);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJJI(Context context, Aweme p2, String str, String str2) {
        Intrinsics.checkNotNullParameter(p2, "p2");
        this.LIZ.LJJI(context, p2, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJJIFFI() {
        return this.LIZ.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJJII(View view, Aweme aweme) {
        this.LIZ.LJJII(view, aweme);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJJIII() {
        return this.LIZ.LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final Object LJJIIJ() {
        return this.LIZ.LJJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final String LJJIIJZLJL(Aweme aweme, String str) {
        return this.LIZ.LJJIIJZLJL(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final QUIModule LJJIIZ(boolean z) {
        return this.LIZ.LJJIIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJJIIZI(Aweme aweme, String str) {
        return this.LIZ.LJJIIZI(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJJIJ(Aweme aweme, String str) {
        return this.LIZ.LJJIJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final Map LJJIJIIJI(Aweme aweme, String str) {
        return this.LIZ.LJJIJIIJI(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJJIJIIJIL(Pair<String, Long> pair) {
        this.LIZ.LJJIJIIJIL(pair);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJJIJIL(FragmentActivity fragmentActivity) {
        return this.LIZ.LJJIJIL(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJJIJL(Object obj) {
        return this.LIZ.LJJIJL(obj);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final int LJJIJLIJ() {
        return this.LIZ.LJJIJLIJ();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final Boolean LJJIL(User user) {
        return this.LIZ.LJJIL(user);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJJIZ() {
        return this.LIZ.LJJIZ();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJJJ(Context context, String str) {
        this.LIZ.LJJJ(context, str);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void setPreviousPage(String str) {
        this.LIZ.setPreviousPage(str);
    }
}
