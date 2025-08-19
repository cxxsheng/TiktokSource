package com.bytedance.android.live.revlink.impl.multianchor.dialog.pk;

import X.AnonymousClass1742;
import X.AnonymousClass1744;
import X.AnonymousClass1747;
import X.AnonymousClass1748;
import X.C05F3;
import X.C1486680ogJ;
import X.C15979067i;
import X.C1639270seQ;
import X.C1758210vkG;
import X.C20901916k2;
import X.C20920816n5;
import X.C20926816o3;
import X.C20927216o7;
import X.C20927316o8;
import X.C20927916oE;
import X.C20929316oS;
import X.C20955616sh;
import X.C210110173x;
import X.C210112173z;
import X.C21223317um;
import X.C2481609hD;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1641580si9;
import X.InterfaceC20906416kl;
import X.InterfaceC20929516oU;
import X.InterfaceC20941316qO;
import Y.AActionS602S0100000_43;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.multianchor.pk.PkSwitchMultiSelectPkView;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.ICustomConfig;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiAnchorPersonalPkLaunchDialogV2 extends LinkCommonDialogFragment {
    public boolean canStartPk;
    public final AnonymousClass1742 metricUtil;
    public C210112173z multiData;
    public String npkInvitePageSource;
    public Long startPanelShowTime;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy vm$delegate = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 107));
    public final CompositeDisposable cd = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public String getDegradeTag() {
        return "anchor_multi_launch";
    }

    public final String getNpkInvitePageSource() {
        return this.npkInvitePageSource;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    private final C210110173x getVm() {
        return (C210110173x) this.vm$delegate.getValue();
    }

    private final long getDecideDuration() {
        long jLongValue;
        AnonymousClass1742 anonymousClass1742 = this.metricUtil;
        if (anonymousClass1742 != null) {
            return anonymousClass1742.LIZ();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = this.startPanelShowTime;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return jCurrentTimeMillis - jLongValue;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        AnonymousClass1742 anonymousClass1742 = this.metricUtil;
        if (anonymousClass1742 != null) {
            anonymousClass1742.LIZIZ();
        }
        this.cd.dispose();
        C21223317um.LIZLLL("ttlive_anchor_link_multi_pk", "MultiAnchorPersonalPkLaunchDialogV2 dismissed");
        _$_clearFindViewByIdCache();
    }

    private final void updateStartPk() {
        int size;
        boolean z;
        List arrayList;
        List<IAnchorLinkUser> list;
        C210112173z c210112173z = this.multiData;
        if (c210112173z != null && (list = c210112173z.LIZ) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size > 2) {
            z = true;
        } else {
            z = false;
        }
        this.canStartPk = z;
        C210112173z c210112173z2 = this.multiData;
        if (c210112173z2 == null || (arrayList = c210112173z2.LIZ) == null) {
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((IAnchorLinkUser) it.next()).getStatus() != 2) {
                this.canStartPk = false;
            }
        }
        updateStartBtn(this.canStartPk);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startPk() {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorPersonalPkLaunchDialogV2.startPk():void");
    }

    public final void setNpkInvitePageSource(String str) {
        this.npkInvitePageSource = str;
    }

    public final void setPageSource(String npkInvitePageSource) {
        Intrinsics.checkNotNullParameter(npkInvitePageSource, "npkInvitePageSource");
        this.npkInvitePageSource = npkInvitePageSource;
    }

    public final void updatePanelStartTime(long j) {
        this.startPanelShowTime = Long.valueOf(j);
    }

    public static final C210110173x vm_delegate$lambda$0(MultiAnchorPersonalPkLaunchDialogV2 multiAnchorPersonalPkLaunchDialogV2) {
        return (C210110173x) ViewModelProviders.of(multiAnchorPersonalPkLaunchDialogV2).get(C210110173x.class);
    }

    private final void updateStartBtn(boolean z) {
        if (z) {
            _$_findCachedViewById(R.id.yy1).setBackgroundResource(R.drawable.__res_0x7f086423);
        } else {
            _$_findCachedViewById(R.id.yy1).setBackgroundResource(R.drawable.__res_0x7f086544);
        }
    }

    public MultiAnchorPersonalPkLaunchDialogV2(AnonymousClass1742 anonymousClass1742) {
        this.metricUtil = anonymousClass1742;
    }

    private final List<String> getAnchorIds(List<? extends IAnchorLinkUser> list) {
        String strLIZ;
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        Iterator<? extends IAnchorLinkUser> it = list.iterator();
        while (it.hasNext()) {
            IBaseUser user = it.next().getUser();
            if (user != null && (strLIZ = C1639270seQ.LIZ(user)) != null) {
                arrayList.add(strLIZ);
            }
        }
        return arrayList;
    }

    private final void logStartPk(boolean z) {
        C20920816n5 c20920816n5LJJJJJL = C20901916k2.LJJJJJL();
        if (c20920816n5LJJJJJL != null) {
            c20920816n5LJJJJJL.LJIIIIZZ(z, getVm().eB0().size(), getVm().eB0().size(), PlayMode.PERSONAL_PK);
        }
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

    @Override // com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        List<IAnchorLinkUser> listLLILZIL;
        Disposable disposableSubscribe;
        super.onCreate(bundle);
        C210110173x vm = getVm();
        InterfaceC20941316qO interfaceC20941316qO = vm.f;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJIJ(vm.g);
        }
        InterfaceC1641580si9 interfaceC1641580si9 = vm.e;
        if (interfaceC1641580si9 != null) {
            C2481609hD.LIZIZ.getClass();
            Observable observableI91 = interfaceC1641580si9.i91(C2481609hD.LJFF, false, null);
            if (observableI91 != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new MultiAnchorPersonalPkLaunchViewModel$attach$1(vm), 372))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, vm.d);
            }
        }
        InterfaceC20941316qO interfaceC20941316qO2 = vm.f;
        if (interfaceC20941316qO2 != null && (listLLILZIL = interfaceC20941316qO2.LLILZIL()) != null) {
            vm.a.postValue(new C210112173z(listLLILZIL));
        }
        getVm().b = this.npkInvitePageSource;
        getVm().a.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 57));
        RxUtilKt.LIZIZ(getVm().c.subscribe(new AActionS602S0100000_43(this, 24)), this.cd);
    }

    public static final Unit onViewCreated$lambda$3(MultiAnchorPersonalPkLaunchDialogV2 multiAnchorPersonalPkLaunchDialogV2, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        multiAnchorPersonalPkLaunchDialogV2.startPk();
        return Unit.INSTANCE;
    }

    public static final void onViewCreated$lambda$5(MultiAnchorPersonalPkLaunchDialogV2 multiAnchorPersonalPkLaunchDialogV2, View view) {
        InterfaceC20906416kl interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI();
        if (interfaceC20906416klLJJIFFI != null) {
            interfaceC20906416klLJJIFFI.mf(0, -1);
        }
        multiAnchorPersonalPkLaunchDialogV2.dismiss();
    }

    public static final void onCreate$lambda$1(MultiAnchorPersonalPkLaunchDialogV2 multiAnchorPersonalPkLaunchDialogV2, C210112173z c210112173z) {
        List<IAnchorLinkUser> listEmptyList;
        multiAnchorPersonalPkLaunchDialogV2.multiData = c210112173z;
        PkSwitchMultiSelectPkView pkSwitchMultiSelectPkView = (PkSwitchMultiSelectPkView) multiAnchorPersonalPkLaunchDialogV2._$_findCachedViewById(R.id.avz);
        if (c210112173z == null || (listEmptyList = c210112173z.LIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null) {
            interfaceC1487320ohL.getDataCenter();
        }
        pkSwitchMultiSelectPkView.LIZ(listEmptyList);
        multiAnchorPersonalPkLaunchDialogV2.updateStartPk();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.yy1), C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 178)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ssz), new ACListenerS80S0100000_43(this, 64));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.anp), new ACListenerS80S0100000_43(this, 66));
        C20955616sh c20955616shLJJJLIIL = C20901916k2.LJJJLIIL();
        if (c20955616shLJJJLIIL != null) {
            c20955616shLJJJLIIL.LJI("routine_pk");
        }
        C21223317um.LIZLLL("ttlive_anchor_link_multi_pk", "MultiAnchorPersonalPkLaunchDialogV2 show");
        AnonymousClass1742 anonymousClass1742 = this.metricUtil;
        if (anonymousClass1742 != null) {
            anonymousClass1742.LIZJ = Long.valueOf(System.currentTimeMillis());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d3f9c, viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void openPersonalBattle(AnonymousClass1744 anonymousClass1744, C20926816o3 c20926816o3, long j) {
        ICustomConfig iCustomConfig;
        C20927916oE c20927916oE;
        AnonymousClass1747 anonymousClass1747;
        List<IAnchorLinkUser> listEB0 = getVm().eB0();
        IBattleShellConfig iBattleShellConfig = null;
        if ((anonymousClass1744 instanceof AnonymousClass1747) && (anonymousClass1747 = (AnonymousClass1747) anonymousClass1744) != null) {
            iCustomConfig = anonymousClass1747.LIZIZ;
        } else {
            iCustomConfig = null;
        }
        PkBaseDataContext.PKModType pKModType = PkBaseDataContext.PKModType.Default;
        C20927316o8 c20927316o8 = new C20927316o8(PlayMode.PERSONAL_PK, listEB0.size(), getAnchorIds(listEB0));
        C1758210vkG c1758210vkG = null;
        Object[] objArr = 0;
        if (iCustomConfig != null) {
            c20927916oE = new C20927916oE(iCustomConfig);
        } else {
            c20927916oE = null;
        }
        if (anonymousClass1744 instanceof AnonymousClass1748) {
            iBattleShellConfig = ((AnonymousClass1748) anonymousClass1744).LIZIZ;
        }
        c20926816o3.al1(new C20927216o7(pKModType, j, c20927316o8, c1758210vkG, objArr == true ? 1 : 0, c20927916oE, iBattleShellConfig, anonymousClass1744, getDecideDuration(), C20929316oS.LIZJ), new InterfaceC20929516oU() { // from class: X.16rH
            @Override // X.InterfaceC20929516oU
            public final void onFailed() {
                InterfaceC20906416kl interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI();
                if (interfaceC20906416klLJJIFFI != null) {
                    interfaceC20906416klLJJIFFI.rg();
                }
            }

            @Override // X.InterfaceC20929516oU
            public final void onSuccess() {
                InterfaceC20906416kl interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI();
                if (interfaceC20906416klLJJIFFI != null) {
                    interfaceC20906416klLJJIFFI.rg();
                }
            }
        });
    }
}
