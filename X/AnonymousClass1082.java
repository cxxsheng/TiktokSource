package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.SchoolViewModel;
import com.ss.android.ugc.aweme.profile.model.SelectedLocationViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.1082, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1082 implements C108Q, IAccountUserService.IAccountUserChangeListener {
    public final AbsFragment a;
    public final DmtStatusView b;
    public final int c;
    public final int d;
    public final User e;
    public final C819580Vyj f;
    public final UserPresenter g;
    public String h;
    public AvatarUri i;
    public String j;
    public List<String> k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f3861m;
    public String n;
    public final AvatarPresenter o;
    public final SelectedLocationViewModel p;
    public final C192355107a q;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "ProfileEditCommitter";
    }

    @Override // X.C108Q
    public final /* synthetic */ void onAllUpdateFinish(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    public final void LJFF() {
        C1327970kYK c1327970kYKLIZJ = C1327970kYK.LIZJ(this.p.Zk1());
        if (c1327970kYKLIZJ == null) {
            return;
        }
        this.b.showLoading();
        this.e.setIsoCountryCode(c1327970kYKLIZJ.LIZ);
        this.e.setCountry(c1327970kYKLIZJ.LIZLLL.getCountry());
        this.e.setProvince(c1327970kYKLIZJ.LIZLLL.getProvince());
        this.e.setCityName(c1327970kYKLIZJ.LIZLLL.getCity());
        this.e.setDistrict(c1327970kYKLIZJ.LIZLLL.getDistrict());
        this.e.setHideCity(c1327970kYKLIZJ.LIZIZ);
        this.h = "retry_save_location";
        this.g.updateLocation(c1327970kYKLIZJ.LIZ, c1327970kYKLIZJ.LIZLLL.getCountry(), c1327970kYKLIZJ.LIZLLL.getProvince(), c1327970kYKLIZJ.LIZLLL.getCity(), c1327970kYKLIZJ.LIZLLL.getDistrict(), c1327970kYKLIZJ.LIZJ, c1327970kYKLIZJ.LIZIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.e
            java.lang.String r3 = r0.getBirthday()
            if (r3 != 0) goto L9
            return
        L9:
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.e
            int r2 = r0.getBirthdayHideLevel()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r1 = r0.getCurUser()
            int r0 = r1.getBirthdayHideLevel()
            if (r2 != r0) goto L27
            java.lang.String r0 = r1.getBirthday()
            boolean r0 = android.text.TextUtils.equals(r3, r0)
            if (r0 != 0) goto L92
        L27:
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r0 = "-"
            r1.<init>(r0)
            r5 = 0
            java.util.List r4 = r1.split(r3, r5)
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L6a
            int r0 = r4.size()
            java.util.ListIterator r1 = r4.listIterator(r0)
        L41:
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto L6a
            java.lang.Object r0 = r1.previous()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 == 0) goto L41
            int r0 = r1.nextIndex()
            int r0 = r0 + 1
            java.util.List r1 = kotlin.collections.CollectionsKt.take(r4, r0)
        L5d:
            java.lang.String[] r0 = new java.lang.String[r5]
            java.lang.Object[] r0 = r1.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            int r1 = r0.length
            r0 = 3
            if (r1 != r0) goto L92
            goto L6f
        L6a:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            goto L5d
        L6f:
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r6.b     // Catch: java.lang.NumberFormatException -> L82
            r0.showLoading()     // Catch: java.lang.NumberFormatException -> L82
            java.lang.String r0 = "birthday"
            r6.h = r0     // Catch: java.lang.NumberFormatException -> L82
            com.ss.android.ugc.aweme.profile.presenter.UserPresenter r1 = r6.g     // Catch: java.lang.NumberFormatException -> L82
            java.lang.String r0 = LIZ(r3)     // Catch: java.lang.NumberFormatException -> L82
            r1.updateBirthday(r0, r2)     // Catch: java.lang.NumberFormatException -> L82
            return
        L82:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pr.edi.fra.pro174"
            java.lang.String r2 = "sabir"
            java.lang.String r1 = "java/lang/NumberFormatException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return
        L92:
            X.0Vyj r1 = r6.f
            java.lang.String r0 = ""
            r1.LIZIZ = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1082.LIZLLL():void");
    }

    public final void LIZJ() {
        String str;
        String str2;
        String str3;
        AvatarUri avatarUri;
        String str4;
        String str5;
        String str6 = this.h;
        if (str6 == null) {
            return;
        }
        switch (str6.hashCode()) {
            case -2084946265:
                str = "school_visible";
                break;
            case -1570731401:
                str = "language_change";
                break;
            case -1526868663:
                str = "birthday_hide_level";
                break;
            case -1401557392:
                str = "iso_country_code";
                break;
            case -1249512767:
                if (!str6.equals("gender") || (str5 = this.n) == null) {
                    return;
                }
                LJ(str5);
                return;
            case -1183798516:
                str = "ins_id";
                break;
            case -1029635601:
                str = "show_gender_strategy";
                break;
            case -987485392:
                str = "province";
                break;
            case -982768848:
                str = "poi_id";
                break;
            case -916679256:
                str = "allow_status";
                break;
            case -906277200:
                str = "secret";
                break;
            case -708532170:
                str = "enroll_year";
                break;
            case -538310583:
                if (!str6.equals("unique_id") || (str4 = this.l) == null) {
                    return;
                }
                LJIIIIZZ(str4);
                return;
            case -402824826:
                if (!str6.equals("avatar_uri") || (avatarUri = this.i) == null) {
                    return;
                }
                this.h = "avatar_uri";
                this.i = avatarUri;
                this.g.updateAvatar(avatarUri);
                return;
            case -290756696:
                str = "education";
                break;
            case -173892896:
                if (!str6.equals("retry_save_location")) {
                    return;
                }
                LJFF();
                return;
            case 3053931:
                str = "city";
                break;
            case 70690926:
                if (!str6.equals("nickname") || (str3 = this.j) == null) {
                    return;
                }
                LJI(str3, this.k);
                return;
            case 150393210:
                str = "is_binded_weibo";
                break;
            case 236699154:
                str = "hide_location";
                break;
            case 288961422:
                str = "district";
                break;
            case 452409395:
                str = "college_name";
                break;
            case 957831062:
                str = "country";
                break;
            case 1069376125:
                if (!str6.equals("birthday")) {
                    return;
                }
                LIZLLL();
                return;
            case 1073584312:
                if (!str6.equals("signature") || (str2 = this.f3861m) == null) {
                    return;
                }
                LJII(this, str2);
                return;
            case 1327489142:
                str = "school_name";
                break;
            case 1327691045:
                str = "school_type";
                break;
            case 1341965731:
                str = "cover_source";
                break;
            case 1980077284:
                str = "cover_uri";
                break;
            default:
                return;
        }
        str6.equals(str);
    }

    public final String LIZIZ(int i) {
        String string = this.b.getContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final int LJIIIIZZ(String id) {
        String shortId;
        Intrinsics.checkNotNullParameter(id, "id");
        User curUser = AccountProxyService.userService().getCurUser();
        String uniqueId = curUser.getUniqueId();
        if (uniqueId != null && uniqueId.length() != 0) {
            shortId = curUser.getUniqueId();
        } else {
            shortId = curUser.getShortId();
        }
        if (!Intrinsics.areEqual(id, shortId)) {
            if (C1147660frV.LIZ(this.b.getContext(), id)) {
                this.h = "unique_id";
                this.l = id;
                this.g.updateUserId(id);
                this.b.showLoading();
                this.e.setUniqueId(id);
                return this.c;
            }
            this.b.setVisibility(8);
            this.f.LJFF = "";
            return this.d;
        }
        this.f.LJFF = "";
        return 0;
    }

    public static String LIZ(String str) {
        List listEmptyList;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        List<String> listSplit = new Regex(Constants.ACCEPT_TIME_SEPARATOR_SERVER).split(str, 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        if (strArr.length == 3) {
            String str2 = String.format(Locale.CHINA, "%04d-%s-%s", Arrays.copyOf(new Object[]{Integer.valueOf(Integer.parseInt(strArr[0])), strArr[1], strArr[2]}, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        throw new NumberFormatException("Date format as year-month-day");
    }

    public final boolean LJ(String gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        if (!Intrinsics.areEqual(gender, "") && !Intrinsics.areEqual(gender, LIZIZ(R.string.__res_0x7f1135da))) {
            this.h = "gender";
            this.n = gender;
            if (Intrinsics.areEqual(gender, LIZIZ(R.string.__res_0x7f1160e2))) {
                this.g.updateGender(AccountProxyService.userService().getCurUser().getGender(), 1);
                this.b.showLoading();
                this.e.setShowGenderStrategy(1);
                this.e.setGender(AccountProxyService.userService().getCurUser().getGender());
            } else if (Intrinsics.areEqual(gender, LIZIZ(R.string.__res_0x7f11566b))) {
                this.g.updateGender(1, 0);
                this.b.showLoading();
                this.e.setShowGenderStrategy(0);
                this.e.setGender(1);
            } else if (Intrinsics.areEqual(gender, LIZIZ(R.string.__res_0x7f113068))) {
                this.g.updateGender(2, 0);
                this.b.showLoading();
                this.e.setShowGenderStrategy(0);
                this.e.setGender(2);
            }
            this.f.LIZLLL = "";
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        this.q.j.postValue(newUser);
    }

    @Override // X.C108Q
    public final void onHitIllegalMsg(String str, boolean z) {
        if (!this.a.isViewValid()) {
            return;
        }
        this.b.setVisibility(8);
    }

    public final void LJI(String nickname, List list) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        if (!C05P3.LIZ(nickname)) {
            DmtToast.makeNeutralToast(this.b.getContext(), R.string.__res_0x7f116fd4).show();
            this.b.setVisibility(8);
            return;
        }
        if (!Intrinsics.areEqual(nickname, AccountProxyService.userService().getCurUser().getNickname())) {
            this.h = "nickname";
            this.j = nickname;
            if (list != null && !list.isEmpty()) {
                this.k = list;
                this.g.updateNickNameWithSupplementary(nickname, list);
            } else {
                this.g.updateNickName(nickname);
            }
            this.b.showLoading();
            this.e.setNickname(nickname);
            return;
        }
        this.f.LIZ = "";
    }

    @Override // X.C108Q
    public final void onUserUpdateFailed(final Exception e, final int i) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.a.isViewValid()) {
            return;
        }
        if (i == 2 && C1329300kaT.LIZIZ) {
            EventBusWrapper.post(new C1396490mKq(false, LIZIZ(R.string.__res_0x7f1170f7)));
        }
        if (!TwiceVerifyManager.LIZIZ().LIZ(this.a.requireActivity(), e, new SingleObserver<String>() { // from class: X.1084
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(String t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                this.a.LIZJ();
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable ignore) {
                Intrinsics.checkNotNullParameter(ignore, "ignore");
                if (i == 2) {
                    this.a.g.showUpdateSignatureToast(false, e);
                }
                FragmentActivity activity = this.a.a.getActivity();
                if (activity != null) {
                    DmtToast.makeNeutralToast(activity, R.string.__res_0x7f1170f7).show();
                }
            }
        })) {
            this.q.h.postValue(new C1758860vlJ(i, e));
            FragmentActivity activity = this.a.getActivity();
            if (activity != null && i != 116 && i != 2) {
                C819590Vyk.LJFF(activity, e, R.string.__res_0x7f1170f7);
            }
        }
        this.b.setVisibility(8);
    }

    public static void LJII(AnonymousClass1082 anonymousClass1082, String signature) {
        int i;
        boolean z;
        anonymousClass1082.getClass();
        Intrinsics.checkNotNullParameter(signature, "signature");
        User curUser = AccountProxyService.userService().getCurUser();
        List<TextExtraStruct> signatureExtraList = curUser.getSignatureExtraList();
        if (signatureExtraList == null) {
            signatureExtraList = new ArrayList<>();
        }
        if (!C541710L6g.LIZJ(signature, curUser.getSignature(), signatureExtraList, new ArrayList())) {
            int length = signature.length() - 1;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length) {
                if (!z2) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) signature.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i2++;
                    }
                } else if (!z) {
                    break;
                } else {
                    length--;
                }
            }
            String string = signature.subSequence(i2, length + 1).toString();
            int length2 = string.length() - 1;
            if (length2 >= 0 && string.charAt(length2) == '\n') {
                string = string.substring(0, length2);
                Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
            }
            anonymousClass1082.h = "signature";
            anonymousClass1082.f3861m = string;
            anonymousClass1082.g.updateSignature(string, null);
            anonymousClass1082.b.showLoading();
            return;
        }
        if (C1329300kaT.LIZIZ) {
            EventBusWrapper.post(new C1396490mKq(false, ""));
        }
        anonymousClass1082.f.LJ = null;
    }

    public AnonymousClass1082(AbsFragment fragment, DmtStatusView mDmtStatusView, SmartAvatarBorderView mHeaderImage) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mDmtStatusView, "mDmtStatusView");
        Intrinsics.checkNotNullParameter(mHeaderImage, "mHeaderImage");
        this.a = fragment;
        this.b = mDmtStatusView;
        this.c = 1;
        this.d = 2;
        this.e = new User();
        this.f = new C819580Vyj();
        UserPresenter userPresenter = new UserPresenter(1);
        this.g = userPresenter;
        this.h = "";
        this.o = new AvatarPresenter();
        this.p = (SelectedLocationViewModel) ViewModelProviders.of(fragment.requireActivity()).get(SelectedLocationViewModel.class);
        ViewModelProviders.of(fragment.requireActivity()).get(SchoolViewModel.class);
        this.q = (C192355107a) ViewModelProviders.of(fragment.requireActivity()).get(C192355107a.class);
        userPresenter.bindView(this);
        fragment.getViewLifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1085
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.g.bindView(null);
            }
        });
        AccountProxyService.userService().addUserChangeListener(this);
    }

    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String str, boolean z, int i2) {
        if (!this.a.isViewValid()) {
            return;
        }
        this.b.setVisibility(8);
        this.q.g.setValue(new C192379107y(i2, user, str, z, i));
    }
}
