package com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt;

import X.AnonymousClass1740;
import X.AnonymousClass1742;
import X.AnonymousClass1744;
import X.AnonymousClass1747;
import X.AnonymousClass1749;
import X.C05F3;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1621630sBy;
import X.C173B;
import X.C173C;
import X.C173N;
import X.C174C;
import X.C174E;
import X.C174V;
import X.C1828850xaC;
import X.C1944407cl;
import X.C20868316ec;
import X.C20893516ig;
import X.C20900016jj;
import X.C20901916k2;
import X.C20903316kG;
import X.C20903616kJ;
import X.C20903916kM;
import X.C20918716mk;
import X.C20926216nx;
import X.C20936016pX;
import X.C210107173u;
import X.C210108173v;
import X.C21198317qk;
import X.C21223317um;
import X.InterfaceC1828630xZq;
import X.InterfaceC20867216eR;
import X.InterfaceC20906416kl;
import X.InterfaceC20941316qO;
import Y.AActionS602S0100000_43;
import Y.ACListenerS112S0300000_43;
import Y.ACListenerS65S0400000_43;
import Y.ACListenerS80S0100000_43;
import Y.ADListenerS438S0200000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.multianchor.ui.RoundedLabelTitle;
import com.bytedance.android.live.revlink.impl.pk.ui.CustomViewPager;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkAlertDialog;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.ICustomConfig;
import com.bytedance.android.livesdk.link.model.IMultiPKModeInfo;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class MultiAnchorPkLaunchDialogNew extends LinkCommonDialogFragment implements C174V {
    public IBattleConfigSetting battleConfigSetting;
    public final AnonymousClass1740 callback;
    public final DataCenter dataCenter;
    public AnonymousClass1742 metricUtil;
    public String npkInvitePageSource;
    public Dialog switchPlayModeDialog;
    public PlayMode switchPlayModeDialogTarget;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy vm$delegate = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 93));
    public final CompositeDisposable cd = new CompositeDisposable();
    public boolean isFirst = true;

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public String getDegradeTag() {
        return "anchor_multi_launch";
    }

    public final IBattleConfigSetting getBattleConfigSetting() {
        return this.battleConfigSetting;
    }

    public final String getNpkInvitePageSource() {
        return this.npkInvitePageSource;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    private final C210107173u getVm() {
        return (C210107173u) this.vm$delegate.getValue();
    }

    private final boolean isCustomPlay() {
        IBattleConfigSetting iBattleConfigSetting = this.battleConfigSetting;
        if (iBattleConfigSetting != null && iBattleConfigSetting.getSelfData() != null) {
            return true;
        }
        return false;
    }

    private final String getShortPlayName() {
        IBattleShellConfig shellConfig;
        String name;
        IBattleConfigSetting iBattleConfigSetting = this.battleConfigSetting;
        if (iBattleConfigSetting != null && (shellConfig = iBattleConfigSetting.getShellConfig()) != null && (name = shellConfig.getName()) != null && (!StringsKt__StringsKt.isBlank(name))) {
            return name;
        }
        return "PK";
    }

    private final String getTargetInviteMode() {
        if (isShellPk()) {
            return "compete";
        }
        if (isCustomPlay()) {
            return "customize_pk";
        }
        return "routine_pk";
    }

    private final void registerForErrorCode() {
        onErrorCode(getVm().f.getValue());
        getVm().f.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 49));
    }

    private final C174E getSubItem() {
        PagerAdapter adapter;
        Fragment fragment;
        C174C c174c;
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.tfk);
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        } else {
            adapter = null;
        }
        if ((adapter instanceof C174C) && (c174c = (C174C) adapter) != null) {
            fragment = c174c.a.get(((ViewPager) _$_findCachedViewById(R.id.tfk)).getCurrentItem());
        } else {
            fragment = null;
        }
        if (!(fragment instanceof C174E)) {
            return null;
        }
        return (C174E) fragment;
    }

    private final boolean isShellPk() {
        long type;
        IBattleConfigSetting iBattleConfigSetting;
        IBattleShellConfig shellConfig;
        String name;
        IBattleShellConfig shellConfig2;
        IBattleConfigSetting iBattleConfigSetting2 = this.battleConfigSetting;
        if (iBattleConfigSetting2 != null && (shellConfig2 = iBattleConfigSetting2.getShellConfig()) != null) {
            type = shellConfig2.getType();
        } else {
            type = 0;
        }
        if (type <= 0 || (iBattleConfigSetting = this.battleConfigSetting) == null || (shellConfig = iBattleConfigSetting.getShellConfig()) == null || (name = shellConfig.getName()) == null || !(!StringsKt__StringsKt.isBlank(name))) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.metricUtil.LIZIZ();
        this.cd.dispose();
        InterfaceC20941316qO interfaceC20941316qOLJ = C20901916k2.LJ();
        if (interfaceC20941316qOLJ != null) {
            interfaceC20941316qOLJ.LJII(this.callback);
        }
        C21223317um.LIZLLL("ttlive_anchor_link_multi_pk", "multiPKLaunchDialog dismissed");
        _$_clearFindViewByIdCache();
    }

    private final void logShow() {
        Long lValueOf;
        String str;
        String str2;
        String str3;
        String strLIZ;
        HashMap map = new HashMap();
        C20893516ig c20893516igLJIJJLI = C20901916k2.LJIJJLI();
        Long lValueOf2 = null;
        if (c20893516igLJIJJLI != null) {
            lValueOf = Long.valueOf(c20893516igLJIJJLI.LIZ());
        } else {
            lValueOf = null;
        }
        map.put("channel_id", String.valueOf(lValueOf));
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            lValueOf2 = Long.valueOf(c20903316kGLJJJJIZL.LJIIJJI());
        }
        map.put("pk_id", String.valueOf(lValueOf2));
        map.put("connection_anchor_cnt", String.valueOf(getVm().eB0().size()));
        C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
        String str4 = "";
        if (c20926216nxLJIIJJI == null || (str = c20926216nxLJIIJJI.LIZIZ) == null) {
            str = "";
        }
        map.put("source", str);
        map.put("is_oncemore", "0");
        if (getVm().a.getValue() == PlayMode.PERSONAL_PK) {
            str2 = "individual_pk";
        } else {
            str2 = "team_pk";
        }
        map.put("battle_mode", str2);
        if (C20903616kJ.LIZ()) {
            str3 = "pk";
        } else {
            str3 = "connection";
        }
        map.put("room_status", str3);
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI != null && (strLIZ = c20900016jjLJJJJZI.LIZ()) != null) {
            str4 = strLIZ;
        }
        map.put("anchor_connect_status", str4);
        map.put("invite_mode", getTargetInviteMode());
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_npk_gameplay_banner_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void setBattleConfigSetting(IBattleConfigSetting iBattleConfigSetting) {
        this.battleConfigSetting = iBattleConfigSetting;
    }

    public final void setNpkInvitePageSource(String str) {
        this.npkInvitePageSource = str;
    }

    public final void setPageSource(String npkInvitePageSource) {
        Intrinsics.checkNotNullParameter(npkInvitePageSource, "npkInvitePageSource");
        this.npkInvitePageSource = npkInvitePageSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onErrorCode(Integer num) {
        if (num != null && num.intValue() == 4017209) {
            dismiss();
        }
    }

    public static final C210107173u vm_delegate$lambda$0(MultiAnchorPkLaunchDialogNew multiAnchorPkLaunchDialogNew) {
        return (C210107173u) ViewModelProviders.of(multiAnchorPkLaunchDialogNew).get(C210107173u.class);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void onPlayModeTapped(PlayMode playMode) {
        PlayMode value = getVm().a.getValue();
        if (value == null || value == playMode) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multiPKLaunchDialog onPlayModeTapped ");
        sb.append(playMode);
        C21223317um.LIZLLL("ttlive_anchor_link_multi_pk", StringBuilderCache.release(sb));
        statClick2SwitchTab(value, playMode);
        if (!getVm().h && !getVm().i) {
            C210107173u vm = getVm();
            vm.getClass();
            Intrinsics.checkNotNullParameter(playMode, "playMode");
            if (playMode != vm.a.getValue()) {
                C210108173v c210108173v = vm.l;
                c210108173v.getClass();
                PlayMode playMode2 = c210108173v.LJIIJ;
                if (playMode2 != null && playMode != playMode2) {
                    c210108173v.LIZIZ.LIZ(playMode, null);
                    return;
                }
                return;
            }
            return;
        }
        C21198317qk.LIZ(R.string.__res_0x7f11a6eb, 0);
    }

    public static final void onViewCreated$lambda$6(MultiAnchorPkLaunchDialogNew multiAnchorPkLaunchDialogNew, View view) {
        InterfaceC20906416kl interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI();
        if (interfaceC20906416klLJJIFFI != null) {
            interfaceC20906416klLJJIFFI.mf(0, -1);
        }
        multiAnchorPkLaunchDialogNew.dismiss();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1740] */
    public MultiAnchorPkLaunchDialogNew(DataCenter dataCenter, AnonymousClass1742 anonymousClass1742) {
        this.dataCenter = dataCenter;
        this.metricUtil = anonymousClass1742 == null ? new AnonymousClass1742(C20901916k2.LJIIJ()) : anonymousClass1742;
        this.callback = new C20868316ec() { // from class: X.1740
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LJ(int i, List<? extends IAnchorLinkUser> list) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                int i2;
                View view = this.a.getView();
                if (view != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tfk);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                if (list != null && ((ArrayList) list).size() > 6) {
                    i2 = 216;
                } else {
                    i2 = 124;
                }
                UIUtils.updateLayout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, -3, UtilityKotlinExtentionsKt.LJIIJ(i2));
            }
        };
    }

    @Override // X.C174V
    public void updateStartBtn(boolean z, PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        if (getVm().a.getValue() == playMode) {
            if (z) {
                _$_findCachedViewById(R.id.yy1).setBackgroundResource(R.drawable.__res_0x7f086423);
            } else {
                _$_findCachedViewById(R.id.yy1).setBackgroundResource(R.drawable.__res_0x7f086544);
            }
        }
    }

    public static final Unit onViewCreated$lambda$4(MultiAnchorPkLaunchDialogNew multiAnchorPkLaunchDialogNew, View it) {
        IBattleShellConfig shellConfig;
        IBattleConfigSetting iBattleConfigSetting;
        ICustomConfig customConfig;
        ISpecifyGiftConfig specifyGiftConfig;
        Intrinsics.checkNotNullParameter(it, "it");
        IBattleConfigSetting iBattleConfigSetting2 = multiAnchorPkLaunchDialogNew.battleConfigSetting;
        AnonymousClass1744 anonymousClass1747 = null;
        if (iBattleConfigSetting2 != null) {
            shellConfig = iBattleConfigSetting2.getShellConfig();
        } else {
            shellConfig = null;
        }
        IBattleConfigSetting iBattleConfigSetting3 = multiAnchorPkLaunchDialogNew.battleConfigSetting;
        if (iBattleConfigSetting3 != null && iBattleConfigSetting3.getSpecifyGiftConfig() != null) {
            IBattleConfigSetting iBattleConfigSetting4 = multiAnchorPkLaunchDialogNew.battleConfigSetting;
            if (iBattleConfigSetting4 != null && (specifyGiftConfig = iBattleConfigSetting4.getSpecifyGiftConfig()) != null) {
                anonymousClass1747 = new AnonymousClass1749(specifyGiftConfig);
            }
        } else {
            IBattleConfigSetting iBattleConfigSetting5 = multiAnchorPkLaunchDialogNew.battleConfigSetting;
            if (iBattleConfigSetting5 != null && iBattleConfigSetting5.getCustomConfig() != null && (iBattleConfigSetting = multiAnchorPkLaunchDialogNew.battleConfigSetting) != null && (customConfig = iBattleConfigSetting.getCustomConfig()) != null) {
                anonymousClass1747 = new AnonymousClass1747(customConfig);
            }
        }
        if (multiAnchorPkLaunchDialogNew.isShellPk() && shellConfig != null) {
            C174E subItem = multiAnchorPkLaunchDialogNew.getSubItem();
            if (subItem != null) {
                subItem.startShellPk(shellConfig);
            }
        } else {
            C174E subItem2 = multiAnchorPkLaunchDialogNew.getSubItem();
            if (subItem2 != null) {
                subItem2.ut(anonymousClass1747);
            }
        }
        return Unit.INSTANCE;
    }

    public static final void onViewCreated$lambda$8(MultiAnchorPkLaunchDialogNew multiAnchorPkLaunchDialogNew, PlayMode playMode) throws Resources.NotFoundException {
        boolean zIb;
        boolean zIb2;
        PlayMode playMode2 = PlayMode.PERSONAL_PK;
        if (playMode == playMode2) {
            ((RoundedLabelTitle) multiAnchorPkLaunchDialogNew._$_findCachedViewById(R.id.tfl)).LIZIZ(playMode2);
            ((ViewPager) multiAnchorPkLaunchDialogNew._$_findCachedViewById(R.id.tfk)).setCurrentItem(0);
            C174E subItem = multiAnchorPkLaunchDialogNew.getSubItem();
            if (subItem != null) {
                zIb2 = subItem.Ib();
            } else {
                zIb2 = true;
            }
            Intrinsics.checkNotNull(playMode);
            multiAnchorPkLaunchDialogNew.updateStartBtn(zIb2, playMode);
        } else {
            PlayMode playMode3 = PlayMode.TEAM_PK;
            if (playMode == playMode3) {
                ((RoundedLabelTitle) multiAnchorPkLaunchDialogNew._$_findCachedViewById(R.id.tfl)).LIZIZ(playMode3);
                ((ViewPager) multiAnchorPkLaunchDialogNew._$_findCachedViewById(R.id.tfk)).setCurrentItem(1);
                C174E subItem2 = multiAnchorPkLaunchDialogNew.getSubItem();
                if (subItem2 != null) {
                    zIb = subItem2.Ib();
                } else {
                    zIb = true;
                }
                Intrinsics.checkNotNull(playMode);
                multiAnchorPkLaunchDialogNew.updateStartBtn(zIb, playMode);
            }
        }
        if (playMode != null) {
            if (multiAnchorPkLaunchDialogNew.isFirst) {
                multiAnchorPkLaunchDialogNew.isFirst = true;
                multiAnchorPkLaunchDialogNew.logShow();
            }
            Dialog dialog = multiAnchorPkLaunchDialogNew.switchPlayModeDialog;
            if (dialog != null && dialog.isShowing() && multiAnchorPkLaunchDialogNew.switchPlayModeDialogTarget == playMode) {
                Dialog dialog2 = multiAnchorPkLaunchDialogNew.switchPlayModeDialog;
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
                multiAnchorPkLaunchDialogNew.switchPlayModeDialog = null;
                multiAnchorPkLaunchDialogNew.switchPlayModeDialogTarget = null;
            }
        }
    }

    private final void statClick2SwitchTab(PlayMode playMode, PlayMode playMode2) {
        String str;
        String strLJIIZILJ;
        String strLIZ;
        HashMap map = new HashMap();
        String str2 = this.npkInvitePageSource;
        if (str2 != null) {
            map.put("npk_invite_page_source", str2);
        }
        int i = C1828850xaC.LIZ[playMode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "team_pk";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "individual_pk";
        }
        map.put("battle_mode", str);
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        String str3 = "";
        if (c20900016jjLJJJJZI == null) {
            strLJIIZILJ = "";
        } else {
            strLJIIZILJ = c20900016jjLJJJJZI.LJIIZILJ();
        }
        map.put("room_status", strLJIIZILJ);
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 != null && (strLIZ = c20900016jjLJJJJZI2.LIZ()) != null) {
            str3 = strLIZ;
        }
        map.put("anchor_connect_status", str3);
        map.put("invite_mode", getTargetInviteMode());
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903916kM.LIZIZ(c20936016pX);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_npk_invite_page_battle_mode_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    private final void statSwitchPlayModeDialogShown(PlayMode playMode, PlayMode playMode2) {
        String str;
        String strLJIIZILJ;
        String strLIZ;
        HashMap map = new HashMap();
        String str2 = this.npkInvitePageSource;
        if (str2 != null) {
            map.put("npk_invite_page_source", str2);
        }
        int i = C1828850xaC.LIZ[playMode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "team_pk";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "individual_pk";
        }
        map.put("battle_mode", str);
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        String str3 = "";
        if (c20900016jjLJJJJZI == null) {
            strLJIIZILJ = "";
        } else {
            strLJIIZILJ = c20900016jjLJJJJZI.LJIIZILJ();
        }
        map.put("room_status", strLJIIZILJ);
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 != null && (strLIZ = c20900016jjLJJJJZI2.LIZ()) != null) {
            str3 = strLIZ;
        }
        map.put("anchor_connect_status", str3);
        map.put("invite_mode", getTargetInviteMode());
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903916kM.LIZIZ(c20936016pX);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_npk_battle_mode_popup_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        int size;
        int i;
        PlayMode playModeLIZ;
        List<IAnchorLinkUser> listLLILZIL;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C210107173u vm = getVm();
        IBattleConfigSetting iBattleConfigSetting = this.battleConfigSetting;
        vm.k = iBattleConfigSetting;
        C210108173v c210108173v = vm.l;
        c210108173v.LIZ.LIZ = iBattleConfigSetting;
        c210108173v.LIZJ.LIZ = iBattleConfigSetting;
        c210108173v.LIZIZ.LIZ = iBattleConfigSetting;
        c210108173v.LIZLLL.LIZ = iBattleConfigSetting;
        getVm().j = this.npkInvitePageSource;
        FragmentManager childFragmentManager = getChildFragmentManager();
        ((CustomViewPager) _$_findCachedViewById(R.id.tfk)).b = false;
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.tfk);
        Intrinsics.checkNotNull(childFragmentManager);
        viewPager.setAdapter(new C174C(this, childFragmentManager));
        PagerAdapter adapter = ((ViewPager) _$_findCachedViewById(R.id.tfk)).getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        InterfaceC20941316qO interfaceC20941316qOLJ = C20901916k2.LJ();
        if (interfaceC20941316qOLJ != null && (listLLILZIL = interfaceC20941316qOLJ.LLILZIL()) != null) {
            size = listLLILZIL.size();
        } else {
            size = 0;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tfk);
        if (size > 6) {
            i = 216;
        } else {
            i = 124;
        }
        UIUtils.updateLayout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, -3, UtilityKotlinExtentionsKt.LJIIJ(i));
        InterfaceC20941316qO interfaceC20941316qOLJ2 = C20901916k2.LJ();
        if (interfaceC20941316qOLJ2 != null) {
            interfaceC20941316qOLJ2.LJIJ(this.callback);
        }
        ((TextView) _$_findCachedViewById(R.id.yy1)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119cc2, getShortPlayName()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.yy1), C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 113)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ssz), new ACListenerS80S0100000_43(this, 34));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.anp), new ACListenerS80S0100000_43(this, 35));
        _$_findCachedViewById(R.id.tfl).setVisibility(0);
        ((RoundedLabelTitle) _$_findCachedViewById(R.id.tfl)).setOnTapPlayModeListener(new InterfaceC1828630xZq() { // from class: X.174D
            @Override // X.InterfaceC1828630xZq
            public final void LIZ(PlayMode playMode) {
                Intrinsics.checkNotNullParameter(playMode, "playMode");
                this.LIZ.onPlayModeTapped(playMode);
            }
        });
        RxUtilKt.LIZIZ(getVm().g.subscribe(new AActionS602S0100000_43(this, 19)), this.cd);
        getVm().a.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 48));
        C210107173u vm2 = getVm();
        vm2.f.setValue(0);
        C210108173v c210108173v2 = vm2.l;
        final C173N c173n = c210108173v2.LIZ;
        C173B pkPanelSwitcher = c210108173v2.LIZIZ;
        c173n.getClass();
        Intrinsics.checkNotNullParameter(pkPanelSwitcher, "pkPanelSwitcher");
        IMultiPKModeInfo iMultiPKModeInfoLIZ = C173N.LIZ();
        if (iMultiPKModeInfoLIZ == null) {
            playModeLIZ = PlayMode.PERSONAL_PK;
        } else {
            playModeLIZ = C20918716mk.LIZ(Integer.valueOf(iMultiPKModeInfoLIZ.getModeTab()));
        }
        pkPanelSwitcher.LIZ(playModeLIZ, new C173C() { // from class: X.173O
            @Override // X.C173C
            public final void onSuccess() {
                boolean z;
                List<IAnchorLinkUser> onlineUserList;
                InterfaceC20941316qO interfaceC20941316qO;
                List<IAnchorLinkUser> onlineUserList2;
                C173N c173n2 = c173n;
                c173n2.getClass();
                InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
                if (interfaceC20887716hkLJIILIIL != null && interfaceC20887716hkLJIILIIL.LJLJJLL(4)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && (interfaceC20941316qO = c173n2.LIZJ) != null && (onlineUserList2 = interfaceC20941316qO.getOnlineUserList()) != null && (!onlineUserList2.isEmpty())) {
                    C21223317um.LJ("ttlive_anchor_link_panel", "intercept pk fetchLinkList", null);
                    c173n2.LJ.LIZLLL(1, null);
                    return;
                }
                InterfaceC20941316qO interfaceC20941316qO2 = c173n2.LIZIZ;
                if (interfaceC20941316qO2 == null || (onlineUserList = interfaceC20941316qO2.getOnlineUserList()) == null || !(!onlineUserList.isEmpty())) {
                    return;
                }
                C21223317um.LJ("ttlive_anchor_link_panel", "intercept link fetchLinkList", null);
                c173n2.LIZLLL.LJ(7, null);
            }

            @Override // X.C173C
            public final void onFailed(int i2) {
                C173P c173p = c173n.LJFF;
                if (c173p != null) {
                    c173p.d3(i2);
                }
            }
        });
        registerForErrorCode();
        C21223317um.LIZLLL("ttlive_anchor_link_multi_pk", "multiPKLaunchDialog show");
        AnonymousClass1742 anonymousClass1742 = this.metricUtil;
        anonymousClass1742.getClass();
        anonymousClass1742.LIZJ = Long.valueOf(System.currentTimeMillis());
    }

    public static final void showSwitchPlayModeDialog$lambda$16(MultiAnchorPkLaunchDialogNew multiAnchorPkLaunchDialogNew, LinkAlertDialog linkAlertDialog, DialogInterface dialogInterface) {
        if (Intrinsics.areEqual(multiAnchorPkLaunchDialogNew.switchPlayModeDialog, linkAlertDialog)) {
            multiAnchorPkLaunchDialogNew.switchPlayModeDialog = null;
            multiAnchorPkLaunchDialogNew.switchPlayModeDialogTarget = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d3f9e, viewGroup);
    }

    private final void showSwitchPlayModeDialog(PlayMode playMode, PlayMode playMode2, Function0<Unit> function0) {
        int i;
        int i2;
        Context context = getContext();
        if (context == null) {
            return;
        }
        PlayMode playMode3 = PlayMode.PERSONAL_PK;
        if (playMode == playMode3 && playMode2 == PlayMode.TEAM_PK) {
            i = R.string.__res_0x7f11a6ef;
            i2 = R.string.__res_0x7f11a6ee;
        } else {
            if (playMode != PlayMode.TEAM_PK || playMode2 != playMode3) {
                return;
            }
            i = R.string.__res_0x7f11a6ed;
            i2 = R.string.__res_0x7f11a6ec;
        }
        Dialog dialog = this.switchPlayModeDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        C1944407cl c1944407cl = new C1944407cl(context);
        c1944407cl.LIZIZ = C1621630sBy.LJJIII(i);
        c1944407cl.LIZJ = C1621630sBy.LJJIII(i2);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
        c1944407cl.LIZLLL = new ACListenerS112S0300000_43(this, playMode, playMode2, 1);
        c1944407cl.LJ = strLJJIII;
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a6ea);
        c1944407cl.LJFF = new ACListenerS65S0400000_43(function0, this, playMode, playMode2, 0);
        c1944407cl.LJI = strLJJIII2;
        LinkAlertDialog linkAlertDialog = new LinkAlertDialog(c1944407cl.LIZ, c1944407cl);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkAlertDialog);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(linkAlertDialog, new ADListenerS438S0200000_43(this, linkAlertDialog, 0));
        this.switchPlayModeDialog = linkAlertDialog;
        this.switchPlayModeDialogTarget = playMode2;
        statSwitchPlayModeDialogShown(playMode, playMode2);
    }

    private final void statSwitchPlayModeDialogClick(PlayMode playMode, PlayMode playMode2, boolean z) {
        String str;
        String str2;
        String strLJIIZILJ;
        String strLIZ;
        HashMap map = new HashMap();
        String str3 = this.npkInvitePageSource;
        if (str3 != null) {
            map.put("npk_invite_page_source", str3);
        }
        int i = C1828850xaC.LIZ[playMode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "team_pk";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "individual_pk";
        }
        map.put("battle_mode", str);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("click_type", str2);
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        String str4 = "";
        if (c20900016jjLJJJJZI == null) {
            strLJIIZILJ = "";
        } else {
            strLJIIZILJ = c20900016jjLJJJJZI.LJIIZILJ();
        }
        map.put("room_status", strLJIIZILJ);
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 != null && (strLIZ = c20900016jjLJJJJZI2.LIZ()) != null) {
            str4 = strLIZ;
        }
        map.put("anchor_connect_status", str4);
        map.put("invite_mode", getTargetInviteMode());
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903916kM.LIZIZ(c20936016pX);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_npk_battle_mode_popup_choice", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void showSwitchPlayModeDialog$lambda$13(MultiAnchorPkLaunchDialogNew multiAnchorPkLaunchDialogNew, PlayMode playMode, PlayMode playMode2, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        multiAnchorPkLaunchDialogNew.statSwitchPlayModeDialogClick(playMode, playMode2, false);
    }

    public static final void showSwitchPlayModeDialog$lambda$14(Function0 function0, MultiAnchorPkLaunchDialogNew multiAnchorPkLaunchDialogNew, PlayMode playMode, PlayMode playMode2, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        function0.invoke();
        dialog.dismiss();
        multiAnchorPkLaunchDialogNew.statSwitchPlayModeDialogClick(playMode, playMode2, true);
    }
}
