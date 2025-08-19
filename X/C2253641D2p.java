package X;

import Y.ACListenerS2S3200000_48;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Pair;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.FamiliarRecommendServiceImpl;
import com.ss.android.ugc.aweme.feed.recommend.IRenameManager;
import com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService;
import com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D2p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253641D2p implements IFamiliarRecommendService {
    public static final C2253641D2p LIZIZ = new C2253641D2p();
    public final /* synthetic */ IFamiliarRecommendService LIZ;

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final List<RelationLabelUser> LIZIZ(List<User> userList) {
        Intrinsics.checkNotNullParameter(userList, "userList");
        return this.LIZ.LIZIZ(userList);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final C827630WRy LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZJ(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJII(Aweme aweme) {
        this.LIZ.LJII(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJIIIIZZ(String str) {
        this.LIZ.LJIIIIZZ(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final String LJIIIZ(Aweme aweme, boolean z) {
        return this.LIZ.LJIIIZ(aweme, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJIIJ(C2253531D2e param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.LJIIJ(param);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJIILIIL(Aweme aweme) {
        return this.LIZ.LJIILIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJIILJJIL(Aweme aweme, Map map) {
        this.LIZ.LJIILJJIL(aweme, map);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJIILL(Aweme aweme, String str, String str2, Map map) {
        this.LIZ.LJIILL(aweme, str, str2, map);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJIILLIIL(Aweme aweme, String str) {
        this.LIZ.LJIILLIIL(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final double LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJIJ(Aweme aweme, String str) {
        return this.LIZ.LJIJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJIJI(Aweme aweme, String str, String str2) {
        return this.LIZ.LJIJI(aweme, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJIJJ(String str, boolean z) {
        this.LIZ.LJIJJ(str, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJIJJLI(Aweme aweme, String str) {
        return this.LIZ.LJIJJLI(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final IFamiliarRecommendTagHandler LJIL(Context context, ViewGroup viewGroup) {
        return this.LIZ.LJIL(context, viewGroup);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final View LJJ(TemplateTagView rootView, ACListenerS2S3200000_48 clickListener) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return this.LIZ.LJJ(rootView, clickListener);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJI() {
        this.LIZ.LJJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJIFFI(Aweme aweme) {
        return this.LIZ.LJJIFFI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final View LJJII(Aweme aweme, ViewGroup rootView, String str, ACListenerS2S3200000_48 clickListener) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return this.LIZ.LJJII(aweme, rootView, str, clickListener);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final String LJJIII() {
        return this.LIZ.LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJIIJ(Aweme aweme, String str, String str2, String str3) {
        this.LIZ.LJJIIJ(aweme, str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJIIJZLJL() {
        return this.LIZ.LJJIIJZLJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJIIZ(C2253531D2e param, String recommendSource) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(recommendSource, "recommendSource");
        this.LIZ.LJJIIZ(param, recommendSource);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJIIZI(Aweme aweme, String str) {
        return this.LIZ.LJJIIZI(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final String LJJIJ(Aweme aweme) {
        return this.LIZ.LJJIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final IRenameManager LJJIJIIJI() {
        return this.LIZ.LJJIJIIJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJIJIIJIL(C2253531D2e param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.LJJIJIIJIL(param);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final C2253531D2e LJJIJIL(Aweme aweme, String enterFrom, String tabName, Map map) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        return this.LIZ.LJJIJIL(aweme, enterFrom, tabName, map);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJIJL(Aweme aweme) {
        return this.LIZ.LJJIJL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJIJLIJ(String uid, String str, String str2) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ.LJJIJLIJ(uid, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJIL(Aweme aweme) {
        return this.LIZ.LJJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJIZ(Aweme aweme, String str) {
        return this.LIZ.LJJIZ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJ(Aweme aweme, String str) {
        this.LIZ.LJJJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJI(Aweme aweme, String str, String str2) {
        this.LIZ.LJJJI(aweme, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJIL(View view) {
        this.LIZ.LJJJIL(view);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final Pair LJJJJ(int i, Aweme aweme) {
        return this.LIZ.LJJJJ(i, aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJJI(Aweme aweme) {
        this.LIZ.LJJJJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJJIZL(C2253531D2e param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.LJJJJIZL(param);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJJJJ(Aweme aweme) {
        return this.LIZ.LJJJJJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJJJL(String str, String source, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ.LJJJJJL(str, source, str2, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final InterfaceC922270Zzy LJJJJL() {
        return this.LIZ.LJJJJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJJLI(Context context, Aweme aweme, String enterFrom, String tabName, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ.LJJJJLI(context, aweme, enterFrom, tabName, map, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJJLL(Aweme aweme, QContext qContext, String str, String str2) {
        this.LIZ.LJJJJLL(aweme, qContext, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJJZ(Aweme aweme, String str, String str2, String str3) {
        this.LIZ.LJJJJZ(aweme, str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJJZI(Aweme aweme, User user) {
        this.LIZ.LJJJJZI(aweme, user);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJJLIIL() {
        return this.LIZ.LJJJLIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJJLL(Aweme aweme) {
        return this.LIZ.LJJJLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final int LJJJLZIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LJJJLZIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJJZ(Aweme aweme, String str) {
        return this.LIZ.LJJJZ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJL(Aweme aweme) {
        return this.LIZ.LJJL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLI(C1D34 param, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.LJJLI(param, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJLIIIIJ(long j) {
        return this.LIZ.LJJLIIIIJ(j);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJLIIIJ(Aweme aweme, String str) {
        return this.LIZ.LJJLIIIJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLIIIJILLIZJL(String actionType, String enterMethod) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ.LJJLIIIJILLIZJL(actionType, enterMethod);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJLIIIJJI(Aweme aweme, String str) {
        return this.LIZ.LJJLIIIJJI(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLIIIJJIZ(String str, String str2, String str3) {
        this.LIZ.LJJLIIIJJIZ(str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJLIIIJL() {
        return this.LIZ.LJJLIIIJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLIIIJLJLI(Aweme aweme) {
        this.LIZ.LJJLIIIJLJLI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLIIIJLLLLLLLZ(Aweme aweme, String event, String str, String str2) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ.LJJLIIIJLLLLLLLZ(aweme, event, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLIIJ(Context context, Aweme aweme, String previousPage, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.LIZ.LJJLIIJ(context, aweme, previousPage, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLIL(C2253531D2e param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.LJJLIL(param);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLJ(Aweme aweme) {
        this.LIZ.LJJLJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJLJLI() {
        return this.LIZ.LJJLJLI();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJLL(Aweme aweme) {
        return this.LIZ.LJJLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final String LJJZ(Aweme aweme) {
        return this.LIZ.LJJZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJZZI(Aweme aweme, String str) {
        return this.LIZ.LJJZZI(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJZZIII(Aweme aweme, String str, QContext qContext) {
        this.LIZ.LJJZZIII(aweme, str, qContext);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJL(Aweme aweme) {
        return this.LIZ.LJL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void setAwemeRead(Aweme aweme, String str) {
        this.LIZ.setAwemeRead(aweme, str);
    }

    public C2253641D2p() {
        IFamiliarRecommendService iFamiliarRecommendServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarRecommendService.class, false);
        if (serviceFromMap != null) {
            iFamiliarRecommendServiceLIZ = (IFamiliarRecommendService) serviceFromMap;
        } else {
            iFamiliarRecommendServiceLIZ = FamiliarRecommendServiceImpl.LIZ();
        }
        this.LIZ = iFamiliarRecommendServiceLIZ;
    }
}
