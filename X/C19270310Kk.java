package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.LongTouchListener;
import com.ss.android.ugc.aweme.profile.IProfileOutService;
import com.ss.android.ugc.aweme.profile.ProfileOutServiceImpl;
import com.ss.android.ugc.aweme.profile.api.ICollectOpenChildTabStatusHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.IUserPresenter;
import com.ss.android.ugc.aweme.setting.ui.BlackListActivity;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19270310Kk implements IProfileOutService {
    public static final C19270310Kk LIZIZ = new C19270310Kk();
    public final /* synthetic */ IProfileOutService LIZ = ProfileOutServiceImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final InterfaceC414170G5s LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final Boolean LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final Observable LJFF(int i, long j, long j2) {
        return this.LIZ.LJFF(i, j, j2);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJI(WeakHandler.IHandler weakHandler, User user, String str, Activity activity) {
        Intrinsics.checkNotNullParameter(weakHandler, "weakHandler");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJI(weakHandler, user, str, activity);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJII(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.LJII(msg);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final InterfaceC2252091Cya LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJIIIZ() {
        this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJIIJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.LJIIJ(msg);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJIIJJI(BlackListActivity blackListActivity, User user, WeakHandler weakHandler, C10WV c10wv, C10WW c10ww, C10WS c10ws) {
        this.LIZ.LJIIJJI(blackListActivity, user, weakHandler, c10wv, c10ww, c10ws);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJIIL() {
        this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final C0GBV LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final C10GZ LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final InterfaceC821610W4u LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final int LJIILLIIL(float f) {
        return this.LIZ.LJIILLIIL(f);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final Observable<C19252810Dr> LJIIZILJ(int i, long j, Long l, Long l2, String str) {
        return this.LIZ.LJIIZILJ(i, j, l, l2, str);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final boolean LJIJ(String aid, String authorId, String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LJIJ(aid, authorId, enterFrom, z);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final String LJIJI() {
        return this.LIZ.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final ICollectOpenChildTabStatusHelper LJIJJ() {
        return this.LIZ.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final InterfaceC819940VzJ LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final InterfaceC809000Vhf LJIL() {
        return this.LIZ.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final C0W0E LJJ() {
        return this.LIZ.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final ViewStub LJJI(View view) {
        return this.LIZ.LJJI(view);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJJIFFI(C1341180ktd bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.LIZ.LJJIFFI(bean);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final Fragment LJJII() {
        return this.LIZ.LJJII();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final IUserPresenter LJJIII() {
        return this.LIZ.LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final InterfaceC19398010o3 LJJIIJ() {
        return this.LIZ.LJJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final Fragment LJJIIJZLJL() {
        return this.LIZ.LJJIIJZLJL();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final Integer LJJIIZ(Throwable th) {
        return this.LIZ.LJJIIZ(th);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJJIIZI(Aweme aweme, String enterFrom, View view, LongTouchListener touchListener) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(touchListener, "touchListener");
        this.LIZ.LJJIIZI(aweme, enterFrom, view, touchListener);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJJIJ(String str) {
        this.LIZ.LJJIJ(str);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJJIJIIJI(Boolean bool) {
        this.LIZ.LJJIJIIJI(bool);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJJIJIIJIL(Function0<Unit> successAction) {
        Intrinsics.checkNotNullParameter(successAction, "successAction");
        this.LIZ.LJJIJIIJIL(successAction);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final C108C LJJIJIL() {
        return this.LIZ.LJJIJIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final RecyclerView.ItemDecoration LJJIJL(int i) {
        return this.LIZ.LJJIJL(i);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final Fragment LJJIJLIJ() {
        return this.LIZ.LJJIJLIJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final String LJJIL() {
        return this.LIZ.LJJIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final InterfaceC1340080krr LJJIZ() {
        return this.LIZ.LJJIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final boolean LJJJ(int i, int i2, Aweme aweme, String aid, String enterFrom, boolean z, String str, InterfaceC1340780ksz interfaceC1340780ksz, Bundle bundle) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LJJJ(i, i2, aweme, aid, enterFrom, z, str, interfaceC1340780ksz, bundle);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJJJI(Context context) {
        this.LIZ.LJJJI(context);
    }
}
