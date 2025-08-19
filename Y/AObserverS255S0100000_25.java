package Y;

import X.AbstractC21647719h2;
import X.C1009150cG6;
import X.C1132980fTp;
import X.C1132990fTq;
import X.C1133560fUl;
import X.C1134430fWA;
import X.C1140330ffg;
import X.C1140340ffh;
import X.C1140370ffk;
import X.C1141290fhE;
import X.C1141450fhU;
import X.C1146540fph;
import X.C779860Ubl;
import X.C961460b1B;
import X.C992003nX;
import X.C992703ne;
import X.InterfaceC1129440fO7;
import X.InterfaceC1132230fSc;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent;
import com.ss.android.ugc.aweme.friend_video_share.feed.FriendVideoShareDetailFeedBottomPresenter;
import com.ss.android.ugc.aweme.friend_video_share.feed.FriendVideoShareFeedComponent;
import com.ss.android.ugc.aweme.friend_video_share.feed.FriendVideoShareFeedParams;
import com.ss.android.ugc.aweme.share_fission.feed.activity.ShareFissionFeedActivity;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter;
import com.ss.android.ugc.pendant_base.playlet_incentive.PlayletCenterHidePendantComponent;
import com.ss.android.ugc.pendant_base.playlet_incentive.PlayletInnerAdComponent;
import com.ss.android.ugc.pendant_base.playlet_tab.PlayletTabCountDownComponent;
import com.ss.android.ugc.pendant_base.playlet_tab.PlayletTabPendantComponent;
import com.ss.android.ugc.pendant_base.quick.ecom.EcomPendantImpl;
import io.reactivex.disposables.Disposable;
import java.net.URLEncoder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public class AObserverS255S0100000_25 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
        }
    }

    public AObserverS255S0100000_25(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$14(AObserverS255S0100000_25 aObserverS255S0100000_25, Object obj) {
        ((Number) obj).intValue();
        ((C1146540fph) aObserverS255S0100000_25.l0).getClass();
        ((C1146540fph) aObserverS255S0100000_25.l0).LIZJ();
    }

    public static final void onChanged$15(AObserverS255S0100000_25 aObserverS255S0100000_25, Object obj) {
        ((Number) obj).intValue();
        ((C1146540fph) aObserverS255S0100000_25.l0).getClass();
        ((C1146540fph) aObserverS255S0100000_25.l0).LIZJ();
    }

    public static final void onChanged$3(AObserverS255S0100000_25 aObserverS255S0100000_25, Object obj) {
        C1140340ffh info = (C1140340ffh) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        FriendVideoShareFeedComponent friendVideoShareFeedComponent = (FriendVideoShareFeedComponent) aObserverS255S0100000_25.l0;
        friendVideoShareFeedComponent.k = info;
        if (friendVideoShareFeedComponent.l) {
            friendVideoShareFeedComponent.LJJZ(info);
        }
    }

    public static final void onChanged$7(AObserverS255S0100000_25 aObserverS255S0100000_25, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1009150cG6 c1009150cG6 = ((C1141450fhU) aObserverS255S0100000_25.l0).b;
        if (c1009150cG6 != null) {
            c1009150cG6.nf(false);
        }
    }

    public static final void onChanged$8(AObserverS255S0100000_25 aObserverS255S0100000_25, Object obj) {
        ((Boolean) obj).booleanValue();
        C1009150cG6 c1009150cG6 = ((C1141450fhU) aObserverS255S0100000_25.l0).b;
        if (c1009150cG6 != null) {
            C992703ne c992703ne = ShareFissionFeedVM.s;
            c1009150cG6.cW(true);
        }
        C992703ne c992703ne2 = ShareFissionFeedVM.s;
    }

    public static final void onChanged$12(AObserverS255S0100000_25 aObserverS255S0100000_25, Object obj) {
        String strCurrentShowTab;
        ((Number) obj).intValue();
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab(true);
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_playlet_stream")) {
            ((PlayletTabCountDownComponent) aObserverS255S0100000_25.l0).j = "homepage_playlet_stream";
            C1133560fUl.LIZ.setValue(Boolean.TRUE);
        } else {
            PlayletTabCountDownComponent playletTabCountDownComponent = (PlayletTabCountDownComponent) aObserverS255S0100000_25.l0;
            if (Intrinsics.areEqual(playletTabCountDownComponent.j, "homepage_playlet_stream")) {
                playletTabCountDownComponent.j = strCurrentShowTab;
            }
            C1133560fUl.LIZ.setValue(Boolean.FALSE);
        }
    }

    public static final void onChanged$5(AObserverS255S0100000_25 aObserverS255S0100000_25, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((ShareFissionFeedActivity) aObserverS255S0100000_25.l0).isFinishing() && !((ShareFissionFeedActivity) aObserverS255S0100000_25.l0).isDestroyed()) {
            ((ShareFissionFeedActivity) aObserverS255S0100000_25.l0).finish();
        }
    }

    public static final void onChanged$6(AObserverS255S0100000_25 aObserverS255S0100000_25, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe disableFeedScroll, value=");
        sb.append(zBooleanValue);
        ALog.i("ShareFissionFeedRootPresenter", StringBuilderCache.release(sb));
        C1009150cG6 c1009150cG6 = ((C1141450fhU) aObserverS255S0100000_25.l0).b;
        if (c1009150cG6 != null) {
            c1009150cG6.cW(zBooleanValue);
        }
    }

    public static final void onChanged$9(AObserverS255S0100000_25 aObserverS255S0100000_25, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((NormalizedPendantAdapter) aObserverS255S0100000_25.l0).LLI("playlet_hand_award", null);
            NormalizedPendantAdapter normalizedPendantAdapter = (NormalizedPendantAdapter) aObserverS255S0100000_25.l0;
            Disposable disposable = normalizedPendantAdapter.k;
            if (disposable != null) {
                disposable.dispose();
            }
            normalizedPendantAdapter.k = null;
            Disposable disposable2 = normalizedPendantAdapter.l;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            normalizedPendantAdapter.l = null;
        }
    }

    public static final void onChanged$0(AObserverS255S0100000_25 aObserverS255S0100000_25, Object obj) {
        AbstractC21647719h2 abstractC21647719h2;
        DetailActivity detailActivity = (DetailActivity) aObserverS255S0100000_25.l0;
        detailActivity.getClass();
        IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
        if (iVideoPendantLIZIZ != null && (abstractC21647719h2 = detailActivity.r) != null) {
            if (abstractC21647719h2.isCurrentPager("page_profile")) {
                iVideoPendantLIZIZ.hidePendant(false, false);
                iVideoPendantLIZIZ.mobPendantVisible(false, "user_home_page", detailActivity);
                return;
            } else if (EcomPendantImpl.LJIIL().LIZ(detailActivity.LJJLIIIJJI())) {
                EcomPendantImpl.LJIIL().LJ();
                return;
            } else {
                iVideoPendantLIZIZ.showPendant(false, false);
                iVideoPendantLIZIZ.mobPendantVisible(true, "video_detail", detailActivity);
                return;
            }
        }
        ALog.d("DetailActivity", "observePageSelected, pendant=null || stateManager=null");
    }

    public static final void onChanged$10(AObserverS255S0100000_25 aObserverS255S0100000_25, Object obj) {
        float currentCount;
        long totalCount;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1134430fWA.LIZ.getClass();
        if (C1134430fWA.LIZJ) {
            if (zBooleanValue) {
                if (((PlayletInnerAdComponent) aObserverS255S0100000_25.l0).k > 0 && !Intrinsics.areEqual(C1134430fWA.LJJI.peek(), "disable")) {
                    InterfaceC1129440fO7 interfaceC1129440fO7 = ((PlayletInnerAdComponent) aObserverS255S0100000_25.l0).j;
                    if (interfaceC1129440fO7 != null) {
                        currentCount = interfaceC1129440fO7.getCurrentCount();
                    } else {
                        currentCount = 0.0f;
                    }
                    InterfaceC1129440fO7 interfaceC1129440fO72 = ((PlayletInnerAdComponent) aObserverS255S0100000_25.l0).j;
                    if (interfaceC1129440fO72 != null) {
                        totalCount = interfaceC1129440fO72.getTotalCount();
                    } else {
                        totalCount = 0;
                    }
                    ((PlayletInnerAdComponent) aObserverS255S0100000_25.l0).LJJZ((totalCount - currentCount) / r1.k);
                    ((PlayletInnerAdComponent) aObserverS255S0100000_25.l0).k = 0;
                    return;
                }
                return;
            }
            ((PlayletInnerAdComponent) aObserverS255S0100000_25.l0).LJJZ(1.0f);
        }
    }

    public static final void onChanged$11(AObserverS255S0100000_25 aObserverS255S0100000_25, Object obj) {
        InterfaceC1132230fSc interfaceC1132230fSc;
        C1132990fTq c1132990fTqLLLZI;
        C1132980fTp c1132980fTpLIZJ;
        String strLIZIZ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((PlayletCenterHidePendantComponent) aObserverS255S0100000_25.l0).getClass();
        GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
        InterfaceC1132230fSc interfaceC1132230fSc2 = (InterfaceC1132230fSc) goldPendantService.query(InterfaceC1132230fSc.class);
        boolean z = false;
        if (interfaceC1132230fSc2 != null && (c1132990fTqLLLZI = interfaceC1132230fSc2.LLLZI()) != null && (c1132980fTpLIZJ = c1132990fTqLLLZI.LIZJ()) != null && (strLIZIZ = c1132980fTpLIZJ.LIZIZ()) != null && StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) "playlet", false, 2, (Object) null)) {
            z = true;
        }
        String str = ((PlayletCenterHidePendantComponent) aObserverS255S0100000_25.l0).k;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHidePlayletCapsule:");
        sb.append(z);
        sb.append(", value:");
        sb.append(zBooleanValue);
        C779860Ubl.LIZJ(str, StringBuilderCache.release(sb));
        if (!zBooleanValue && z && (interfaceC1132230fSc = (InterfaceC1132230fSc) goldPendantService.query(InterfaceC1132230fSc.class)) != null) {
            interfaceC1132230fSc.LJIJI(null);
        }
    }

    public static final void onChanged$13(AObserverS255S0100000_25 aObserverS255S0100000_25, Object obj) {
        String strCurrentShowTab;
        ((Number) obj).intValue();
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        String strCurrentShowTab2 = null;
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab(true);
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_playlet_stream")) {
            ((PlayletTabPendantComponent) aObserverS255S0100000_25.l0).l = "homepage_playlet_stream";
            if (!PlayletTabPendantComponent.p) {
                ((PlayletTabPendantComponent) aObserverS255S0100000_25.l0).LJJZ();
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(((PlayletTabPendantComponent) aObserverS255S0100000_25.l0).l, "homepage_playlet_stream")) {
            return;
        }
        PlayletTabPendantComponent playletTabPendantComponent = (PlayletTabPendantComponent) aObserverS255S0100000_25.l0;
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 != null) {
            strCurrentShowTab2 = topTabAbility2.currentShowTab(true);
        }
        playletTabPendantComponent.l = strCurrentShowTab2;
        Disposable disposable = ((PlayletTabPendantComponent) aObserverS255S0100000_25.l0).k;
        if (disposable == null) {
            return;
        }
        disposable.dispose();
    }

    public static final void onChanged$1(AObserverS255S0100000_25 aObserverS255S0100000_25, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it, "PUBLISH")) {
            ALog.i("PadPIPComponent", "enter publish page, return");
            return;
        }
        boolean zLLI = ((PadPIPComponent) aObserverS255S0100000_25.l0).LLI(it);
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        if (((PadPIPComponent) aObserverS255S0100000_25.l0).LLII() && ((PadPIPComponent) aObserverS255S0100000_25.l0).H && !Intrinsics.areEqual(it, "HOME") && !zLLI && zIsLogin) {
            ALog.i("PadPIPComponent", "click bottom tab, try show float win");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomTabClick, currentShowTab: ");
        sb.append(((PadPIPComponent) aObserverS255S0100000_25.l0).G);
        sb.append(", isFromHomeBottomTab: ");
        sb.append(((PadPIPComponent) aObserverS255S0100000_25.l0).H);
        sb.append("clickTab: ");
        sb.append(it);
        sb.append(", isInFeedFamiliar: ");
        sb.append(zLLI);
        sb.append(", isLogin: ");
        sb.append(zIsLogin);
        ALog.i("PadPIPComponent", StringBuilderCache.release(sb));
        ((PadPIPComponent) aObserverS255S0100000_25.l0).H = Intrinsics.areEqual(it, "HOME");
    }

    public static final void onChanged$2(AObserverS255S0100000_25 aObserverS255S0100000_25, Object obj) {
        String strLIZIZ;
        String strLIZJ;
        C1140370ffk c1140370ffkLIZ;
        C1140370ffk c1140370ffkLIZ2;
        C1140370ffk c1140370ffkLIZ3;
        C1140340ffh info = (C1140340ffh) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) ((FriendVideoShareDetailFeedBottomPresenter) aObserverS255S0100000_25.l0).getQuery().find(R.id.jlb).viewNullable();
        C1140330ffg c1140330ffg = info.LIZ;
        String strLIZ = null;
        if (c1140330ffg != null && (c1140370ffkLIZ3 = c1140330ffg.LIZ()) != null) {
            strLIZIZ = c1140370ffkLIZ3.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C1141290fhE.LIZ("friend_video_share", simpleDraweeView, strLIZIZ, null);
        SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) ((FriendVideoShareDetailFeedBottomPresenter) aObserverS255S0100000_25.l0).getQuery().find(R.id.jlc).viewNullable();
        C1140330ffg c1140330ffg2 = info.LIZ;
        if (c1140330ffg2 != null && (c1140370ffkLIZ2 = c1140330ffg2.LIZ()) != null) {
            strLIZJ = c1140370ffkLIZ2.LIZJ();
        } else {
            strLIZJ = null;
        }
        C1141290fhE.LIZ("friend_video_share", simpleDraweeView2, strLIZJ, null);
        TextView textView = (TextView) ((FriendVideoShareDetailFeedBottomPresenter) aObserverS255S0100000_25.l0).getQuery().find(R.id.jld).viewNullable();
        if (textView != null) {
            C1140330ffg c1140330ffg3 = info.LIZ;
            if (c1140330ffg3 != null && (c1140370ffkLIZ = c1140330ffg3.LIZ()) != null) {
                strLIZ = c1140370ffkLIZ.LIZ();
            }
            textView.setText(strLIZ);
        }
    }

    public static final void onChanged$4(AObserverS255S0100000_25 aObserverS255S0100000_25, Object obj) {
        C961460b1B err = (C961460b1B) obj;
        Intrinsics.checkNotNullParameter(err, "err");
        FriendVideoShareFeedComponent friendVideoShareFeedComponent = (FriendVideoShareFeedComponent) aObserverS255S0100000_25.l0;
        friendVideoShareFeedComponent.getClass();
        try {
            FragmentActivity activity = friendVideoShareFeedComponent.j.getActivity();
            String fallbackSchema = ((FriendVideoShareFeedParams) friendVideoShareFeedComponent.j.LJJIL()).getFallbackSchema();
            if (fallbackSchema != null && fallbackSchema.length() != 0) {
                if (err.LIZ != null) {
                    fallbackSchema = fallbackSchema + "&err_no=" + err.LIZ;
                }
                String str = err.LIZIZ;
                if (str != null && str.length() != 0) {
                    fallbackSchema = fallbackSchema + "&err_tips=" + URLEncoder.encode(err.LIZIZ, "UTF-8") + '}';
                }
                SmartRouter.buildRoute(activity, fallbackSchema).open();
            }
            friendVideoShareFeedComponent.j.LIZIZ().LIZ(false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.friend_video_share.f.FriendVideoShareFeedComponent", "handleVisitError", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("FriendVideoShareFeedComponent", "handleVisitError err=" + th);
        }
    }

    public AObserverS255S0100000_25(C1141450fhU c1141450fhU, C992003nX c992003nX, int i) {
        this.$t = i;
        this.l0 = c1141450fhU;
    }
}
