package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.following.qa.profile.QACardSubTitleApi;
import com.ss.android.ugc.aweme.following.qa.profile.QASubTitleResponse;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.19As, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21538319As implements InterfaceC19407610pb, InterfaceC19408910po {
    public boolean a;
    public String b;
    public Integer c;

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2) {
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj, CardReportEvent cardReportEvent) {
        return null;
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJ(C19408410pj c19408410pj, C19411410qD c19411410qD) {
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJI(C19408410pj c19408410pj, C19411410qD c19411410qD) {
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJII(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z) {
    }

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView) {
    }

    @Override // X.InterfaceC19408910po
    public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        String uid;
        User user = c19408410pj.LIZJ;
        Integer numValueOf = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (!C10W6.LJJ(uid)) {
            Pair[] pairArr = new Pair[1];
            User user2 = c19408410pj.LIZJ;
            if (user2 != null) {
                numValueOf = Integer.valueOf(user2.getFollowStatus());
            }
            pairArr[0] = TuplesKt.to("relation_tag", String.valueOf(numValueOf));
            c19408410pj.LJI = MapsKt__MapsKt.hashMapOf(pairArr);
        }
        iProfileCardEntryView.LIZJ(c19408410pj);
        LJIIJJI(iProfileCardEntryView, c19408410pj);
    }

    public final void LJIIJJI(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
            if (C10W6.LJJ(c19408410pj.LIZJ.getUid())) {
                String str = this.b;
                if (str != null) {
                    iProfileCardEntryView.LJIIIZ(str);
                }
                if (this.a) {
                    String string = iProfileCardEntryView.getContext().getString(R.string.__res_0x7f113242);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if ((!Keva.getRepo("ENTER_QA_SQUARE").getBoolean("keva_qa_bubble_has_shown", false)) && iProfileCardEntryView.LIZIZ(string)) {
                        Keva.getRepo("ENTER_QA_SQUARE").storeBoolean("keva_qa_bubble_has_shown", true);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, final IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        String uid;
        this.a = true;
        if (iProfileCardEntryView != null && fragmentActivity != null) {
            if (C10W6.LJJ(c19408410pj.LIZJ.getUid())) {
                long j = Keva.getRepo("ENTER_QA_SQUARE").getLong("keva_qa_enter_time", 0L);
                if ((j == 0 || System.currentTimeMillis() - j > 604800000) && (uid = c19408410pj.LIZJ.getUid()) != null) {
                    QACardSubTitleApi.LIZ.getClass();
                    Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ).create(QACardSubTitleApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    ((QACardSubTitleApi) objCreate).getEntranceSubTitle(uid).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<QASubTitleResponse>() { // from class: X.19At
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(QASubTitleResponse qASubTitleResponse) {
                            String subtitleText;
                            QASubTitleResponse t2 = qASubTitleResponse;
                            Intrinsics.checkNotNullParameter(t2, "t");
                            if (t2.status_code == 0 && (subtitleText = t2.getSubtitleText()) != null && !StringsKt__StringsKt.isBlank(subtitleText)) {
                                this.a.b = t2.getSubtitleText();
                                this.a.c = t2.getLandingTab();
                                iProfileCardEntryView.LJIIIZ(this.a.b);
                            }
                        }
                    });
                }
            } else {
                c19408410pj.LJI = MapsKt__MapsKt.hashMapOf(TuplesKt.to("relation_tag", String.valueOf(c19408410pj.LIZJ.getFollowStatus())));
            }
            LJIIJJI(iProfileCardEntryView, c19408410pj);
            return this;
        }
        return null;
    }

    @Override // X.InterfaceC19408910po
    public final boolean LJFF(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        String uid;
        CardEntry cardEntry;
        String string;
        CardEntry cardEntry2;
        User user;
        if (!AccountProxyService.userService().isLogin()) {
            if (fragmentActivity != null) {
                ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                loginParamBuilder.setActivity(fragmentActivity);
                loginParamBuilder.setEnterFrom("wenda_detail");
                loginParamBuilder.LJFF = true;
                loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.19Av
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                    public final void onResult(int i, int i2, Object obj) {
                    }
                });
                iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
            }
            return true;
        }
        String str = null;
        if (c19408410pj != null && (user = c19408410pj.LIZJ) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (C10W6.LJJ(uid)) {
            if (c19408410pj == null || (cardEntry2 = c19408410pj.LIZLLL) == null || (string = cardEntry2.subtitle) == null) {
                if (fragmentActivity != null) {
                    string = fragmentActivity.getString(R.string.__res_0x7f113241);
                } else {
                    string = null;
                }
            }
            this.b = string;
            Keva.getRepo("ENTER_QA_SQUARE").storeLong("keva_qa_enter_time", System.currentTimeMillis());
        }
        Integer num = this.c;
        if (num == null || num.intValue() != 1) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        if (c19408410pj != null && (cardEntry = c19408410pj.LIZLLL) != null) {
            str = cardEntry.gotoUrl;
        }
        sb.append(str);
        sb.append("&landing_type=fans_question");
        SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), StringBuilderCache.release(sb)).open();
        this.c = 0;
        return true;
    }

    @Override // X.InterfaceC19408910po
    public final void LJIIIZ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2, int i) {
        this.a = z2;
    }
}
