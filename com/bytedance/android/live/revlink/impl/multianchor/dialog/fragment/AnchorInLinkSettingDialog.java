package com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment;

import X.AbstractC1443570nYm;
import X.AbstractC20930516oe;
import X.AnonymousClass1701;
import X.AnonymousClass1768;
import X.C05F3;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1579790r6U;
import X.C1614380s0H;
import X.C1636420sZp;
import X.C1637570sbg;
import X.C1639270seQ;
import X.C1641610siC;
import X.C170G;
import X.C17G4;
import X.C17MR;
import X.C20467914wE;
import X.C20868716eg;
import X.C20874816ff;
import X.C20875116fi;
import X.C20875616fn;
import X.C20876516fw;
import X.C20876916g0;
import X.C20881216gh;
import X.C20900016jj;
import X.C20901916k2;
import X.C20902216k5;
import X.C20903316kG;
import X.C20903816kL;
import X.C20921316nA;
import X.C20936016pX;
import X.C20952016s7;
import X.C20954316sU;
import X.C20982016wx;
import X.C20986716xi;
import X.C210103173q;
import X.C21198317qk;
import X.C21223317um;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1487320ohL;
import X.InterfaceC20867216eR;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20906416kl;
import X.InterfaceC20907116ks;
import X.InterfaceC20912116lg;
import X.InterfaceC20941316qO;
import X.InterfaceC20981816wv;
import X.InterfaceC210069172i;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS2S0010000_43;
import Y.AObjectS332S0100000_43;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.MultiLinkConfig;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.MultiLinkConfigManager;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInLinkSettingDialog;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnchorInLinkSettingDialog extends LinkCommonDialogFragment {
    public static final C210103173q Companion = new C210103173q();
    public Switch allowApplySwitch;
    public Switch allowInviteSwitch;
    public View applySwitchContainer;
    public Switch autoStartPropCard;
    public boolean backToLynxRule;
    public View btnBack;
    public TextView btnClearExtScore;
    public long channelId;
    public ViewGroup clearExtScoreLayout;
    public Switch enlargeSwitch;
    public View inviteSwitchContainer;
    public boolean isAnchor;
    public final boolean isMoreThan4;
    public IRoom room;
    public FrameLayout showExtScoreSwitchContainer;
    public Switch switchShowExtScore;
    public View switchShowExtScoreContainer;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final CompositeDisposable cd = new CompositeDisposable();
    public boolean isOrganizer = true;

    @JvmStatic
    public static final AnchorInLinkSettingDialog newInstance(IRoom iRoom, boolean z, boolean z2) {
        Companion.getClass();
        return C210103173q.LIZ(iRoom, z, z2);
    }

    private final C20876516fw getControlContext() {
        return C20901916k2.LJJIIJ();
    }

    private final C20875616fn getInteractionDataContext() {
        return C20901916k2.LJJJJLI();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final boolean canShowExtScore() {
        C20875616fn interactionDataContext = getInteractionDataContext();
        if (interactionDataContext == null || !interactionDataContext.Zk1()) {
            return false;
        }
        return true;
    }

    private final MultiLinkConfigManager getConfigManager() {
        InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
        if (interfaceC20907116ksLJIJI != null) {
            return interfaceC20907116ksLJIJI.H9();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.cd.dispose();
    }

    private final boolean isMobileHorizontal() {
        IRoom iRoom = this.room;
        if (iRoom == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            iRoom = null;
        }
        IRoomSpecificSceneTypeInfo sceneTypeInfo = iRoom.getSceneTypeInfo();
        if (sceneTypeInfo == null || sceneTypeInfo.isLandscapeVerticalRoom() != 1) {
            return false;
        }
        return true;
    }

    public AnchorInLinkSettingDialog() {
        C20902216k5 c20902216k5LJJIIZ;
        boolean z = C170G.LIZ;
        this.isMoreThan4 = C170G.LIZ && (c20902216k5LJJIIZ = C20901916k2.LJJIIZ()) != null && c20902216k5LJJIIZ.LIZLLL();
    }

    private final boolean isOrganizer() {
        InterfaceC20941316qO linkUserCenter;
        if (C20982016wx.LIZLLL()) {
            InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
            if (interfaceC210069172iLJJIZ != null && (linkUserCenter = interfaceC210069172iLJJIZ.getLinkUserCenter()) != null && linkUserCenter.LLILLJJLI(C20986716xi.LIZJ())) {
                return true;
            }
            return false;
        }
        return C20982016wx.LJ();
    }

    private final void clearExtScore() {
        long jLIZJ;
        Disposable disposableSubscribe;
        InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            jLIZJ = c20903816kLLJIIIZ.LIZJ();
        } else {
            jLIZJ = 0;
        }
        IRoom iRoom = this.room;
        if (iRoom == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            iRoom = null;
        }
        Observable observableLJJIIZI = interfaceC20981816wvLIZ.LJJIIZI(jLIZJ, iRoom.getId(), false, true);
        if (observableLJJIIZI != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableLJJIIZI.compose(new C945080aal());
            if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(49), 232), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(50), 234))) != null) {
                this.cd.add(disposableSubscribe);
            }
        }
    }

    public static final Unit clearExtScore$lambda$38(ExtraResponse extraResponse) {
        C21198317qk.LIZ(R.string.__res_0x7f118f12, 0);
        C21223317um.LIZLLL("ttlive_anchor_link", "clear ext score success");
        C20876916g0 c20876916g0LJJJJLL = C20901916k2.LJJJJLL();
        if (c20876916g0LJJJJLL != null) {
            c20876916g0LJJJJLL.LJIIL(null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit clearExtScore$lambda$40(Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear ext score failed ");
        sb.append(th);
        C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb), null);
        C20876916g0 c20876916g0LJJJJLL = C20901916k2.LJJJJLL();
        if (c20876916g0LJJJJLL != null) {
            c20876916g0LJJJJLL.LJIIL(th);
        }
        if (th instanceof ApiServerException) {
            C21198317qk.LIZIZ(((ApiServerException) th).getPrompt(), 0);
        }
        return Unit.INSTANCE;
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

    private final void updateShowExtScoreSetting(boolean z) {
        long jLIZJ;
        Disposable disposableSubscribe;
        InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
        boolean z2 = !z;
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            jLIZJ = c20903816kLLJIIIZ.LIZJ();
        } else {
            jLIZJ = 0;
        }
        IRoom iRoom = this.room;
        if (iRoom == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            iRoom = null;
        }
        Observable observableLJJIIZI = interfaceC20981816wvLIZ.LJJIIZI(jLIZJ, iRoom.getId(), z2, false);
        if (observableLJJIIZI != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableLJJIIZI.compose(new C945080aal());
            if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 0), 228), new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 1), 230))) != null) {
                this.cd.add(disposableSubscribe);
            }
        }
    }

    private final void logClickEvent(String buttonType) {
        String str;
        C20874816ff c20874816ffS1;
        String str2;
        if (this.backToLynxRule) {
            str = "rule_panel";
        } else {
            str = "connection_panel";
        }
        C20875616fn c20875616fnLJJJJLI = C20901916k2.LJJJJLI();
        String strGl1 = null;
        if (c20875616fnLJJJJLI != null) {
            IRoom iRoom = this.room;
            if (iRoom == null) {
                Intrinsics.throwUninitializedPropertyAccessException("room");
                iRoom = null;
            }
            strGl1 = c20875616fnLJJJJLI.gl1(C1639270seQ.LIZ(iRoom.getOwner()));
        }
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (c20874816ffS1 = interfaceC20901816k1LJIIJ.S1()) != null) {
            boolean zCanShowExtScore = canShowExtScore();
            Intrinsics.checkNotNullParameter(buttonType, "buttonType");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("request_page", str);
            if (zCanShowExtScore) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            linkedHashMap.put("value_show_switch", str2);
            if (strGl1 == null) {
                strGl1 = "";
            }
            linkedHashMap.put("value", strGl1);
            linkedHashMap.put("invitee_value", c20874816ffS1.LIZ());
            linkedHashMap.put("button_type", buttonType);
            c20874816ffS1.LIZIZ(linkedHashMap);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_setting_panel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtHl1;
        Observable<Integer> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        NextLiveData<C20881216gh> nextLiveDataSk1;
        Observable observableLIZ;
        Disposable disposableSubscribe4;
        super.onCreate(bundle);
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataSk1 = interfaceC20896516jALIZ.sk1()) != null && (observableLIZ = C1614380s0H.LIZ(nextLiveDataSk1)) != null && (disposableSubscribe4 = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 68), 235))) != null) {
            this.cd.add(disposableSubscribe4);
        }
        C20875616fn interactionDataContext = getInteractionDataContext();
        if (interactionDataContext != null && (interfaceC1162204ZtHl1 = interactionDataContext.hl1()) != null && (observableOnValueChanged3 = interfaceC1162204ZtHl1.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 78), 238))) != null) {
            this.cd.add(disposableSubscribe3);
        }
        C20876516fw controlContext = getControlContext();
        if (controlContext != null && (interfaceC1162204ZtBl1 = controlContext.bl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtBl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 79), 239))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.cd);
        }
        C20876516fw controlContext2 = getControlContext();
        if (controlContext2 != null && (interfaceC1162204ZtCl1 = controlContext2.cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 82), ReportExperiment.MASK_REPORT))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
    }

    public static final Unit onViewCreated$lambda$17$lambda$11(boolean z, ExtraResponse extraResponse) {
        AnonymousClass1768.LJJIIJ(z);
        if (z) {
            C21198317qk.LIZ(R.string.__res_0x7f119f83, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Unit onViewCreated$lambda$21(AnchorInLinkSettingDialog anchorInLinkSettingDialog, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        anchorInLinkSettingDialog.logClickEvent("reset");
        anchorInLinkSettingDialog.clearExtScore();
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$0(AnchorInLinkSettingDialog anchorInLinkSettingDialog, AbstractC1443570nYm abstractC1443570nYm) {
        Intrinsics.checkNotNull(abstractC1443570nYm);
        C20881216gh c20881216gh = (C20881216gh) C1579790r6U.LIZIZ(abstractC1443570nYm);
        if (c20881216gh != null && !c20881216gh.LIZIZ && !c20881216gh.LIZJ) {
            anchorInLinkSettingDialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$6(AnchorInLinkSettingDialog anchorInLinkSettingDialog, Boolean bool) {
        Switch r1 = anchorInLinkSettingDialog.allowApplySwitch;
        if (r1 != null) {
            r1.setChecked(!Intrinsics.areEqual(bool, Boolean.TRUE));
        }
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$8(AnchorInLinkSettingDialog anchorInLinkSettingDialog, Boolean bool) {
        Switch r1 = anchorInLinkSettingDialog.allowInviteSwitch;
        if (r1 != null) {
            r1.setChecked(!Intrinsics.areEqual(bool, Boolean.TRUE));
        }
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$3(AnchorInLinkSettingDialog anchorInLinkSettingDialog, Integer num) {
        Intrinsics.checkNotNull(num);
        boolean zLIZ = C20875116fi.LIZ(num.intValue());
        Switch r0 = anchorInLinkSettingDialog.switchShowExtScore;
        ViewGroup viewGroup = null;
        if (r0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchShowExtScore");
            r0 = null;
        }
        r0.setChecked(zLIZ);
        ViewGroup viewGroup2 = anchorInLinkSettingDialog.clearExtScoreLayout;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearExtScoreLayout");
        } else {
            viewGroup = viewGroup2;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(viewGroup, zLIZ);
        return Unit.INSTANCE;
    }

    public static final Unit onViewCreated$lambda$10(AnchorInLinkSettingDialog anchorInLinkSettingDialog, View it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        Switch r0 = anchorInLinkSettingDialog.switchShowExtScore;
        if (r0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchShowExtScore");
            r0 = null;
        }
        boolean z = !r0.isChecked();
        anchorInLinkSettingDialog.updateShowExtScoreSetting(z);
        if (z) {
            str = "turn_on";
        } else {
            str = "turn_off";
        }
        anchorInLinkSettingDialog.logClickEvent(str);
        return Unit.INSTANCE;
    }

    public static final Unit updateShowExtScoreSetting$lambda$33(boolean z, ExtraResponse extraResponse) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSetting showScore=");
        sb.append(z);
        sb.append(" success");
        C21223317um.LIZLLL("ttlive_anchor_link", StringBuilderCache.release(sb));
        C20876916g0 c20876916g0LJJJJLL = C20901916k2.LJJJJLL();
        if (c20876916g0LJJJJLL != null) {
            c20876916g0LJJJJLL.LJIILIIL(null, z);
        }
        return Unit.INSTANCE;
    }

    public static final Unit updateShowExtScoreSetting$lambda$35(boolean z, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSetting showScore=");
        sb.append(z);
        sb.append(" failed ");
        sb.append(th);
        C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb), null);
        C20876916g0 c20876916g0LJJJJLL = C20901916k2.LJJJJLL();
        if (c20876916g0LJJJJLL != null) {
            c20876916g0LJJJJLL.LJIILIIL(th, z);
        }
        if (th instanceof ApiServerException) {
            C21198317qk.LIZIZ(((ApiServerException) th).getPrompt(), 0);
        }
        return Unit.INSTANCE;
    }

    public static final Unit onViewCreated$lambda$24(AnchorInLinkSettingDialog anchorInLinkSettingDialog, View it) {
        boolean z;
        String str;
        C20876516fw c20876516fwD1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Intrinsics.checkNotNullParameter(it, "it");
        Switch r0 = anchorInLinkSettingDialog.allowInviteSwitch;
        boolean z2 = true;
        if (r0 != null && r0.isChecked()) {
            z = true;
        } else {
            z = false;
        }
        MultiLinkConfigManager configManager = anchorInLinkSettingDialog.getConfigManager();
        if (configManager != null) {
            MultiLinkConfig multiLinkConfig = MultiLinkConfig.FORBID_INVITE;
            InterfaceC20901816k1 interfaceC20901816k1 = configManager.LIZIZ;
            if (interfaceC20901816k1 == null || (c20876516fwD1 = interfaceC20901816k1.d1()) == null || (interfaceC1162204ZtBl1 = c20876516fwD1.bl1()) == null || !interfaceC1162204ZtBl1.getValue().booleanValue()) {
                z2 = false;
            }
            configManager.LIZIZ(multiLinkConfig, z2, z);
        }
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            if (z) {
                str = "shut";
            } else {
                str = "open";
            }
            c20921316nALJIL.LIZ("invite_right", str);
        }
        return Unit.INSTANCE;
    }

    public static final Unit onViewCreated$lambda$25(AnchorInLinkSettingDialog anchorInLinkSettingDialog, View it) {
        boolean z;
        String str;
        C20876516fw c20876516fwD1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Intrinsics.checkNotNullParameter(it, "it");
        Switch r0 = anchorInLinkSettingDialog.allowApplySwitch;
        boolean z2 = true;
        if (r0 != null && r0.isChecked()) {
            z = true;
        } else {
            z = false;
        }
        MultiLinkConfigManager configManager = anchorInLinkSettingDialog.getConfigManager();
        if (configManager != null) {
            MultiLinkConfig multiLinkConfig = MultiLinkConfig.FORBID_APPLY;
            InterfaceC20901816k1 interfaceC20901816k1 = configManager.LIZIZ;
            if (interfaceC20901816k1 == null || (c20876516fwD1 = interfaceC20901816k1.d1()) == null || (interfaceC1162204ZtCl1 = c20876516fwD1.cl1()) == null || !interfaceC1162204ZtCl1.getValue().booleanValue()) {
                z2 = false;
            }
            configManager.LIZIZ(multiLinkConfig, z, z2);
        }
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            if (z) {
                str = "shut";
            } else {
                str = "open";
            }
            c20921316nALJIL.LIZ("apply_right", str);
        }
        return Unit.INSTANCE;
    }

    public static final Unit onViewCreated$lambda$32$lambda$26(boolean z, ExtraResponse extraResponse) {
        RevPkState revPkStateLIZJ;
        InterfaceC20912116lg interfaceC20912116lgU1;
        LiveData<AbstractC20930516oe> liveDataN61;
        AbstractC20930516oe value;
        AnonymousClass1768.LJJIJIIJI(z);
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ == null || (interfaceC20912116lgU1 = interfaceC20901816k1LJIIJ.U1()) == null || (liveDataN61 = interfaceC20912116lgU1.n61()) == null || (value = liveDataN61.getValue()) == null || (revPkStateLIZJ = value.LIZJ()) == null) {
            revPkStateLIZJ = RevPkState.DISABLE;
        }
        if (revPkStateLIZJ != RevPkState.FINISHED && revPkStateLIZJ != RevPkState.DISABLE) {
            if (!z) {
                C21198317qk.LIZ(R.string.__res_0x7f118eef, 0);
            } else {
                C21198317qk.LIZ(R.string.__res_0x7f118ef0, 0);
            }
        } else if (!z) {
            C21198317qk.LIZ(R.string.__res_0x7f119548, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Unit onViewCreated$lambda$22(AnchorInLinkSettingDialog anchorInLinkSettingDialog, View it) {
        InterfaceC20906416kl interfaceC20906416klLJJIFFI;
        C20874816ff c20874816ffS1;
        C17G4 roomContext;
        Intrinsics.checkNotNullParameter(it, "it");
        anchorInLinkSettingDialog.dismiss();
        boolean zQv = false;
        if (anchorInLinkSettingDialog.backToLynxRule) {
            InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
            if (interfaceC20901816k1LJIIJ != null && (c20874816ffS1 = interfaceC20901816k1LJIIJ.S1()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("click_anchor_id", "");
                linkedHashMap.put("value", "");
                linkedHashMap.put("request_page", "setting_panel");
                InterfaceC1487320ohL interfaceC1487320ohL = c20874816ffS1.LIZ;
                if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
                    zQv = roomContext.Qv();
                }
                if (zQv) {
                    linkedHashMap.put("user_type", "0");
                    c20874816ffS1.LIZIZ(linkedHashMap);
                    C1148580fsz c1148580fsz = new C1148580fsz();
                    new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                    C20936016pX c20936016pX = new C20936016pX();
                    c20936016pX.LIZIZ(LogCommon.ROOM);
                    ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                    RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                    ScopeManager.LIZ.getClass();
                    Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                    if (objLJFF != null) {
                        ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_value_rule_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                    }
                } else {
                    linkedHashMap.put("user_type", ProfileManager.VERSION);
                    C1148580fsz c1148580fsz2 = new C1148580fsz();
                    new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(linkedHashMap);
                    C20936016pX c20936016pX2 = new C20936016pX();
                    c20936016pX2.LIZIZ(LogCommon.ROOM);
                    c20936016pX2.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                    ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
                    RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
                    ScopeManager.LIZ.getClass();
                    Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
                    if (objLJFF2 != null) {
                        ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_connection_value_rule_show", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                    }
                }
            }
            boolean zIsOrganizer = anchorInLinkSettingDialog.isOrganizer();
            C20467914wE c20467914wE = C20467914wE.LIZ;
            c20467914wE.getClass();
            C1641610siC c1641610siC = new C1641610siC((String) C20467914wE.LJFF.getValue(c20467914wE, C20467914wE.LIZIZ[3]));
            c1641610siC.LIZLLL("url").LIZIZ("is_organizer", String.valueOf(zIsOrganizer));
            C17MR.LIZ(C1636420sZp.LIZIZ(c1641610siC.toString(), MapsKt__MapsKt.emptyMap()));
            return Unit.INSTANCE;
        }
        if ((C20982016wx.LIZLLL() || C20982016wx.LIZJ()) && (interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI()) != null) {
            interfaceC20906416klLJJIFFI.mf(0, -1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        boolean z;
        String strGl1;
        boolean z2;
        Object obj;
        Map<String, String> mapEmptyMap;
        Long lValueOf;
        Long lValueOf2;
        String str2;
        String strLIZ;
        C20874816ff c20874816ffS1;
        boolean z3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        boolean z4;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Map<String, String> mapEmptyMap2;
        boolean zBooleanValue;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        float f;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xwj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.btnBack = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zrk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.switchShowExtScore = (Switch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zrl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.switchShowExtScoreContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cf1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.btnClearExtScore = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.du4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.clearExtScoreLayout = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.allowApplySwitch = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zm8);
        this.enlargeSwitch = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zm4);
        this.autoStartPropCard = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zm3);
        this.allowInviteSwitch = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zm__res_0x7f0aa72c);
        this.showExtScoreSwitchContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x_k_res_0x7f0a9eb4);
        this.applySwitchContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zm9);
        this.inviteSwitchContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zm_);
        Switch r2 = this.switchShowExtScore;
        if (r2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchShowExtScore");
            r2 = null;
        }
        r2.setChecked(canShowExtScore());
        Switch r0 = this.switchShowExtScore;
        if (r0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchShowExtScore");
            r0 = null;
        }
        boolean zBooleanValue2 = false;
        r0.setClickable(false);
        View view2 = this.switchShowExtScoreContainer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchShowExtScoreContainer");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 72)));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iuh);
        float f2 = 0.4f;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            if (this.isMoreThan4) {
                f = 0.4f;
            } else {
                f = 1.0f;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setAlpha(f);
        }
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        anonymousClass1701.getClass();
        if (!((Boolean) AnonymousClass1701.LJJJ.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[38])).booleanValue() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iuh)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        Switch r10 = this.enlargeSwitch;
        if (r10 != null) {
            if (this.isMoreThan4 && !C170G.LIZJ) {
                zBooleanValue = false;
            } else {
                zBooleanValue = ((Boolean) AnonymousClass1768.LJIIJ.getValue(null, AnonymousClass1768.LIZ[9])).booleanValue();
            }
            r10.setChecked(zBooleanValue);
        }
        Switch r3 = this.enlargeSwitch;
        if (r3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r3, new CompoundButton.OnCheckedChangeListener() { // from class: X.173r
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                    AnchorInLinkSettingDialog.onViewCreated$lambda$17(this.a, compoundButton, z5);
                }
            });
        }
        if (!this.isOrganizer) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.akd);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.akc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x_k_res_0x7f0a9eb4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.du4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11.setVisibility(8);
            }
        }
        if (C20952016s7.LIZ.LIZ(isMobileHorizontal())) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iui);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iui);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 != null) {
                if (!this.isMoreThan4 || C170G.LIZJ) {
                    f2 = 1.0f;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13.setAlpha(f2);
            }
            HashMap map = new HashMap();
            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL != null) {
                mapEmptyMap2 = c20903316kGLJJJJIZL.LJI();
            } else {
                mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
            }
            map.putAll(mapEmptyMap2);
            map.put("channel_id", String.valueOf(this.channelId));
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_default_enlarge_item_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iui);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14.setVisibility(8);
            }
        }
        TextView textView = this.btnClearExtScore;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClearExtScore");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 73)));
        View view3 = this.btnBack;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnBack");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 74)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ssz), new ACListenerS80S0100000_43(this, 25));
        if (!C20467914wE.LIZ.LIZ()) {
            FrameLayout frameLayout = this.showExtScoreSwitchContainer;
            if (frameLayout != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(frameLayout, false);
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.du4);
            if (view_$_findCachedViewById != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(view_$_findCachedViewById, false);
            }
        }
        if (!canShowExtScore()) {
            ViewGroup viewGroup = this.clearExtScoreLayout;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clearExtScoreLayout");
                viewGroup = null;
            }
            viewGroup.setVisibility(8);
        }
        Switch r4 = this.allowInviteSwitch;
        if (r4 != null) {
            C20876516fw controlContext = getControlContext();
            if (controlContext != null && (interfaceC1162204ZtCl1 = controlContext.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
                z4 = true;
            } else {
                z4 = false;
            }
            r4.setChecked(!z4);
        }
        Switch r02 = this.allowInviteSwitch;
        if (r02 != null) {
            r02.setClickable(false);
        }
        View view4 = this.inviteSwitchContainer;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 75)));
        }
        Switch r42 = this.allowApplySwitch;
        if (r42 != null) {
            C20876516fw controlContext2 = getControlContext();
            if (controlContext2 != null && (interfaceC1162204ZtBl1 = controlContext2.bl1()) != null && interfaceC1162204ZtBl1.getValue().booleanValue()) {
                z3 = true;
            } else {
                z3 = false;
            }
            r42.setChecked(!z3);
        }
        Switch r03 = this.allowApplySwitch;
        if (r03 != null) {
            r03.setClickable(false);
        }
        View view5 = this.applySwitchContainer;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 76)));
        }
        if (this.backToLynxRule) {
            str = "rule_panel";
        } else {
            str = "connection_panel";
        }
        C20875616fn c20875616fnLJJJJLI = C20901916k2.LJJJJLI();
        if (c20875616fnLJJJJLI != null && c20875616fnLJJJJLI.Zk1()) {
            z = true;
        } else {
            z = false;
        }
        C20875616fn c20875616fnLJJJJLI2 = C20901916k2.LJJJJLI();
        if (c20875616fnLJJJJLI2 != null) {
            IRoom iRoom = this.room;
            if (iRoom == null) {
                Intrinsics.throwUninitializedPropertyAccessException("room");
                iRoom = null;
            }
            strGl1 = c20875616fnLJJJJLI2.gl1(C1639270seQ.LIZ(iRoom.getOwner()));
        } else {
            strGl1 = null;
        }
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            Switch r04 = this.allowInviteSwitch;
            if (r04 != null && r04.isChecked()) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str3 = "open";
            if (z2) {
                obj = "open";
            } else {
                obj = "shut";
            }
            Switch r05 = this.allowApplySwitch;
            if (r05 == null || !r05.isChecked()) {
                str3 = "shut";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C20900016jj c20900016jjLJIIJJI = c20921316nALJIL.LJIIJJI();
            if (c20900016jjLJIIJJI != null) {
                mapEmptyMap = c20900016jjLJIIJJI.LJIIIIZZ();
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap.putAll(mapEmptyMap);
            C20903816kL c20903816kLLJFF = c20921316nALJIL.LJFF();
            if (c20903816kLLJFF != null) {
                lValueOf = Long.valueOf(c20903816kLLJFF.LIZJ());
            } else {
                lValueOf = null;
            }
            linkedHashMap.put("channel_id", String.valueOf(lValueOf));
            C20903316kG c20903316kGLJIIIZ = c20921316nALJIL.LJIIIZ();
            if (c20903316kGLJIIIZ != null) {
                lValueOf2 = Long.valueOf(c20903316kGLJIIIZ.LJIIJJI());
            } else {
                lValueOf2 = null;
            }
            linkedHashMap.put("pk_id", String.valueOf(lValueOf2));
            C20900016jj c20900016jjLJIIJJI2 = c20921316nALJIL.LJIIJJI();
            if (c20900016jjLJIIJJI2 != null) {
                c20900016jjLJIIJJI2.LJIILLIIL(linkedHashMap);
            }
            linkedHashMap.put("connection_anchor_cnt", c20921316nALJIL.LIZIZ());
            linkedHashMap.put("invite_right_status", obj);
            linkedHashMap.put("apply_right_status", str3);
            linkedHashMap.put("request_page", str);
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            linkedHashMap.put("value_show_switch", str2);
            String strLJII = "";
            if (strGl1 == null) {
                strGl1 = "";
            }
            linkedHashMap.put("value", strGl1);
            InterfaceC20901816k1 interfaceC20901816k1 = c20921316nALJIL.LIZJ;
            if (interfaceC20901816k1 == null || (c20874816ffS1 = interfaceC20901816k1.S1()) == null || (strLIZ = c20874816ffS1.LIZ()) == null) {
                strLIZ = "";
            }
            linkedHashMap.put("invitee_value", strLIZ);
            C20903816kL c20903816kLLJFF2 = c20921316nALJIL.LJFF();
            if (c20903816kLLJFF2 != null) {
                strLJII = c20903816kLLJFF2.LJII();
            }
            linkedHashMap.put("invitee_list", strLJII);
            C1148580fsz c1148580fsz2 = new C1148580fsz();
            new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX2 = new C20936016pX();
            c20936016pX2.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
            RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
            if (objLJFF2 != null) {
                ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_connection_setting_panel_show", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        Switch r32 = this.autoStartPropCard;
        if (r32 != null) {
            if (!this.isMoreThan4) {
                zBooleanValue2 = ((Boolean) AnonymousClass1768.LJIJI.getValue(null, AnonymousClass1768.LIZ[18])).booleanValue();
            }
            r32.setChecked(zBooleanValue2);
        }
        Switch r1 = this.autoStartPropCard;
        if (r1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r1, new CompoundButton.OnCheckedChangeListener() { // from class: X.173s
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                    AnchorInLinkSettingDialog.onViewCreated$lambda$32(this.a, compoundButton, z5);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3915, viewGroup, false);
    }

    public static final void onViewCreated$lambda$17(AnchorInLinkSettingDialog anchorInLinkSettingDialog, CompoundButton compoundButton, boolean z) {
        Map<String, String> mapEmptyMap;
        String str;
        Disposable disposableSubscribe;
        if (anchorInLinkSettingDialog.isMoreThan4 && !C170G.LIZJ) {
            C21198317qk.LIZ(R.string.__res_0x7f11a722, 0);
            Switch r1 = anchorInLinkSettingDialog.enlargeSwitch;
            if (r1 != null) {
                r1.setChecked(!z);
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put("accept_big_small_layout", Boolean.valueOf(z));
        InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
        IRoom iRoom = anchorInLinkSettingDialog.room;
        String secUid = null;
        if (iRoom == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            iRoom = null;
        }
        long id = iRoom.getId();
        IRoom iRoom2 = anchorInLinkSettingDialog.room;
        if (iRoom2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            iRoom2 = null;
        }
        IBaseUser owner = iRoom2.getOwner();
        if (owner != null) {
            secUid = owner.getSecUid();
        }
        Observable observableLJJIZ = interfaceC20981816wvLIZ.LJJIZ(8, secUid, id, map);
        if (observableLJJIZ != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableLJJIZ.compose(new C945080aal());
            if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 2), 236))) != null) {
                anchorInLinkSettingDialog.cd.add(disposableSubscribe);
            }
        }
        HashMap map2 = new HashMap();
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            mapEmptyMap = c20903316kGLJJJJIZL.LJI();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        map2.putAll(mapEmptyMap);
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        map2.put("click_type", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_default_enlarge_item_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void onViewCreated$lambda$32(AnchorInLinkSettingDialog anchorInLinkSettingDialog, CompoundButton compoundButton, boolean z) {
        Map<String, String> mapEmptyMap;
        String str;
        Disposable disposableSubscribe;
        if (anchorInLinkSettingDialog.isMoreThan4) {
            C21198317qk.LIZ(R.string.__res_0x7f11a722, 0);
            Switch r1 = anchorInLinkSettingDialog.autoStartPropCard;
            if (r1 != null) {
                r1.setChecked(!z);
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put("auto_start_prop_card", Boolean.valueOf(z));
        if (anchorInLinkSettingDialog.room == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
        }
        InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
        IRoom iRoom = anchorInLinkSettingDialog.room;
        String secUid = null;
        IRoom iRoom2 = null;
        if (iRoom == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            iRoom = null;
        }
        long id = iRoom.getId();
        IRoom iRoom3 = anchorInLinkSettingDialog.room;
        if (iRoom3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            iRoom3 = null;
        }
        if (iRoom3.getOwner() != null) {
            IRoom iRoom4 = anchorInLinkSettingDialog.room;
            if (iRoom4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("room");
            } else {
                iRoom2 = iRoom4;
            }
            IBaseUser owner = iRoom2.getOwner();
            Intrinsics.checkNotNull(owner);
            secUid = owner.getSecUid();
        }
        Observable observableLJJIZ = interfaceC20981816wvLIZ.LJJIZ(9, secUid, id, map);
        if (observableLJJIZ != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableLJJIZ.compose(new C945080aal());
            if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 3), 237))) != null) {
                anchorInLinkSettingDialog.cd.add(disposableSubscribe);
            }
        }
        HashMap map2 = new HashMap();
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            mapEmptyMap = c20903316kGLJJJJIZL.LJI();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        map2.putAll(mapEmptyMap);
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        map2.put("switch", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_buffer_card_use_setting_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
