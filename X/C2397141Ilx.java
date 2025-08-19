package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.service.FollowFeedServiceImpl;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.service.IFollowFeedService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ilx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397141Ilx implements IFollowFeedService {
    public static final C2397141Ilx LIZIZ = new C2397141Ilx();
    public final /* synthetic */ IFollowFeedService LIZ = FollowFeedServiceImpl.LJ();

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final Class<?> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LIZJ(GsonBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ.LIZJ(builder);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJIIIIZZ(int i) {
        return this.LIZ.LJIIIIZZ(i);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final int LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final C960100ayz LJIIJJI(String str) {
        return this.LIZ.LJIIJJI(str);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final LegoTask LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJIILJJIL(Aweme aweme, String str) {
        this.LIZ.LJIILJJIL(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJIILL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJIILL(activity);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJIIZILJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJIIZILJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJIJ(Fragment fragment, String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.LJIJ(fragment, enterFrom, z);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final int LJIJI() {
        return this.LIZ.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJIJJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJIJJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJIJJLI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ.LJIJJLI(fragment);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJIL() {
        return this.LIZ.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final QUIModule LJJ() {
        return this.LIZ.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC1021850caa LJJI() {
        return this.LIZ.LJJI();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJIFFI(Aweme aweme, String eventType, Function2 addFunForEach) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        this.LIZ.LJJIFFI(aweme, eventType, addFunForEach);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final QIPresenter LJJII() {
        return this.LIZ.LJJII();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC205148159b LJJIII() {
        return this.LIZ.LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJIIJ() {
        this.LIZ.LJJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJIIJZLJL(String str) {
        this.LIZ.LJJIIJZLJL(str);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final BaseComponentGroup<? extends ViewModel> LJJIIZ() {
        return this.LIZ.LJJIIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final Long LJJIIZI(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return this.LIZ.LJJIIZI(aid);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final LiveData<Pair<Boolean, Boolean>> LJJIJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJJIJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final Boolean LJJIJIIJI(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return this.LIZ.LJJIJIIJI(aid);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJJIJIIJIL() {
        return this.LIZ.LJJIJIIJIL();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final List<BaseComponent<ViewModel>> LJJIJIL() {
        return this.LIZ.LJJIJIL();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final IPlayerManager LJJIJL(String shareId) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        return this.LIZ.LJJIJL(shareId);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final String LJJIJLIJ(C1025120cfr fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return this.LIZ.LJJIJLIJ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC205147159a LJJIL() {
        return this.LIZ.LJJIL();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final View LJJIZ(Context context) {
        return this.LIZ.LJJIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJJ(FragmentActivity fragmentActivity) {
        this.LIZ.LJJJ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJJJI() {
        return this.LIZ.LJJJI();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJJIL() {
        this.LIZ.LJJJIL();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJJJJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return this.LIZ.LJJJJ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJJJJI() {
        return this.LIZ.LJJJJI();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final C775940UPd LJJJJIZL(FragmentActivity activity, Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJJJJIZL(activity, aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final List<C1090570eNQ> LJJJJJ() {
        return this.LIZ.LJJJJJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final int LJJJJJL(FragmentActivity activity, Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJJJJJL(activity, aweme, eventType);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJJJL(FragmentActivity context, int i, int i2, float f, int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJJJJL(context, i, i2, f, i3);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJJJJLI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LJJJJLI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC927240a7z LJJJJLL() {
        return this.LIZ.LJJJJLL();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final List<LegoComponent> LJJJJZ() {
        return this.LIZ.LJJJJZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJJJZI(Fragment lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ.LJJJJZI(lifecycleOwner);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final List<C1090570eNQ> LJJJLIIL() {
        return this.LIZ.LJJJLIIL();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC20107513fC LJJJLL() {
        return this.LIZ.LJJJLL();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJJLZIJ(int i, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJJJLZIJ(i, activity);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final List<CommentEmoji> LJJJZ() {
        return this.LIZ.LJJJZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJL(IPlayerManager iPlayerManager, String shareId) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        this.LIZ.LJJL(iPlayerManager, shareId);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJJLI(String str) {
        return this.LIZ.LJJLI(str);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC205147159a LJJLIIIIJ() {
        return this.LIZ.LJJLIIIIJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final Boolean LJJLIIIJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJJLIIIJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC1023720cdb LJJLIIIJILLIZJL() {
        return this.LIZ.LJJLIIIJILLIZJL();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final List<Aweme> LJJLIIIJJI(List<? extends FollowFeed> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return this.LIZ.LJJLIIIJJI(list);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final View LJJLIIIJJIZ(int i, ViewGroup viewGroup, boolean z) {
        return this.LIZ.LJJLIIIJJIZ(i, viewGroup, z);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final View LJJLIIIJL(int i) {
        return this.LIZ.LJJLIIIJL(i);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final C0XL3 LJJLIIIJLJLI() {
        return this.LIZ.LJJLIIIJLJLI();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final List<BaseComponent<ViewModel>> LJJLIIIJLLLLLLLZ() {
        return this.LIZ.LJJLIIIJLLLLLLLZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC937550aOc LJJLIIJ() {
        return this.LIZ.LJJLIIJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJJLIL(Aweme aweme) {
        return this.LIZ.LJJLIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void pullUnReadSocialCount(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, boolean z, int i) {
        this.LIZ.pullUnReadSocialCount(iBDNetworkTagContextProvider, z, i);
    }
}
