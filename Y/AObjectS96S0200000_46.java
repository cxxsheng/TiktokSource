package Y;

import X.AbstractC2194381Anh;
import X.C0MRZ;
import X.C1230240i0h;
import X.C1AZ8;
import X.C1AZ9;
import X.C1BGL;
import X.C1BNM;
import X.C2206131BFw;
import X.C2206141BFx;
import X.C2206801BIl;
import X.C2207051BJk;
import X.C2397141Ilx;
import X.C774280UIt;
import X.C774290UIu;
import X.InterfaceC2199501Avx;
import X.InterfaceC2207861BMn;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFloatPlayerExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2TopHeaderRefactor;
import com.ss.android.ugc.aweme.c2feed.helper.C2FrameworkHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2recommend.component.feed.C2PinchEntranceComponent;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EnterAnimationExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchEntranceConfigExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedEntryDisableHardAdExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.custom.CustomPlayerViewModel;
import com.ss.android.ugc.aweme.custom.MDCustomFragment;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.exp.C2RecResumePlayInversionExp;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.api.FeedC2RecommendService;
import com.ss.android.ugc.aweme.feed.helper.C2TabChangeHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.tab.FollowHomeTab;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketChatViewModel;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferReceiveViewModel;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferSendViewModel;
import com.ss.android.ugc.aweme.music.service.IMusicAbilityService;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.pinch.quick.presenter.ShrinkPinchPresenter;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardState;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class AObjectS96S0200000_46 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onChanged$0(AObjectS96S0200000_46 aObjectS96S0200000_46, Object obj) {
        if (((Boolean) ((Triple) obj).getSecond()).booleanValue()) {
            ((C2PinchEntranceComponent) aObjectS96S0200000_46.l0).v = ((IPinchViewModel) aObjectS96S0200000_46.l1).Eg1();
            C2PinchEntranceComponent c2PinchEntranceComponent = (C2PinchEntranceComponent) aObjectS96S0200000_46.l0;
            c2PinchEntranceComponent.f8827m = c2PinchEntranceComponent.a.feedDataContext().getCurrentItem();
            ((C2PinchEntranceComponent) aObjectS96S0200000_46.l0).LJL(false);
            ((C2PinchEntranceComponent) aObjectS96S0200000_46.l0).u = false;
        }
    }

    public static final void onChanged$3(AObjectS96S0200000_46 aObjectS96S0200000_46, Object obj) {
        Integer num = (Integer) obj;
        if (((FollowHomeTab) aObjectS96S0200000_46.l0).b.LJIJ(true)) {
            Context context = ((C1BNM) aObjectS96S0200000_46.l1).LIZIZ;
            if ((context instanceof FragmentActivity) && num != null) {
                C2397141Ilx c2397141Ilx = C2397141Ilx.LIZIZ;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                c2397141Ilx.LJJJLZIJ(num.intValue(), (FragmentActivity) context);
            }
        }
    }

    public static final void onChanged$4(AObjectS96S0200000_46 aObjectS96S0200000_46, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((LoadingDialog) aObjectS96S0200000_46.l0);
        } else {
            ((LoadingDialog) aObjectS96S0200000_46.l0).dismiss();
            ((RedPacketChatViewModel) aObjectS96S0200000_46.l1).al1().removeObserver(aObjectS96S0200000_46);
        }
    }

    public static final void onChanged$5(AObjectS96S0200000_46 aObjectS96S0200000_46, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C0MRZ.LIZ("TransferService", "TransferService getTransferInfo: showLoading");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((LoadingDialog) aObjectS96S0200000_46.l0);
            ((LoadingDialog) aObjectS96S0200000_46.l0).showLoading();
        } else {
            C0MRZ.LIZ("TransferService", "TransferService getTransferInfo: hideLoading");
            ((LoadingDialog) aObjectS96S0200000_46.l0).dismiss();
            ((LiveData) ((TransferSendViewModel) aObjectS96S0200000_46.l1).f.getValue()).removeObserver(aObjectS96S0200000_46);
        }
    }

    public static final void onChanged$6(AObjectS96S0200000_46 aObjectS96S0200000_46, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C0MRZ.LIZ("TransferOpenUtils", "TransferOpenUtils getTransferDetail: showLoading");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((LoadingDialog) aObjectS96S0200000_46.l0);
            ((LoadingDialog) aObjectS96S0200000_46.l0).showLoading();
        } else {
            C0MRZ.LIZ("TransferOpenUtils", "TransferOpenUtils getTransferDetail: hideLoading");
            ((LoadingDialog) aObjectS96S0200000_46.l0).dismiss();
            ((TransferReceiveViewModel) aObjectS96S0200000_46.l1).Zk1().removeObserver(aObjectS96S0200000_46);
        }
    }

    public static final void onChanged$1(AObjectS96S0200000_46 aObjectS96S0200000_46, Object obj) {
        C2207051BJk c2207051BJkLIZJ;
        Pair pair = (Pair) obj;
        if (!((C2PinchEntranceComponent) aObjectS96S0200000_46.l0).v) {
            float fFloatValue = ((Number) pair.getSecond()).floatValue();
            C2207051BJk c2207051BJk = C2PinchEntranceConfigExp.LIZ;
            C2PinchEntranceComponent c2PinchEntranceComponent = (C2PinchEntranceComponent) aObjectS96S0200000_46.l0;
            if (C2PinchEntranceConfigExp.LJII(c2PinchEntranceComponent.f8827m, c2PinchEntranceComponent.getEventType(), ((C2PinchEntranceComponent) aObjectS96S0200000_46.l0).v, fFloatValue, ((IPinchViewModel) aObjectS96S0200000_46.l1).tk1())) {
                ((C2PinchEntranceComponent) aObjectS96S0200000_46.l0).LJL(true);
                if (C2PinchEntranceConfigExp.LIZJ().LIZIZ()) {
                    c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZJ();
                } else {
                    c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZ;
                }
                if (c2207051BJkLIZJ.LJ()) {
                    C2PinchEntranceComponent c2PinchEntranceComponent2 = (C2PinchEntranceComponent) aObjectS96S0200000_46.l0;
                    if (!c2PinchEntranceComponent2.u) {
                        ViewGroup viewGroup = c2PinchEntranceComponent2.p;
                        if (viewGroup != null) {
                            viewGroup.performHapticFeedback(0, 1);
                        }
                        ((C2PinchEntranceComponent) aObjectS96S0200000_46.l0).u = true;
                        return;
                    }
                    return;
                }
                return;
            }
            ((C2PinchEntranceComponent) aObjectS96S0200000_46.l0).LJL(false);
        }
    }

    public static final void onChanged$7(AObjectS96S0200000_46 aObjectS96S0200000_46, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                ((C1AZ9) aObjectS96S0200000_46.l0).onLoading();
            } else if (num.intValue() == 3) {
                ((C1AZ9) aObjectS96S0200000_46.l0).LIZ((List) ((C1AZ8) aObjectS96S0200000_46.l1).LIZ.getValue(), ((C1AZ8) aObjectS96S0200000_46.l1).LIZJ);
            } else {
                if (num.intValue() != 2) {
                    return;
                }
                ((C1AZ9) aObjectS96S0200000_46.l0).onError(((C1AZ8) aObjectS96S0200000_46.l1).LJ);
            }
        }
    }

    public static final void onChanged$9(AObjectS96S0200000_46 aObjectS96S0200000_46, Object obj) {
        int i;
        KeyboardState keyboardState = (KeyboardState) obj;
        if (keyboardState == null) {
            i = -1;
        } else {
            i = C774280UIt.LIZ[keyboardState.ordinal()];
        }
        if (i != 1) {
            if (i == 2) {
                C1BGL.LJIIJ(((C2206131BFw) aObjectS96S0200000_46.l0).LIZ());
                ((Runnable) aObjectS96S0200000_46.l1).run();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        C2206131BFw c2206131BFw = (C2206131BFw) aObjectS96S0200000_46.l0;
        if (!c2206131BFw.LJI(c2206131BFw.LIZIZ())) {
            ((Runnable) aObjectS96S0200000_46.l1).run();
        } else {
            ((C2206131BFw) aObjectS96S0200000_46.l0).LIZ().LJI();
        }
        ((C2206131BFw) aObjectS96S0200000_46.l0).LIZ().LJII();
    }

    public static final void onChanged$2(AObjectS96S0200000_46 aObjectS96S0200000_46, Object obj) {
        DspPlaylist dspPlaylistLJIILIIL;
        final MusicModel musicModel = (MusicModel) obj;
        if (((MDCustomFragment) aObjectS96S0200000_46.l0).getActivity() != null) {
            MDCustomFragment mDCustomFragment = (MDCustomFragment) aObjectS96S0200000_46.l0;
            Intrinsics.checkNotNull(musicModel);
            int currentIndex = 0;
            if (mDCustomFragment.getActivity() != null && ((IMusicAbilityService) ServiceManagerExt.getOrDowngrade(IMusicAbilityService.class)).LIZ(musicModel, mDCustomFragment.getActivity(), true)) {
                Context activity = ((MDCustomFragment) aObjectS96S0200000_46.l0).getActivity();
                if (activity == null) {
                    activity = AppContextManager.INSTANCE.getApplicationContext();
                }
                if (!NetworkUtils.isNetworkAvailable(activity)) {
                    DmtToast.makeNegativeToast(activity, R.string.network_unavailable).show();
                } else {
                    if (!AccountProxyService.userService().isLogin()) {
                        FragmentActivity activity2 = ((MDCustomFragment) aObjectS96S0200000_46.l0).getActivity();
                        final CustomPlayerViewModel customPlayerViewModel = (CustomPlayerViewModel) aObjectS96S0200000_46.l1;
                        AccountProxyService.showLogin(activity2, "personal_homepage_list", "personal_list", null, new AccountProxyService.OnLoginCallback() { // from class: X.0m1d
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                customPlayerViewModel.w.setValue(musicModel);
                            }
                        });
                        MobClick mobClickObtain = MobClick.obtain();
                        mobClickObtain.setEventName("login_notify");
                        mobClickObtain.setLabelName("click_music_shoot");
                        MobClickHelper.onEvent(mobClickObtain);
                        return;
                    }
                    MDCustomFragment mDCustomFragment2 = (MDCustomFragment) aObjectS96S0200000_46.l0;
                    InterfaceC2199501Avx interfaceC2199501Avx = mDCustomFragment2.I;
                    if (interfaceC2199501Avx == null) {
                        return;
                    }
                    interfaceC2199501Avx.LJJII("popular_song");
                    AbstractC2194381Anh abstractC2194381AnhLJLLLL = mDCustomFragment2.LJLLLL();
                    if (abstractC2194381AnhLJLLLL != null && (dspPlaylistLJIILIIL = abstractC2194381AnhLJLLLL.LJIILIIL()) != null) {
                        currentIndex = dspPlaylistLJIILIIL.getCurrentIndex();
                    }
                    interfaceC2199501Avx.LJJIJ(currentIndex);
                    interfaceC2199501Avx.LJJIIJZLJL(7, musicModel);
                    return;
                }
            }
        }
        Intrinsics.checkNotNull(musicModel);
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("group_id", "");
        eventMapBuilder.appendParam("author_id", "");
        eventMapBuilder.appendParam("music_id", musicModel.getMusicId());
        eventMapBuilder.appendParam("enter_from", "personal_homepage_list");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_music_detail_failed", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logEnterMusicDetailFailed", "(Lcom/ss/android/ugc/aweme/shortvideo/model/MusicModel;)V", "0");
    }

    public static final void onChanged$10(AObjectS96S0200000_46 aObjectS96S0200000_46, Object obj) {
        int i;
        KeyboardState keyboardState = (KeyboardState) obj;
        if (keyboardState == null) {
            i = -1;
        } else {
            i = C774290UIu.LIZ[keyboardState.ordinal()];
        }
        if (i != 1) {
            if (i == 2) {
                C1BGL.LJIIJ(((C2206141BFx) aObjectS96S0200000_46.l0).LIZ());
                C2206141BFx c2206141BFx = (C2206141BFx) aObjectS96S0200000_46.l0;
                if (c2206141BFx.LJI(c2206141BFx.LIZIZ(), false) > 0.8d) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("当前键盘状态：");
                    sb.append(((C2206141BFx) aObjectS96S0200000_46.l0).LJII());
                    sb.append(",当前漏出阈值：");
                    sb.append(0.8f);
                    sb.append(",可以展示");
                    C1230240i0h.LJ(StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("当前键盘状态：");
                sb2.append(((C2206141BFx) aObjectS96S0200000_46.l0).LJII());
                sb2.append(",当前漏出阈值：");
                sb2.append(0.8f);
                sb2.append(",不可以展示");
                C1230240i0h.LJ(StringBuilderCache.release(sb2));
                ((C2206141BFx) aObjectS96S0200000_46.l0).LIZ().LJI();
                return;
            }
            return;
        }
        C2206141BFx c2206141BFx2 = (C2206141BFx) aObjectS96S0200000_46.l0;
        if (c2206141BFx2.LJI(c2206141BFx2.LIZIZ(), true) > 0.8d) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("当前键盘状态：");
            sb3.append(((C2206141BFx) aObjectS96S0200000_46.l0).LJII());
            sb3.append(",当前漏出阈值：");
            sb3.append(0.8f);
            sb3.append(",可以展示");
            C1230240i0h.LJ(StringBuilderCache.release(sb3));
            ((Runnable) aObjectS96S0200000_46.l1).run();
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("当前键盘状态：");
            sb4.append(((C2206141BFx) aObjectS96S0200000_46.l0).LJII());
            sb4.append(",当前漏出阈值：");
            sb4.append(0.8f);
            sb4.append(",不可以展示");
            C1230240i0h.LJ(StringBuilderCache.release(sb4));
            ((C2206141BFx) aObjectS96S0200000_46.l0).LIZ().LJI();
        }
        ((C2206141BFx) aObjectS96S0200000_46.l0).LIZ().LJII();
    }

    public static final void onChanged$8(AObjectS96S0200000_46 aObjectS96S0200000_46, Object obj) {
        boolean z;
        String strCurrentSelectTab;
        FragmentActivity activity;
        boolean z2;
        Triple triple = (Triple) obj;
        if (Intrinsics.areEqual(((ShrinkPinchPresenter) aObjectS96S0200000_46.l0).LJJIZ().getEventType(), "homepage_hot") && ((ShrinkPinchPresenter) aObjectS96S0200000_46.l0).LJJJJLI()) {
            if (((Boolean) C2RecommendFeedEntryDisableHardAdExp.LIZ.getValue()).booleanValue()) {
                Aweme aweme = ((ShrinkPinchPresenter) aObjectS96S0200000_46.l0).LJJIZ().getAweme();
                Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                if (AwemeAdRankUtilsKt.LIZ(aweme)) {
                    return;
                }
            }
            ((ShrinkPinchPresenter) aObjectS96S0200000_46.l0).s = ((Boolean) triple.getSecond()).booleanValue();
            ShrinkPinchPresenter shrinkPinchPresenter = (ShrinkPinchPresenter) aObjectS96S0200000_46.l0;
            if (shrinkPinchPresenter.s) {
                IPinchViewModel iPinchViewModel = shrinkPinchPresenter.q;
                if (iPinchViewModel != null && iPinchViewModel.Eg1()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                shrinkPinchPresenter.f11578t = z2;
            }
            ShrinkPinchPresenter shrinkPinchPresenter2 = (ShrinkPinchPresenter) aObjectS96S0200000_46.l0;
            if (shrinkPinchPresenter2.f11578t) {
                return;
            }
            View viewFindViewById = null;
            if (!shrinkPinchPresenter2.s) {
                C2207051BJk c2207051BJk = C2PinchEntranceConfigExp.LIZ;
                float f = shrinkPinchPresenter2.r;
                IPinchViewModel iPinchViewModel2 = shrinkPinchPresenter2.q;
                if (iPinchViewModel2 != null && iPinchViewModel2.tk1()) {
                    z = true;
                } else {
                    z = false;
                }
                if (C2PinchEntranceConfigExp.LJI(f, z)) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        strCurrentSelectTab = topTabAbility.currentSelectTab(false);
                    } else {
                        strCurrentSelectTab = null;
                    }
                    if (Intrinsics.areEqual(strCurrentSelectTab, "homepage_hot_container")) {
                        ShrinkPinchPresenter shrinkPinchPresenter3 = (ShrinkPinchPresenter) aObjectS96S0200000_46.l0;
                        Boolean bool = Boolean.TRUE;
                        shrinkPinchPresenter3.x = bool;
                        FeedC2RecommendService.INSTANCE.setIsPinchingToC2Feed(true);
                        if (C2TopHeaderRefactor.LIZ() && (activity = ((Fragment) aObjectS96S0200000_46.l1).getActivity()) != null) {
                            C2FrameworkHelper.LIZIZ(activity, "ShrinkPinchPresenter_observeVM_observeIsPinching", true);
                        }
                        final ShrinkPinchPresenter shrinkPinchPresenter4 = (ShrinkPinchPresenter) aObjectS96S0200000_46.l0;
                        shrinkPinchPresenter4.u.post(new Runnable() { // from class: X.1BLC
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                final ShrinkPinchPresenter shrinkPinchPresenter5 = shrinkPinchPresenter4;
                                IPinchViewModel iPinchViewModel3 = shrinkPinchPresenter5.q;
                                if (iPinchViewModel3 != null) {
                                    iPinchViewModel3.No0(true);
                                }
                                if (C2RecommendFeedNewEntryExp.LJI()) {
                                    C2TabChangeHelper.LJFF((InterfaceC1665400tKZ) shrinkPinchPresenter5.v.getValue(), EnterMethod.PINCH_ZOOM_OUT.getMethod(), (C2AcViewModel) shrinkPinchPresenter5.w.getValue(), shrinkPinchPresenter5.h, true);
                                    shrinkPinchPresenter5.u.post(new Runnable() { // from class: X.1BLI
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final ShrinkPinchPresenter shrinkPinchPresenter6 = shrinkPinchPresenter5;
                                            shrinkPinchPresenter6.u.post(new Runnable() { // from class: X.1BLO
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    IPinchViewModel iPinchViewModel4 = shrinkPinchPresenter6.q;
                                                    if (iPinchViewModel4 != null) {
                                                        iPinchViewModel4.DB0(false);
                                                    }
                                                }
                                            });
                                        }
                                    });
                                    return;
                                }
                                if (C2RecommendFeedNewEntryExp.LJII()) {
                                    if (!C2EnterAnimationExp.LIZ()) {
                                        return;
                                    }
                                    if (C2RecFloatPlayerExp.LIZIZ()) {
                                        C2OtherEntranceViewModel c2OtherEntranceViewModel = (C2OtherEntranceViewModel) shrinkPinchPresenter5.y.getValue();
                                        if (c2OtherEntranceViewModel != null) {
                                            c2OtherEntranceViewModel.xl1(shrinkPinchPresenter5.LJJIZ().fragment.getActivity(), EnterMethod.PINCH_ZOOM_OUT.getMethod(), shrinkPinchPresenter5.h, new ALambdaS877S0100000_46(shrinkPinchPresenter5, 943), new ALambdaS877S0100000_46(shrinkPinchPresenter5, 944));
                                            return;
                                        } else {
                                            shrinkPinchPresenter5.LJJJJLL();
                                            shrinkPinchPresenter5.u.post(new Runnable() { // from class: X.1BLG
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    final ShrinkPinchPresenter shrinkPinchPresenter6 = shrinkPinchPresenter5;
                                                    shrinkPinchPresenter6.u.post(new Runnable() { // from class: X.1BLM
                                                        public CallbackRunnable _d_p;

                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            IPinchViewModel iPinchViewModel4 = shrinkPinchPresenter6.q;
                                                            if (iPinchViewModel4 != null) {
                                                                iPinchViewModel4.DB0(false);
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                    }
                                    if (C2PinchEntranceConfigExp.LIZIZ()) {
                                        C2OtherEntranceViewModel c2OtherEntranceViewModel2 = (C2OtherEntranceViewModel) shrinkPinchPresenter5.y.getValue();
                                        if (c2OtherEntranceViewModel2 != null) {
                                            c2OtherEntranceViewModel2.ul1(shrinkPinchPresenter5.LJJIZ().fragment.getActivity(), EnterMethod.PINCH_ZOOM_OUT.getMethod(), shrinkPinchPresenter5.h, new ALambdaS877S0100000_46(shrinkPinchPresenter5, 945), new ALambdaS877S0100000_46(shrinkPinchPresenter5, 946));
                                            return;
                                        } else {
                                            shrinkPinchPresenter5.LJJJJLL();
                                            shrinkPinchPresenter5.u.post(new Runnable() { // from class: X.1BLH
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    final ShrinkPinchPresenter shrinkPinchPresenter6 = shrinkPinchPresenter5;
                                                    shrinkPinchPresenter6.u.post(new Runnable() { // from class: X.1BLN
                                                        public CallbackRunnable _d_p;

                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            IPinchViewModel iPinchViewModel4 = shrinkPinchPresenter6.q;
                                                            if (iPinchViewModel4 != null) {
                                                                iPinchViewModel4.DB0(false);
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                    }
                                    if (!C2RecResumePlayInversionExp.LIZ()) {
                                        C2OtherEntranceViewModel c2OtherEntranceViewModel3 = (C2OtherEntranceViewModel) shrinkPinchPresenter5.y.getValue();
                                        if (c2OtherEntranceViewModel3 != null) {
                                            c2OtherEntranceViewModel3.ql1(shrinkPinchPresenter5.LJJIZ().fragment.getActivity(), EnterMethod.PINCH_ZOOM_OUT.getMethod(), shrinkPinchPresenter5.h, new ALambdaS877S0100000_46(shrinkPinchPresenter5, 947), new ALambdaS877S0100000_46(shrinkPinchPresenter5, 948));
                                            return;
                                        } else {
                                            shrinkPinchPresenter5.LJJJJLL();
                                            shrinkPinchPresenter5.u.post(new Runnable() { // from class: X.1BLD
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    final ShrinkPinchPresenter shrinkPinchPresenter6 = shrinkPinchPresenter5;
                                                    shrinkPinchPresenter6.u.post(new Runnable() { // from class: X.1BLJ
                                                        public CallbackRunnable _d_p;

                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            IPinchViewModel iPinchViewModel4 = shrinkPinchPresenter6.q;
                                                            if (iPinchViewModel4 != null) {
                                                                iPinchViewModel4.DB0(false);
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                    }
                                    C2OtherEntranceViewModel c2OtherEntranceViewModel4 = (C2OtherEntranceViewModel) shrinkPinchPresenter5.y.getValue();
                                    if (c2OtherEntranceViewModel4 != null) {
                                        c2OtherEntranceViewModel4.sl1(shrinkPinchPresenter5.LJJIZ().fragment.getActivity(), EnterMethod.PINCH_ZOOM_OUT.getMethod(), shrinkPinchPresenter5.h, new ALambdaS877S0100000_46(shrinkPinchPresenter5, 941), new ALambdaS877S0100000_46(shrinkPinchPresenter5, 942), false);
                                        return;
                                    } else {
                                        shrinkPinchPresenter5.LJJJJLL();
                                        shrinkPinchPresenter5.u.post(new Runnable() { // from class: X.1BLE
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                final ShrinkPinchPresenter shrinkPinchPresenter6 = shrinkPinchPresenter5;
                                                shrinkPinchPresenter6.u.post(new Runnable() { // from class: X.1BLK
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        IPinchViewModel iPinchViewModel4 = shrinkPinchPresenter6.q;
                                                        if (iPinchViewModel4 != null) {
                                                            iPinchViewModel4.DB0(false);
                                                        }
                                                    }
                                                });
                                            }
                                        });
                                        return;
                                    }
                                }
                                shrinkPinchPresenter5.LJJJJLL();
                                shrinkPinchPresenter5.u.post(new Runnable() { // from class: X.1BLF
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final ShrinkPinchPresenter shrinkPinchPresenter6 = shrinkPinchPresenter5;
                                        shrinkPinchPresenter6.u.post(new Runnable() { // from class: X.1BLL
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                IPinchViewModel iPinchViewModel4 = shrinkPinchPresenter6.q;
                                                if (iPinchViewModel4 != null) {
                                                    iPinchViewModel4.DB0(false);
                                                }
                                            }
                                        });
                                    }
                                });
                            }
                        });
                        C2VariableStore.INSTANCE.getClass();
                        C2VariableStore.LJIIIZ("homepage_square").LJII = System.currentTimeMillis();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        ShrinkPinchPresenter shrinkPinchPresenter5 = (ShrinkPinchPresenter) aObjectS96S0200000_46.l0;
                        Activity activityActivityNullable = shrinkPinchPresenter5.getQContext().activityNullable();
                        if (activityActivityNullable != null) {
                            viewFindViewById = activityActivityNullable.findViewById(R.id._4t4_res_0x7f0ac7d3);
                        }
                        if ((viewFindViewById instanceof InterfaceC2207861BMn) && viewFindViewById != null) {
                            linkedHashMap.put("preload_viewpager", viewFindViewById);
                        }
                        linkedHashMap.put("preload_page", "homepage_square");
                        linkedHashMap.put("preload_context", shrinkPinchPresenter5.getQContext().context());
                        linkedHashMap.put("should_post_when_pre_create_fragment", bool);
                        C2206801BIl.LIZ(linkedHashMap);
                        return;
                    }
                }
                ((ShrinkPinchPresenter) aObjectS96S0200000_46.l0).x = Boolean.FALSE;
                return;
            }
            shrinkPinchPresenter2.x = null;
        }
    }

    public AObjectS96S0200000_46(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
