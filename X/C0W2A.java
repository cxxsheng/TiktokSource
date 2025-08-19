package X;

import X.C0W2A;
import X.C0W2K;
import X.C0XNL;
import X.C2397761Imx;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.IPushFollowerCommentUtils;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.ab.CommentBlockUrlSetting;
import com.ss.android.ugc.aweme.setting.ab.PrivacySettingExplainTextSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W2A, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W2A extends AmeBaseFragment implements View.OnClickListener, InterfaceC817150Vuo, C0W6B {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2360m = 0;
    public int d;
    public int e;
    public int f;
    public final C2244551CmQ<C0G80<BaseResponse>, C0W6B> h;
    public Pair<String, Integer> j;
    public final InterfaceC820910W2c k;
    public boolean l;
    public Map<Integer, View> c = new LinkedHashMap();
    public int g = -1;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/PrivacyManagerDiggAndCommentFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PrivacyManagerDiggAndCommentFragment";
    }

    @Override // X.InterfaceC817150Vuo
    public final void onEndBtnClick(View view) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.k.LIZJ();
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public C0W2A() {
        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
        this.h = c2397761Imx.providePushSettingChangePresenter();
        this.k = c2397761Imx.getLoadingController();
    }

    @Override // X.C0W6B
    public final void onChangeFailed() {
        String str;
        if (C00EO.LIZ) {
            Pair<String, Integer> pair = this.j;
            if (pair == null) {
                str = null;
            } else {
                Intrinsics.checkNotNull(pair);
                str = (String) pair.first;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onChangeFailed, last setting is ");
            sb.append(str);
            CrashlyticsWrapper.log(3, "PrivacyActivity", StringBuilderCache.release(sb));
        }
        if (isViewValid()) {
            this.k.LIZ();
            if (this.j != null && getContext() != null) {
                DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f117d7e).show();
            }
        }
        this.j = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0W6B
    public final void onChangeSuccess() {
        String str;
        if (C00EO.LIZ) {
            Pair<String, Integer> pair = this.j;
            if (pair == null) {
                str = null;
            } else {
                Intrinsics.checkNotNull(pair);
                str = (String) pair.first;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onChangeSuccess, last setting is ");
            sb.append(str);
            CrashlyticsWrapper.log(3, "PrivacyActivity", StringBuilderCache.release(sb));
        }
        this.k.LJ();
        Pair<String, Integer> pair2 = this.j;
        if (pair2 != null) {
            Intrinsics.checkNotNull(pair2);
            if (TextUtils.equals((CharSequence) pair2.first, "favorite_on_item_permission")) {
                if (isViewValid()) {
                    Pair<String, Integer> pair3 = this.j;
                    Intrinsics.checkNotNull(pair3);
                    Object second = pair3.second;
                    Intrinsics.checkNotNullExpressionValue(second, "second");
                    BV(((Number) second).intValue());
                }
                EventBusWrapper.post(new C0W2H());
            } else {
                Pair<String, Integer> pair4 = this.j;
                Intrinsics.checkNotNull(pair4);
                if (TextUtils.equals((CharSequence) pair4.first, "mutual_friend_comment")) {
                    C0W2B c0w2b = C0W2B.LIZIZ;
                    Pair<String, Integer> pair5 = this.j;
                    Intrinsics.checkNotNull(pair5);
                    Object second2 = pair5.second;
                    Intrinsics.checkNotNullExpressionValue(second2, "second");
                    c0w2b.LIZ.storeInt("mutual_friend_comment", ((Number) second2).intValue());
                    if (isViewValid()) {
                        Pair<String, Integer> pair6 = this.j;
                        Intrinsics.checkNotNull(pair6);
                        Object second3 = pair6.second;
                        Intrinsics.checkNotNullExpressionValue(second3, "second");
                        AV(((Number) second3).intValue());
                    }
                    EventBusWrapper.post(new Object() { // from class: X.0W2I
                    });
                } else {
                    Pair<String, Integer> pair7 = this.j;
                    Intrinsics.checkNotNull(pair7);
                    if (TextUtils.equals((CharSequence) pair7.first, "favorite_permission")) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(" privacy setting onChangeSuccess: ");
                        Pair<String, Integer> pair8 = this.j;
                        Intrinsics.checkNotNull(pair8);
                        sb2.append(pair8.second);
                        CrashlyticsWrapper.log("who_can_see_my_like_list_value", StringBuilderCache.release(sb2));
                        SharePrefCacheItem<Integer> sharePrefCacheItemLJIILLIIL = C818910Vxe.LIZ.LJIILLIIL();
                        Pair<String, Integer> pair9 = this.j;
                        Intrinsics.checkNotNull(pair9);
                        sharePrefCacheItemLJIILLIIL.LIZLLL(pair9.second, false);
                        if (isViewValid()) {
                            Pair<String, Integer> pair10 = this.j;
                            Intrinsics.checkNotNull(pair10);
                            Object second4 = pair10.second;
                            Intrinsics.checkNotNullExpressionValue(second4, "second");
                            zV(((Number) second4).intValue());
                        }
                        EventBusWrapper.post(new C0W2J());
                    } else {
                        Pair<String, Integer> pair11 = this.j;
                        Intrinsics.checkNotNull(pair11);
                        if (TextUtils.equals((CharSequence) pair11.first, "push_comment_to_follower")) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("push follower comment change success : ");
                            Pair<String, Integer> pair12 = this.j;
                            Intrinsics.checkNotNull(pair12);
                            sb3.append(pair12.second);
                            CrashlyticsWrapper.log("PrivacyManagerDiggAndCommentFragment", StringBuilderCache.release(sb3));
                            IPushFollowerCommentUtils pushFollowerCommentUtils = C2397761Imx.LIZIZ.getPushFollowerCommentUtils();
                            Pair<String, Integer> pair13 = this.j;
                            Intrinsics.checkNotNull(pair13);
                            Object second5 = pair13.second;
                            Intrinsics.checkNotNullExpressionValue(second5, "second");
                            pushFollowerCommentUtils.setStatus(((Number) second5).intValue());
                            if (isViewValid()) {
                                Pair<String, Integer> pair14 = this.j;
                                Intrinsics.checkNotNull(pair14);
                                Object second6 = pair14.second;
                                Intrinsics.checkNotNullExpressionValue(second6, "second");
                                CV(((Number) second6).intValue());
                            }
                        }
                    }
                }
            }
        }
        this.j = null;
    }

    @Override // X.InterfaceC817150Vuo
    public final void onBackClick(View view) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            xV(this, view);
        } else {
            OperateMonitor.onClick(view, C0W2A.class.getName());
            xV(this, view);
        }
    }

    public final void CV(int i) {
        String string;
        this.g = i;
        if (i >= 0) {
            _$_findCachedViewById(R.id.mcg).setVisibility(0);
            CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.mcg);
            int i2 = this.g;
            if (i2 != 0) {
                if (i2 != 1) {
                    string = "";
                } else {
                    string = getString(R.string.__res_0x7f117d83);
                }
            } else {
                string = getString(R.string.__res_0x7f117eba);
            }
            commonItemView.setRightText(string);
            return;
        }
        _$_findCachedViewById(R.id.mcg).setVisibility(8);
    }

    public final void EV(int i) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "privacy_setting");
        String str2 = "public";
        if (i == 0) {
            str = "public";
        } else {
            str = "private";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        if (this.f != 0) {
            str2 = "private";
        }
        eventMapBuilderNewBuilder.appendParam("from_status", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("like_privacy_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerDiggAndCommentFragment", "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerDiggAndCommentFragment", "mobChangeLikeListStatus", "(I)V", "0");
    }

    public final void FV(int i) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "privacy_setting");
        String str2 = "public";
        if (i == 0) {
            str = "public";
        } else {
            str = "friends";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        if (this.e != 0) {
            str2 = "friends";
        }
        eventMapBuilderNewBuilder.appendParam("from_status", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_privacy_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerDiggAndCommentFragment", "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerDiggAndCommentFragment", "mobMyCommentChangeStatus", "(I)V", "0");
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void uV(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("privacy setting onClick: ");
        sb.append(C818910Vxe.LIZ.LJIILLIIL().getCache());
        sb.append(" view isChecked: ");
        sb.append(this.f);
        CrashlyticsWrapper.log("who_can_see_my_like_list_value", StringBuilderCache.release(sb));
        if (wV(i, "favorite_permission")) {
            EV(i);
        }
    }

    public final void AV(int i) {
        if (!(!C0W2B.LIZIZ.LIZ().booleanValue())) {
            _$_findCachedViewById(R.id.mad).setVisibility(0);
        } else {
            _$_findCachedViewById(R.id.mad).setVisibility(8);
        }
        this.e = i;
        if (i == 1) {
            CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.mad);
            if (commonItemView != null) {
                commonItemView.setRightText(getString(R.string.__res_0x7f117e75));
                return;
            }
            return;
        }
        CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.mad);
        if (commonItemView2 == null) {
            return;
        }
        commonItemView2.setRightText(getString(R.string.__res_0x7f117e7a));
    }

    public final void BV(int i) {
        this.d = i;
        C0W1N.LIZIZ.LIZJ(i, "favorite_on_item_permission");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    C0W28.LIZLLL();
                    C0W28.LIZJ("privacy_setting", "favorite_on_item_permission");
                    CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.l_j);
                    if (commonItemView != null) {
                        commonItemView.setRightText(null);
                        return;
                    }
                    return;
                }
                CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.l_j);
                if (commonItemView2 == null) {
                    return;
                }
                commonItemView2.setRightText(getString(R.string.__res_0x7f117e75));
                return;
            }
            String string = getString(R.string.__res_0x7f117e77);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.l_j);
            if (commonItemView3 == null) {
                return;
            }
            commonItemView3.setRightText(string);
            return;
        }
        CommonItemView commonItemView4 = (CommonItemView) _$_findCachedViewById(R.id.l_j);
        if (commonItemView4 == null) {
            return;
        }
        commonItemView4.setRightText(getString(R.string.__res_0x7f117e7a));
    }

    public final void vV(int i) {
        if (wV(i, "mutual_friend_comment")) {
            FV(i);
            C0W2F c0w2f = C0W2F.LIZIZ;
            String uid = AccountProxyService.userService().getCurUser().getUid();
            Keva keva = c0w2f.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("change_mutual_friend_setting");
            sb.append(uid);
            if (!Boolean.valueOf(keva.getBoolean(StringBuilderCache.release(sb), false)).booleanValue()) {
                String uid2 = AccountProxyService.userService().getCurUser().getUid();
                Keva keva2 = c0w2f.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("change_mutual_friend_setting");
                sb2.append(uid2);
                keva2.storeBoolean(StringBuilderCache.release(sb2), true);
            }
        }
    }

    public final void zV(int i) {
        this.f = i;
        if (i != 0) {
            if (i != 1) {
                CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.l_z);
                if (commonItemView != null) {
                    commonItemView.setRightText(null);
                }
                C0W28.LIZLLL();
                C0W28.LIZJ("privacy_setting", "favorite_permission");
                return;
            }
            CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.l_z);
            if (commonItemView2 == null) {
                return;
            }
            commonItemView2.setRightText(getString(R.string.__res_0x7f117e77));
            return;
        }
        CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.l_z);
        if (commonItemView3 == null) {
            return;
        }
        commonItemView3.setRightText(getString(R.string.__res_0x7f117e7a));
    }

    public final boolean wV(int i, String str) {
        if (this.h.isLoading()) {
            return false;
        }
        this.k.LIZLLL(0L);
        this.j = new Pair<>(str, Integer.valueOf(i));
        this.h.sendRequest(str, Integer.valueOf(i));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int iIntValue;
        boolean z;
        int i;
        AbstractC817160Vup abstractC817160Vup;
        boolean z2;
        ButtonTitleBar buttonTitleBar;
        AbstractC817160Vup abstractC817160Vup2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Integer cache = C818910Vxe.LIZ.LJIILLIIL().getCache();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("privacy setting init: ");
        sb.append(cache);
        CrashlyticsWrapper.log("who_can_see_my_like_list_value", StringBuilderCache.release(sb));
        if (cache != null) {
            iIntValue = cache.intValue();
        } else {
            iIntValue = -1;
        }
        zV(iIntValue);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.l_z);
        C0W1N c0w1n = C0W1N.LIZIZ;
        if (c0w1n.LIZ(0, "disable_favorite_permission") == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        view_$_findCachedViewById.setVisibility(i);
        BV(c0w1n.LIZ(-1, "favorite_on_item_permission"));
        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
        CV(c2397761Imx.getPushFollowerCommentUtils().getPushComment2FollowerStatus());
        C0W2B c0w2b = C0W2B.LIZIZ;
        Intent intent = null;
        if ((!c0w2b.LIZ().booleanValue()) && !c2397761Imx.getPushFollowerCommentUtils().canShowSwitch() && C855730Xaq.LIZJ.LIZ(0, "view_comment_block_keyword") != 1) {
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.zub);
            if ((view_$_findCachedViewById2 instanceof ButtonTitleBar) && (abstractC817160Vup2 = (AbstractC817160Vup) view_$_findCachedViewById2) != null) {
                abstractC817160Vup2.setTitle(R.string.__res_0x7f117c14);
            }
        } else {
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.zub);
            if ((view_$_findCachedViewById3 instanceof ButtonTitleBar) && (abstractC817160Vup = (AbstractC817160Vup) view_$_findCachedViewById3) != null) {
                abstractC817160Vup.setTitle(R.string.__res_0x7f117e0b);
            }
        }
        if (C855730Xaq.LIZJ.LIZ(0, "view_comment_block_keyword") == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            _$_findCachedViewById(R.id.l93).setVisibility(0);
        } else {
            _$_findCachedViewById(R.id.l93).setVisibility(8);
        }
        AV(c0w2b.LIZIZ().booleanValue() ? 1 : 0);
        _$_findCachedViewById(R.id.l_j).setVisibility(8);
        this.k.LIZIZ(getContext());
        this.h.LJJ(this);
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.zub);
        if ((view_$_findCachedViewById4 instanceof ButtonTitleBar) && (buttonTitleBar = (ButtonTitleBar) view_$_findCachedViewById4) != null) {
            buttonTitleBar.setOnTitleBarClickListener(this);
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.l_z);
        if (view_$_findCachedViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById5, this);
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.l_j);
        if (view_$_findCachedViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById6, this);
        }
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.mad);
        if (view_$_findCachedViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById7, this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.mcg), this);
        View view_$_findCachedViewById8 = _$_findCachedViewById(R.id.l93);
        if (view_$_findCachedViewById8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById8, this);
        }
        if (!this.l) {
            this.l = true;
            FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.xy0);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                intent = activity.getIntent();
            }
            c2397761Imx.landingFromSearch(this, frameLayout, intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void xV(final C0W2A c0w2a, View view) {
        Integer numValueOf;
        FragmentActivity activity;
        Dialog dialog;
        FragmentActivity activity2;
        Dialog dialog2;
        FragmentActivity activity3;
        FragmentActivity activity4;
        Dialog dialog3;
        FragmentActivity activity5;
        c0w2a.getClass();
        String simpleName = null;
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
            if (view != null) {
                numValueOf = Integer.valueOf(view.getId());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() == R.id.l_j) {
                    if (c0w2a.getActivity() != null && ((activity5 = c0w2a.getActivity()) == null || !activity5.isFinishing())) {
                        if (c0w2a.d < 0) {
                            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                            Context context = c0w2a.getContext();
                            if (context == null) {
                                context = AppContextManager.INSTANCE.getApplicationContext();
                            }
                            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
                            C0W28.LIZ("privacy_setting", "favorite_on_item_permission");
                        } else {
                            ArrayList arrayList = new ArrayList();
                            FragmentActivity activity6 = c0w2a.getActivity();
                            if (activity6 != null) {
                                final ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog = C2397761Imx.LIZIZ.createSettingControlItemDialog(activity6, c0w2a.d, arrayList, null, null, null);
                                String string = c0w2a.getString(R.string.__res_0x7f117e6f);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                iSettingControlItemDialogCreateSettingControlItemDialog.setHeader(string);
                                Intrinsics.checkNotNullExpressionValue(c0w2a.requireActivity(), "requireActivity(...)");
                                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.ui.PrivacyManagerDiggAndCommentFragment$setItemData$listener$1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        ViewEventTracker.onViewClick(view2);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view2);
                                        } else {
                                            OperateMonitor.onClick(view2, PrivacyManagerDiggAndCommentFragment$setItemData$listener$1.class.getName());
                                            LIZ(this, view2);
                                        }
                                    }

                                    public static void LIZ(PrivacyManagerDiggAndCommentFragment$setItemData$listener$1 privacyManagerDiggAndCommentFragment$setItemData$listener$1, View curItemView) {
                                        Dialog dialog4;
                                        privacyManagerDiggAndCommentFragment$setItemData$listener$1.getClass();
                                        Intrinsics.checkNotNullParameter(curItemView, "curItemView");
                                        iSettingControlItemDialogCreateSettingControlItemDialog.setChecked(curItemView);
                                        if (curItemView.getId() == R.id.xxh) {
                                            C2397761Imx.LIZIZ.sendLikeVideoControlMobEvent(c0w2a.d, 0, "privacy_setting");
                                            c0w2a.wV(0, "favorite_on_item_permission");
                                        } else if (curItemView.getId() == R.id.xxt) {
                                            C0W2A c0w2a2 = c0w2a;
                                            int i = c0w2a2.d;
                                            if (i != 1) {
                                                Context context2 = c0w2a2.getContext();
                                                if (context2 != null) {
                                                    C0W2A c0w2a3 = c0w2a;
                                                    C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
                                                    String favoriteSettingTitle = c2397761Imx.getFavoriteSettingTitle(context2);
                                                    String favoriteSettingText = c2397761Imx.getFavoriteSettingText(context2);
                                                    C0W2K c0w2k = new C0W2K(context2);
                                                    c0w2k.LIZIZ(favoriteSettingTitle);
                                                    if (favoriteSettingText != null) {
                                                        c0w2k.LIZJ = favoriteSettingText;
                                                    }
                                                    c0w2k.LJI = R.drawable.__res_0x7f085856;
                                                    c0w2k.LJFF = new ALambdaS903S0100000_19(c0w2a3, 589);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0w2k.LIZ());
                                                }
                                            } else {
                                                C2397761Imx.LIZIZ.sendLikeVideoControlMobEvent(i, 1, "privacy_setting");
                                            }
                                        } else if (curItemView.getId() == R.id.xxo) {
                                            C2397761Imx.LIZIZ.sendLikeVideoControlMobEvent(c0w2a.d, 2, "privacy_setting");
                                            c0w2a.wV(2, "favorite_on_item_permission");
                                        }
                                        Object obj = iSettingControlItemDialogCreateSettingControlItemDialog;
                                        if ((obj instanceof Dialog) && (dialog4 = (Dialog) obj) != null) {
                                            dialog4.dismiss();
                                        }
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + privacyManagerDiggAndCommentFragment$setItemData$listener$1.toString() + ',' + curItemView.getClass().getSimpleName() + ',' + v2.LIZ());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.PrivacyManagerDiggAndCommentFragment$setItemData$listener$1", "com_ss_android_ugc_aweme_setting_ui_PrivacyManagerDiggAndCommentFragment$setItemData$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                };
                                ItemData.Builder builder = new ItemData.Builder();
                                String string2 = c0w2a.getString(R.string.__res_0x7f117e7a);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                builder.withTitle(string2);
                                builder.withViewId(R.id.xxh);
                                builder.withItemValue(0);
                                builder.withItemOnClickListener(onClickListener);
                                arrayList.add(builder.build());
                                ItemData.Builder builder2 = new ItemData.Builder();
                                String string3 = c0w2a.getString(R.string.__res_0x7f117e75);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                builder2.withTitle(string3);
                                String string4 = c0w2a.getString(R.string.__res_0x7f1150b6);
                                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                builder2.withDec(string4);
                                builder2.withViewId(R.id.xxo);
                                builder2.withItemValue(2);
                                builder2.withItemOnClickListener(onClickListener);
                                arrayList.add(builder2.build());
                                String string5 = c0w2a.getString(R.string.__res_0x7f117e77);
                                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                String string6 = c0w2a.getString(R.string.__res_0x7f117e73);
                                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                                ItemData.Builder builder3 = new ItemData.Builder();
                                builder3.withTitle(string5);
                                builder3.withDec(string6);
                                builder3.withViewId(R.id.xxt);
                                builder3.withItemValue(1);
                                builder3.withItemOnClickListener(onClickListener);
                                arrayList.add(builder3.build());
                                if (iSettingControlItemDialogCreateSettingControlItemDialog instanceof Dialog) {
                                    Dialog dialog4 = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog;
                                    dialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0W2D
                                        @Override // android.content.DialogInterface.OnCancelListener
                                        public final void onCancel(DialogInterface dialogInterface) {
                                            C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
                                            int i = this.a.d;
                                            c2397761Imx.sendLikeVideoControlMobEvent(i, i, "privacy_setting");
                                        }
                                    });
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog4);
                                }
                            }
                        }
                    }
                } else if (numValueOf.intValue() == R.id.mad) {
                    if (c0w2a.getActivity() != null && ((activity4 = c0w2a.getActivity()) == null || !activity4.isFinishing())) {
                        ArrayList arrayList2 = new ArrayList();
                        FragmentActivity activity7 = c0w2a.getActivity();
                        if (activity7 != null) {
                            final ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog2 = C2397761Imx.LIZIZ.createSettingControlItemDialog(activity7, c0w2a.e, arrayList2, null, null, null);
                            String string7 = c0w2a.getString(R.string.__res_0x7f117e70);
                            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                            iSettingControlItemDialogCreateSettingControlItemDialog2.setHeader(string7);
                            View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.ui.PrivacyManagerDiggAndCommentFragment$setMyCommentItemData$listener$1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    ViewEventTracker.onViewClick(view2);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view2);
                                    } else {
                                        OperateMonitor.onClick(view2, PrivacyManagerDiggAndCommentFragment$setMyCommentItemData$listener$1.class.getName());
                                        LIZ(this, view2);
                                    }
                                }

                                public static void LIZ(PrivacyManagerDiggAndCommentFragment$setMyCommentItemData$listener$1 privacyManagerDiggAndCommentFragment$setMyCommentItemData$listener$1, View curItemView) {
                                    Context context2;
                                    Dialog dialog5;
                                    privacyManagerDiggAndCommentFragment$setMyCommentItemData$listener$1.getClass();
                                    Intrinsics.checkNotNullParameter(curItemView, "curItemView");
                                    iSettingControlItemDialogCreateSettingControlItemDialog2.setChecked(curItemView);
                                    if (curItemView.getId() == R.id.xxh) {
                                        c0w2a.vV(0);
                                    } else if (curItemView.getId() == R.id.xxo) {
                                        C0W2A c0w2a2 = c0w2a;
                                        if (c0w2a2.e != 1 && (context2 = c0w2a2.getContext()) != null) {
                                            C0W2A c0w2a3 = c0w2a;
                                            C0W2K c0w2k = new C0W2K(context2);
                                            String string8 = c0w2a3.getString(R.string.__res_0x7f117ee7);
                                            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                                            c0w2k.LIZIZ(string8);
                                            PrivacySettingExplainTextSettings.LIZ.getClass();
                                            String friendCommentSettingText = PrivacySettingExplainTextSettings.LIZ().getFriendCommentSettingText();
                                            if (friendCommentSettingText != null) {
                                                c0w2k.LIZJ = friendCommentSettingText;
                                            }
                                            c0w2k.LJI = R.drawable.__res_0x7f085854;
                                            c0w2k.LJFF = new ALambdaS903S0100000_19(c0w2a3, 590);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0w2k.LIZ());
                                        }
                                    }
                                    Object obj = iSettingControlItemDialogCreateSettingControlItemDialog2;
                                    if ((obj instanceof Dialog) && (dialog5 = (Dialog) obj) != null) {
                                        dialog5.dismiss();
                                    }
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + privacyManagerDiggAndCommentFragment$setMyCommentItemData$listener$1.toString() + ',' + curItemView.getClass().getSimpleName() + ',' + v2.LIZ());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.PrivacyManagerDiggAndCommentFragment$setMyCommentItemData$listener$1", "com_ss_android_ugc_aweme_setting_ui_PrivacyManagerDiggAndCommentFragment$setMyCommentItemData$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            };
                            ItemData.Builder builder4 = new ItemData.Builder();
                            String string8 = c0w2a.getString(R.string.__res_0x7f117e7a);
                            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                            builder4.withTitle(string8);
                            builder4.withViewId(R.id.xxh);
                            builder4.withItemOnClickListener(onClickListener2);
                            builder4.withItemValue(0);
                            arrayList2.add(builder4.build());
                            ItemData.Builder builder5 = new ItemData.Builder();
                            String string9 = c0w2a.getString(R.string.__res_0x7f117e75);
                            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                            builder5.withTitle(string9);
                            String string10 = c0w2a.getString(R.string.__res_0x7f117e74);
                            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                            builder5.withDec(string10);
                            builder5.withViewId(R.id.xxo);
                            builder5.withItemOnClickListener(onClickListener2);
                            builder5.withItemValue(1);
                            arrayList2.add(builder5.build());
                            if ((iSettingControlItemDialogCreateSettingControlItemDialog2 instanceof Dialog) && (dialog3 = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog2) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog3);
                            }
                        }
                    }
                } else if (numValueOf.intValue() == R.id.l_z) {
                    if (c0w2a.getActivity() != null && ((activity2 = c0w2a.getActivity()) == null || !activity2.isFinishing())) {
                        if (c0w2a.f < 0) {
                            DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                            Context context2 = c0w2a.getContext();
                            if (context2 == null) {
                                context2 = AppContextManager.INSTANCE.getApplicationContext();
                            }
                            DuxToastV2.makeShowSystemToast$default(duxToastV22, context2, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
                            C0W28.LIZ("privacy_setting", "favorite_permission");
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            FragmentActivity activity8 = c0w2a.getActivity();
                            if (activity8 != null) {
                                ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog3 = C2397761Imx.LIZIZ.createSettingControlItemDialog(activity8, c0w2a.f, arrayList3, null, null, null);
                                String string11 = c0w2a.getString(R.string.__res_0x7f117e11);
                                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                                iSettingControlItemDialogCreateSettingControlItemDialog3.setHeader(string11);
                                if (c0w2a.getActivity() != null && ((activity3 = c0w2a.getActivity()) == null || !activity3.isFinishing())) {
                                    ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(iSettingControlItemDialogCreateSettingControlItemDialog3, c0w2a, 1019);
                                    ItemData.Builder builder6 = new ItemData.Builder();
                                    String string12 = c0w2a.getString(R.string.__res_0x7f117e7a);
                                    Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                                    builder6.withTitle(string12);
                                    builder6.withViewId(R.id.xxh);
                                    builder6.withItemOnClickListener(aCListenerS16S0200000_2);
                                    builder6.withItemValue(0);
                                    arrayList3.add(builder6.build());
                                    ItemData.Builder builder7 = new ItemData.Builder();
                                    String string13 = c0w2a.getString(R.string.__res_0x7f117e77);
                                    Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                                    builder7.withTitle(string13);
                                    String string14 = c0w2a.getString(R.string.__res_0x7f117e78);
                                    Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                                    builder7.withDec(string14);
                                    builder7.withViewId(R.id.xxt);
                                    builder7.withItemValue(1);
                                    builder7.withItemOnClickListener(aCListenerS16S0200000_2);
                                    arrayList3.add(builder7.build());
                                }
                                if ((iSettingControlItemDialogCreateSettingControlItemDialog3 instanceof Dialog) && (dialog2 = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog3) != null) {
                                    dialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0W2E
                                        @Override // android.content.DialogInterface.OnCancelListener
                                        public final void onCancel(DialogInterface dialogInterface) {
                                            C0W2A c0w2a2 = this.a;
                                            c0w2a2.EV(c0w2a2.f);
                                        }
                                    });
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog2);
                                }
                            }
                        }
                    }
                } else if (numValueOf.intValue() == R.id.mcg) {
                    if (c0w2a.getActivity() != null && ((activity = c0w2a.getActivity()) == null || !activity.isFinishing())) {
                        ArrayList arrayList4 = new ArrayList();
                        FragmentActivity activity9 = c0w2a.getActivity();
                        if (activity9 != null) {
                            ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog4 = C2397761Imx.LIZIZ.createSettingControlItemDialog(activity9, c0w2a.g, arrayList4, null, null, null);
                            String string15 = c0w2a.getString(R.string.__res_0x7f117e31);
                            Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                            iSettingControlItemDialogCreateSettingControlItemDialog4.setHeader(string15);
                            ACListenerS16S0200000_2 aCListenerS16S0200000_22 = new ACListenerS16S0200000_2(iSettingControlItemDialogCreateSettingControlItemDialog4, c0w2a, 1021);
                            ItemData.Builder builder8 = new ItemData.Builder();
                            String string16 = c0w2a.getString(R.string.__res_0x7f117eba);
                            Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                            builder8.withTitle(string16);
                            builder8.withViewId(R.id.xxu);
                            builder8.withItemOnClickListener(aCListenerS16S0200000_22);
                            builder8.withItemValue(0);
                            arrayList4.add(builder8.build());
                            ItemData.Builder builder9 = new ItemData.Builder();
                            String string17 = c0w2a.getString(R.string.__res_0x7f117d83);
                            Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                            builder9.withTitle(string17);
                            builder9.withViewId(R.id.xxt);
                            builder9.withItemOnClickListener(aCListenerS16S0200000_22);
                            builder9.withItemValue(1);
                            arrayList4.add(builder9.build());
                            if ((iSettingControlItemDialogCreateSettingControlItemDialog4 instanceof Dialog) && (dialog = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog4) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                            }
                        }
                    }
                } else if (numValueOf.intValue() == R.id.l93) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "privacy_setting");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_shield_keyword_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerDiggAndCommentFragment", "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerDiggAndCommentFragment", "showBlockCommentKeywords", "()V", "0");
                    SmartRouter.buildRoute(c0w2a.getContext(), (String) CommentBlockUrlSetting.LIZ.getValue()).open();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w2a.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.PrivacyManagerDiggAndCommentFragment", "com_ss_android_ugc_aweme_setting_ui_PrivacyManagerDiggAndCommentFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32dc, viewGroup, false);
    }
}
