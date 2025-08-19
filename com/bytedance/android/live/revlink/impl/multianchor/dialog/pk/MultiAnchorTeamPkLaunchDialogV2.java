package com.bytedance.android.live.revlink.impl.multianchor.dialog.pk;

import X.AbstractC1443570nYm;
import X.AnonymousClass1730;
import X.AnonymousClass1742;
import X.AnonymousClass1743;
import X.AnonymousClass1744;
import X.AnonymousClass1747;
import X.AnonymousClass1748;
import X.AnonymousClass1749;
import X.AnonymousClass1768;
import X.C05F3;
import X.C0AYM;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1639270seQ;
import X.C174F;
import X.C175E;
import X.C20901916k2;
import X.C20903816kL;
import X.C20903916kM;
import X.C20905416kb;
import X.C20914616m5;
import X.C20920816n5;
import X.C20926816o3;
import X.C20927216o7;
import X.C20927316o8;
import X.C20927916oE;
import X.C20936016pX;
import X.C20954316sU;
import X.C20955616sh;
import X.C210076172p;
import X.C210106173t;
import X.C210115174c;
import X.C210116174d;
import X.C21198317qk;
import X.C21223317um;
import X.C2481609hD;
import X.C637402Tx;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC1641580si9;
import X.InterfaceC20867216eR;
import X.InterfaceC20906416kl;
import X.InterfaceC20929516oU;
import X.InterfaceC20941316qO;
import X.InterfaceC20981816wv;
import Y.AActionS602S0100000_43;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS1S0100100_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.multianchor.ui.TeamPkMatchView;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfData;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.IChangeMultiPkTeamResponse;
import com.bytedance.android.livesdk.link.model.ICustomConfig;
import com.bytedance.android.livesdk.link.model.IMultiPKModeInfo;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class MultiAnchorTeamPkLaunchDialogV2 extends LinkCommonDialogFragment implements C175E {
    public Map<Integer, View> _$_findViewCache;
    public IBattleConfigSetting battleConfigSetting;
    public boolean canStartPk;
    public final CompositeDisposable cd;
    public final AnonymousClass1742 metricUtil;
    public String npkInvitePageSource;
    public boolean teamChangeRequest;
    public C210115174c teamMatchData;
    public final Lazy vm$delegate;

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

    @Override // X.C175E
    public boolean isTeamChangeRequest() {
        return this.teamChangeRequest;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    private final String getFullPlayName() {
        String shellPlayName = getShellPlayName();
        if (shellPlayName == null) {
            return "多人PK";
        }
        return shellPlayName;
    }

    private final String getShortPlayName() {
        String shellPlayName = getShellPlayName();
        if (shellPlayName == null) {
            return "PK";
        }
        return shellPlayName;
    }

    public final int getSelectAnchorCount() {
        return getVm().eB0().size();
    }

    public final C210106173t getVm() {
        return (C210106173t) this.vm$delegate.getValue();
    }

    private final String getShellPlayName() {
        IBattleShellConfig shellConfig;
        String name;
        IBattleConfigSetting iBattleConfigSetting = this.battleConfigSetting;
        if (iBattleConfigSetting == null || (shellConfig = iBattleConfigSetting.getShellConfig()) == null || (name = shellConfig.getName()) == null || !(!StringsKt__StringsKt.isBlank(name))) {
            return null;
        }
        return name;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.metricUtil.LIZIZ();
        this.cd.dispose();
        C21223317um.LIZLLL("ttlive_anchor_link_multi_pk", "MultiAnchorTeamPkLaunchDialogV2 dismissed");
        _$_clearFindViewByIdCache();
    }

    private final boolean checkCanStartPk() {
        C210115174c c210115174c = this.teamMatchData;
        if (c210115174c == null) {
            return false;
        }
        List<C210116174d> list = c210115174c.LIZIZ;
        List<C210116174d> list2 = c210115174c.LIZJ;
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() != 0) {
            ArrayList arrayList2 = (ArrayList) list2;
            if (arrayList2.size() != 0) {
                Iterator it = CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2).iterator();
                while (it.hasNext()) {
                    if (((C210116174d) it.next()).LJI != 2) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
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
        if (type <= 0 || (iBattleConfigSetting = this.battleConfigSetting) == null || (shellConfig = iBattleConfigSetting.getShellConfig()) == null || (name = shellConfig.getName()) == null || name.length() <= 0) {
            return false;
        }
        return true;
    }

    private final void updateStartPk() {
        boolean zCheckCanStartPk = checkCanStartPk();
        this.canStartPk = zCheckCanStartPk;
        if (zCheckCanStartPk) {
            _$_findCachedViewById(R.id.yy1).setBackgroundResource(R.drawable.__res_0x7f086423);
        } else {
            _$_findCachedViewById(R.id.yy1).setBackgroundResource(R.drawable.__res_0x7f086544);
        }
    }

    private final void statChangeMultiTeamClick() {
        HashMap map = new HashMap();
        String str = getVm().c;
        if (str != null) {
            map.put("npk_invite_page_source", str);
        }
        map.put("battle_mode", "team_pk");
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
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_npk_invite_page_switch_teams_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // X.C175E
    public void requestChangeMultiTeam() {
        String strLIZIZ;
        long jLIZJ;
        Disposable disposableSubscribe;
        statChangeMultiTeamClick();
        C210115174c value = getVm().a.getValue();
        if (value != null && value.LIZIZ()) {
            C210106173t vm = getVm();
            vm.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            IBattleConfigSetting iBattleConfigSetting = vm.b;
            if (iBattleConfigSetting != null) {
                strLIZIZ = C637402Tx.LIZIZ(iBattleConfigSetting);
            } else {
                strLIZIZ = "";
            }
            InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            long roomId = 0;
            if (c20903816kLLJIIIZ != null) {
                jLIZJ = c20903816kLLJIIIZ.LIZJ();
            } else {
                jLIZJ = 0;
            }
            IRoom iRoom = vm.f;
            if (iRoom != null) {
                roomId = iRoom.getRoomId();
            }
            Observable<ExtraResponse<IChangeMultiPkTeamResponse, Extra>> observableLIZLLL = interfaceC20981816wvLIZ.LIZLLL(jLIZJ, roomId, strLIZIZ);
            if (observableLIZLLL != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = observableLIZLLL.compose(new C945080aal());
                if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS1S0100100_43(jCurrentTimeMillis, vm, 4), 380), new AConsumerS130S0100000_43((Object) new AObjectS1S0100100_43(jCurrentTimeMillis, vm, 5), 367))) != null) {
                    vm.e.add(disposableSubscribe);
                }
            }
            this.teamChangeRequest = true;
            return;
        }
        C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ab8, "PK"), 0);
        C210115174c c210115174c = this.teamMatchData;
        if (c210115174c != null) {
            ((TeamPkMatchView) _$_findCachedViewById(R.id.avz)).I1(new ArrayList(c210115174c.LIZIZ), new ArrayList(c210115174c.LIZJ));
        }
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

    public static final C210106173t vm_delegate$lambda$0(MultiAnchorTeamPkLaunchDialogV2 multiAnchorTeamPkLaunchDialogV2) {
        return (C210106173t) ViewModelProviders.of(multiAnchorTeamPkLaunchDialogV2).get(C210106173t.class);
    }

    private final void logStartPk(boolean z) {
        C20920816n5 c20920816n5LJJJJJL = C20901916k2.LJJJJJL();
        if (c20920816n5LJJJJJL != null) {
            c20920816n5LJJJJJL.LJIIIIZZ(z, getVm().eB0().size(), getSelectAnchorCount(), PlayMode.TEAM_PK);
        }
    }

    private final void startShellPk(IBattleShellConfig iBattleShellConfig) {
        startPkInner(getShortPlayName(), getFullPlayName(), new AnonymousClass1748(iBattleShellConfig), AnonymousClass1768.LJII());
    }

    public MultiAnchorTeamPkLaunchDialogV2(AnonymousClass1742 metricUtil) {
        Intrinsics.checkNotNullParameter(metricUtil, "metricUtil");
        this.metricUtil = metricUtil;
        this._$_findViewCache = new LinkedHashMap();
        this.vm$delegate = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 108));
        this.cd = new CompositeDisposable();
    }

    private final List<String> getAnchorIds(List<? extends IAnchorLinkUser> list) {
        String strLIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<? extends IAnchorLinkUser> it = list.iterator();
        while (it.hasNext()) {
            IBaseUser user = it.next().getUser();
            if (user != null && (strLIZ = C1639270seQ.LIZ(user)) != null) {
                arrayList.add(strLIZ);
            }
        }
        return arrayList;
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

    private final void startPk(IBattleConfigSetting iBattleConfigSetting) {
        boolean z;
        AnonymousClass1744 anonymousClass1749;
        long pkCustomDuration;
        C20914616m5 c20914616m5LJI;
        C20905416kb c20905416kbLJJJJL;
        C20914616m5 c20914616m5LJI2;
        IBattleSelfData iBattleSelfData;
        ISpecifyGiftConfig specifyGiftConfig;
        C20914616m5 c20914616m5LJI3;
        C20905416kb c20905416kbLJJJJL2 = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL2 != null && (c20914616m5LJI3 = c20905416kbLJJJJL2.LJI()) != null && c20914616m5LJI3.b != null) {
            z = true;
        } else {
            z = false;
        }
        if (iBattleConfigSetting != null && (specifyGiftConfig = iBattleConfigSetting.getSpecifyGiftConfig()) != null) {
            anonymousClass1749 = new AnonymousClass1749(specifyGiftConfig);
        } else if (z) {
            anonymousClass1749 = C174F.LIZIZ;
        } else {
            anonymousClass1749 = new AnonymousClass1744() { // from class: X.174I
                {
                    C174R c174r = new C174H() { // from class: X.174R
                    };
                }
            };
        }
        C20905416kb c20905416kbLJJJJL3 = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL3 != null && (c20914616m5LJI = c20905416kbLJJJJL3.LJI()) != null && c20914616m5LJI.b != null && (c20905416kbLJJJJL = C20901916k2.LJJJJL()) != null && (c20914616m5LJI2 = c20905416kbLJJJJL.LJI()) != null && (iBattleSelfData = c20914616m5LJI2.b) != null) {
            pkCustomDuration = iBattleSelfData.getPkCustomDuration();
            startPkInner(getShortPlayName(), getFullPlayName(), anonymousClass1749, pkCustomDuration);
        } else {
            int iLJII = AnonymousClass1768.LJII();
            pkCustomDuration = iLJII;
            startPkInner(getShortPlayName(), getFullPlayName(), anonymousClass1749, pkCustomDuration);
        }
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        InterfaceC1162704Zy<AnonymousClass1730> interfaceC1162704ZyZk1;
        Observable<AbstractC1443570nYm<AnonymousClass1730>> observableOnValueChanged;
        Disposable disposableSubscribe;
        Map<String, Long> mapJ0;
        Disposable disposableSubscribe2;
        super.onCreate(bundle);
        C210106173t vm = getVm();
        InterfaceC20941316qO interfaceC20941316qO = vm.h;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJIJ(vm.i);
        }
        InterfaceC1641580si9 interfaceC1641580si9 = vm.g;
        if (interfaceC1641580si9 != null) {
            C2481609hD.LIZIZ.getClass();
            Observable observableI91 = interfaceC1641580si9.i91(C2481609hD.LJFF, false, null);
            if (observableI91 != null && (disposableSubscribe2 = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new MultiAnchorTeamPkLaunchViewModel$attach$1(vm), 369))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, vm.e);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeamPkLaunchViewModel attach ");
        sb.append(C210106173t.al1());
        sb.append(' ');
        sb.append(C0AYM.LIZJ(vm.bl1()));
        C21223317um.LIZLLL("ttlive_anchor_link_panel", StringBuilderCache.release(sb));
        List<IAnchorLinkUser> listBl1 = vm.bl1();
        if (listBl1 != null && !listBl1.isEmpty()) {
            IMultiPKModeInfo iMultiPKModeInfoAl1 = C210106173t.al1();
            if (iMultiPKModeInfoAl1 != null && iMultiPKModeInfoAl1.getModeTab() == 2 && (mapJ0 = vm.j0()) != null && !mapJ0.isEmpty()) {
                MutableLiveData<C210115174c> mutableLiveData = vm.a;
                List<IAnchorLinkUser> listBl12 = vm.bl1();
                Map<String, Long> mapJ02 = vm.j0();
                if (mapJ02 == null) {
                    mapJ02 = MapsKt__MapsKt.emptyMap();
                }
                mutableLiveData.postValue(new C210115174c(vm.Yk1(), listBl12, vm.Zk1(), mapJ02));
            }
        } else {
            InterfaceC20941316qO interfaceC20941316qO2 = vm.h;
            if (interfaceC20941316qO2 != null) {
                interfaceC20941316qO2.LIZJ(4, "show_multi_pk_mode_panel");
            }
        }
        C210076172p c210076172pLJJI = C20901916k2.LJJI();
        if (c210076172pLJJI != null && (interfaceC1162704ZyZk1 = c210076172pLJJI.Zk1()) != null && (observableOnValueChanged = interfaceC1162704ZyZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(vm, 179), 370))) != null) {
            vm.e.add(disposableSubscribe);
        }
        getVm().b = this.battleConfigSetting;
        getVm().c = this.npkInvitePageSource;
        getVm().a.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 63));
        RxUtilKt.LIZIZ(getVm().d.subscribe(new AActionS602S0100000_43(this, 25)), this.cd);
    }

    public static final void onViewCreated$lambda$6(MultiAnchorTeamPkLaunchDialogV2 multiAnchorTeamPkLaunchDialogV2, View view) {
        InterfaceC20906416kl interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI();
        if (interfaceC20906416klLJJIFFI != null) {
            interfaceC20906416klLJJIFFI.mf(0, -1);
        }
        multiAnchorTeamPkLaunchDialogV2.dismiss();
    }

    public static final void onCreate$lambda$2(MultiAnchorTeamPkLaunchDialogV2 multiAnchorTeamPkLaunchDialogV2, C210115174c c210115174c) {
        multiAnchorTeamPkLaunchDialogV2.teamMatchData = c210115174c;
        if (c210115174c != null) {
            ArrayList arrayList = new ArrayList(c210115174c.LIZIZ);
            ArrayList arrayList2 = new ArrayList(c210115174c.LIZJ);
            ((TeamPkMatchView) multiAnchorTeamPkLaunchDialogV2._$_findCachedViewById(R.id.avz)).setChangeTeamSupportCallback(multiAnchorTeamPkLaunchDialogV2);
            ((TeamPkMatchView) multiAnchorTeamPkLaunchDialogV2._$_findCachedViewById(R.id.avz)).I1(arrayList, arrayList2);
        }
        multiAnchorTeamPkLaunchDialogV2.updateStartPk();
    }

    public static final Unit onViewCreated$lambda$4(MultiAnchorTeamPkLaunchDialogV2 multiAnchorTeamPkLaunchDialogV2, View it) {
        IBattleShellConfig shellConfig;
        Intrinsics.checkNotNullParameter(it, "it");
        IBattleConfigSetting iBattleConfigSetting = multiAnchorTeamPkLaunchDialogV2.battleConfigSetting;
        if (iBattleConfigSetting != null) {
            shellConfig = iBattleConfigSetting.getShellConfig();
        } else {
            shellConfig = null;
        }
        if (multiAnchorTeamPkLaunchDialogV2.isShellPk() && shellConfig != null) {
            multiAnchorTeamPkLaunchDialogV2.startShellPk(shellConfig);
        } else {
            multiAnchorTeamPkLaunchDialogV2.startPk(multiAnchorTeamPkLaunchDialogV2.battleConfigSetting);
        }
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((TeamPkMatchView) _$_findCachedViewById(R.id.avz)).setBattleConfigSetting(this.battleConfigSetting);
        ((TextView) _$_findCachedViewById(R.id.tiv)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119cdd, getShortPlayName()));
        ((TextView) _$_findCachedViewById(R.id.yy1)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119cc2, getShortPlayName()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.yy1), C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 186)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ssz), new ACListenerS80S0100000_43(this, 73));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.anp), new ACListenerS80S0100000_43(this, 74));
        C20955616sh c20955616shLJJJLIIL = C20901916k2.LJJJLIIL();
        if (c20955616shLJJJLIIL != null) {
            c20955616shLJJJLIIL.LJI("team_pk");
        }
        C21223317um.LIZLLL("ttlive_anchor_link_multi_pk", "MultiAnchorTeamPkLaunchDialogV2 show");
        AnonymousClass1742 anonymousClass1742 = this.metricUtil;
        anonymousClass1742.getClass();
        anonymousClass1742.LIZJ = Long.valueOf(System.currentTimeMillis());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d3f9d, viewGroup);
    }

    private final void openTeamBattle(AnonymousClass1744 anonymousClass1744, C20926816o3 c20926816o3, long j) {
        ICustomConfig iCustomConfig;
        IBattleShellConfig iBattleShellConfig;
        ISpecifyGiftConfig iSpecifyGiftConfig;
        AnonymousClass1747 anonymousClass1747;
        List<IAnchorLinkUser> listEB0 = getVm().eB0();
        C20927916oE c20927916oE = null;
        if ((anonymousClass1744 instanceof AnonymousClass1747) && (anonymousClass1747 = (AnonymousClass1747) anonymousClass1744) != null) {
            iCustomConfig = anonymousClass1747.LIZIZ;
        } else {
            iCustomConfig = null;
        }
        if (anonymousClass1744 instanceof AnonymousClass1748) {
            iBattleShellConfig = ((AnonymousClass1748) anonymousClass1744).LIZIZ;
        } else {
            iBattleShellConfig = null;
        }
        if (anonymousClass1744 instanceof AnonymousClass1749) {
            iSpecifyGiftConfig = ((AnonymousClass1749) anonymousClass1744).LIZIZ;
        } else {
            iSpecifyGiftConfig = null;
        }
        PkBaseDataContext.PKModType pKModType = PkBaseDataContext.PKModType.Default;
        C20927316o8 c20927316o8 = new C20927316o8(PlayMode.TEAM_PK, listEB0.size(), getAnchorIds(listEB0));
        if (iCustomConfig != null) {
            c20927916oE = new C20927916oE(iCustomConfig);
        }
        c20926816o3.al1(new C20927216o7(pKModType, j, c20927316o8, null, null, c20927916oE, iBattleShellConfig, iSpecifyGiftConfig, anonymousClass1744, this.metricUtil.LIZ(), new AnonymousClass1743() { // from class: X.174K
        }), new InterfaceC20929516oU() { // from class: X.1746
            @Override // X.InterfaceC20929516oU
            public final void onFailed() {
                this.LIZ.getVm().d.onComplete();
            }

            @Override // X.InterfaceC20929516oU
            public final void onSuccess() {
                this.LIZ.getVm().d.onComplete();
            }
        });
    }

    private final void startPkInner(String str, String str2, AnonymousClass1744 anonymousClass1744, long j) {
        boolean z;
        List<IAnchorLinkUser> listLIZ;
        List<IAnchorLinkUser> listLIZ2;
        InterfaceC20941316qO interfaceC20941316qO = getVm().h;
        if (interfaceC20941316qO != null && (listLIZ2 = interfaceC20941316qO.LIZ()) != null) {
            Iterator<T> it = listLIZ2.iterator();
            while (it.hasNext()) {
                if (((IAnchorLinkUser) it.next()).getRoleType() != 4) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        if (z) {
            C20920816n5 c20920816n5LJJJJJL = C20901916k2.LJJJJJL();
            if (c20920816n5LJJJJJL != null) {
                c20920816n5LJJJJJL.LJII(0, Integer.valueOf(getVm().eB0().size()), getVm().c, "team_pk");
            }
            logStartPk(false);
            C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ab2, str), 0);
            return;
        }
        InterfaceC20941316qO interfaceC20941316qO2 = getVm().h;
        if (interfaceC20941316qO2 != null && (listLIZ = interfaceC20941316qO2.LIZ()) != null) {
            Iterator<T> it2 = listLIZ.iterator();
            while (it2.hasNext()) {
                if (((IAnchorLinkUser) it2.next()).getRoleType() == 4) {
                    C20920816n5 c20920816n5LJJJJJL2 = C20901916k2.LJJJJJL();
                    if (c20920816n5LJJJJJL2 != null) {
                        c20920816n5LJJJJJL2.LJII(0, Integer.valueOf(getVm().eB0().size()), getVm().c, "team_pk");
                    }
                    logStartPk(false);
                    C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ab1, str), 0);
                    return;
                }
            }
        }
        C210115174c c210115174c = this.teamMatchData;
        if (c210115174c != null) {
            List<C210116174d> list = c210115174c.LIZIZ;
            List<C210116174d> list2 = c210115174c.LIZJ;
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) list2;
                if (arrayList2.size() > 0 && arrayList.size() + arrayList2.size() <= 2) {
                    C20920816n5 c20920816n5LJJJJJL3 = C20901916k2.LJJJJJL();
                    if (c20920816n5LJJJJJL3 != null) {
                        c20920816n5LJJJJJL3.LJII(0, Integer.valueOf(getVm().eB0().size()), getVm().c, "team_pk");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append("需至少>2人方可开始");
                    C21198317qk.LIZIZ(StringBuilderCache.release(sb), 0);
                    logStartPk(false);
                    return;
                }
            }
            if (arrayList.size() == 0 || ((ArrayList) list2).size() == 0) {
                C20920816n5 c20920816n5LJJJJJL4 = C20901916k2.LJJJJJL();
                if (c20920816n5LJJJJJL4 != null) {
                    c20920816n5LJJJJJL4.LJII(0, Integer.valueOf(getVm().eB0().size()), getVm().c, "team_pk");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append("组队对抗，需双方阵营均>0人方可开始");
                C21198317qk.LIZIZ(StringBuilderCache.release(sb2), 0);
                logStartPk(false);
                return;
            }
        }
        if (!this.canStartPk) {
            C20920816n5 c20920816n5LJJJJJL5 = C20901916k2.LJJJJJL();
            if (c20920816n5LJJJJJL5 != null) {
                c20920816n5LJJJJJL5.LJII(0, Integer.valueOf(getVm().eB0().size()), getVm().c, "team_pk");
            }
            logStartPk(false);
            return;
        }
        C20920816n5 c20920816n5LJJJJJL6 = C20901916k2.LJJJJJL();
        if (c20920816n5LJJJJJL6 != null) {
            c20920816n5LJJJJJL6.LJII(1, Integer.valueOf(getVm().eB0().size()), getVm().c, "team_pk");
        }
        C20926816o3 c20926816o3LJJIJ = C20901916k2.LJJIJ();
        if (c20926816o3LJJIJ != null) {
            openTeamBattle(anonymousClass1744, c20926816o3LJJIJ, j);
        }
    }
}
