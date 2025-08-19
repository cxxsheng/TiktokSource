package com.bytedance.android.live.revlink.impl.pk.vote;

import X.AbstractC20930516oe;
import X.AnonymousClass1768;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1408090mdY;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C20299114Oc;
import X.C20901916k2;
import X.C20903316kG;
import X.C20903616kJ;
import X.C20903816kL;
import X.C20903916kM;
import X.C20936016pX;
import X.C20936216pZ;
import X.C20954316sU;
import X.C20986516xg;
import X.C21248617yr;
import X.C2481609hD;
import X.C945080aal;
import X.InterfaceC15980067j;
import X.InterfaceC1628450sMy;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import X.InterfaceC20867216eR;
import X.InterfaceC20872216fF;
import X.InterfaceC20906416kl;
import X.InterfaceC20912116lg;
import X.InterfaceC20941316qO;
import X.InterfaceC20981816wv;
import X.InterfaceC20986416xf;
import X.InterfaceC210147175i;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.vote.InteractVoteStartDialog;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleDataConfigResponse;
import com.bytedance.android.livesdk.link.model.ISelfDataConfig;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class InteractVoteStartDialog extends LiveDialogFragment {
    public static final C20986516xg Companion = new Object() { // from class: X.16xg
    };
    public DataCenter mDataCenter;
    public final View.OnClickListener onDurationSelectListener;
    public final Observer<AbstractC20930516oe> pkStateObserver;
    public C20299114Oc selectVoteData;
    public final boolean testTimeEnable;
    public List<? extends IVoteSetting> themeList;
    public InterfaceC20986416xf voteStartListener;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final CompositeDisposable cd = new CompositeDisposable();
    public long selectDuration = 300;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes11.dex */
    public static final class BattleSelfDataType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BattleSelfDataType[] $VALUES;
        public static final BattleSelfDataType BattleSelfDataType_Custom;
        public static final BattleSelfDataType BattleSelfDataType_Vote;
        public int type;

        public static EnumEntries<BattleSelfDataType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static BattleSelfDataType[] values() {
            return (BattleSelfDataType[]) $VALUES.clone();
        }

        static {
            BattleSelfDataType battleSelfDataType = new BattleSelfDataType("BattleSelfDataType_Custom", 0, 0);
            BattleSelfDataType_Custom = battleSelfDataType;
            BattleSelfDataType battleSelfDataType2 = new BattleSelfDataType("BattleSelfDataType_Vote", 1, 1);
            BattleSelfDataType_Vote = battleSelfDataType2;
            BattleSelfDataType[] battleSelfDataTypeArr = {battleSelfDataType, battleSelfDataType2};
            $VALUES = battleSelfDataTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(battleSelfDataTypeArr);
        }

        public final void setType(int i) {
            this.type = i;
        }

        public static BattleSelfDataType valueOf(String str) {
            return (BattleSelfDataType) Enum.valueOf(BattleSelfDataType.class, str);
        }

        public BattleSelfDataType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public final DataCenter getMDataCenter() {
        return this.mDataCenter;
    }

    public final InterfaceC20986416xf getVoteStartListener() {
        return this.voteStartListener;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @JvmStatic
    public static final InteractVoteStartDialog newInstance() {
        Companion.getClass();
        return new InteractVoteStartDialog();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        LiveData<AbstractC20930516oe> liveDataN61;
        super.onDestroy();
        this.cd.dispose();
        InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
        if (interfaceC20912116lgLJJJJ != null && (liveDataN61 = interfaceC20912116lgLJJJJ.n61()) != null) {
            liveDataN61.removeObserver(this.pkStateObserver);
        }
    }

    public final void updateTheme() {
        String str;
        if (this.selectVoteData != null) {
            TextView textView = (TextView) _$_findCachedViewById(R.id._3el_res_0x7f0abf11);
            C20299114Oc c20299114Oc = this.selectVoteData;
            if (c20299114Oc == null || (str = c20299114Oc.LIZIZ) == null) {
                str = "";
            }
            textView.setText(str);
        }
    }

    public InteractVoteStartDialog() {
        C20936216pZ c20936216pZ = C20936216pZ.LIZ;
        c20936216pZ.getClass();
        this.testTimeEnable = ((Boolean) C20936216pZ.LJ.getValue(c20936216pZ, C20936216pZ.LIZIZ[2])).booleanValue();
        this.pkStateObserver = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 154);
        this.onDurationSelectListener = new ACListenerS80S0100000_43(this, 152);
    }

    private final void getThemeList() {
        Disposable disposableSubscribe;
        Observable<ExtraResponse<IBattleDataConfigResponse, Extra>> observableLJJIJ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ).LJJIJ(BattleSelfDataType.BattleSelfDataType_Vote.getType());
        if (observableLJJIJ != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableLJJIJ.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 544), 917), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(270), 918))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
            }
        }
    }

    private final void initView() {
        if (this.testTimeEnable) {
            ((TextView) _$_findCachedViewById(R.id._172_res_0x7f0ab719)).setText("30s");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._172_res_0x7f0ab719), this.onDurationSelectListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._173_res_0x7f0ab71a), this.onDurationSelectListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._174_res_0x7f0ab71b), this.onDurationSelectListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.pq__res_0x7f0a68c7), new ACListenerS80S0100000_43(this, 153));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.iv_back), new ACListenerS80S0100000_43(this, 154));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3am_res_0x7f0abe72), new ACListenerS80S0100000_43(this, 155));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._275_res_0x7f0abd6d), new ACListenerS80S0100000_43(this, 151));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initTheme() {
        String str;
        String voteDes;
        IVoteSetting iVoteSetting;
        IVoteSetting iVoteSetting2;
        List<? extends IVoteSetting> list;
        long jLongValue = ((Number) AnonymousClass1768.LJLL.getValue(null, AnonymousClass1768.LIZ[87])).longValue();
        long voteType = 0;
        String str2 = "";
        if (jLongValue != 0 && (list = this.themeList) != null) {
            for (IVoteSetting iVoteSetting3 : list) {
                if (jLongValue == iVoteSetting3.getVoteType()) {
                    long voteType2 = iVoteSetting3.getVoteType();
                    String voteDes2 = iVoteSetting3.getVoteDes();
                    if (voteDes2 == null) {
                        voteDes2 = "";
                    }
                    this.selectVoteData = new C20299114Oc(voteType2, voteDes2);
                }
            }
        }
        if (this.selectVoteData == null) {
            List<? extends IVoteSetting> list2 = this.themeList;
            if (list2 != null && list2.size() > 0) {
                List<? extends IVoteSetting> list3 = this.themeList;
                if (list3 != null && (iVoteSetting2 = list3.get(0)) != null) {
                    voteType = iVoteSetting2.getVoteType();
                }
                List<? extends IVoteSetting> list4 = this.themeList;
                if (list4 == null || (iVoteSetting = list4.get(0)) == null || (voteDes = iVoteSetting.getVoteDes()) == null) {
                    voteDes = "";
                }
                this.selectVoteData = new C20299114Oc(voteType, voteDes);
            } else {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d0b);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                this.selectVoteData = new C20299114Oc(0L, strLJJIII);
            }
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id._3el_res_0x7f0abf11);
        C20299114Oc c20299114Oc = this.selectVoteData;
        if (c20299114Oc != null && (str = c20299114Oc.LIZIZ) != null) {
            str2 = str;
        }
        textView.setText(str2);
        logShow();
    }

    private final void logShow() {
        String string;
        InterfaceC20941316qO linkUserCenter;
        List<IAnchorLinkUser> onlineUserList;
        String str;
        int iLJFF;
        String str2;
        HashMap map = new HashMap();
        String str3 = "";
        if (C20903616kJ.LIZJ()) {
            string = "2";
        } else {
            InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII == null || (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) == null || (onlineUserList = linkUserCenter.getOnlineUserList()) == null || (string = Integer.valueOf(onlineUserList.size()).toString()) == null) {
                string = "";
            }
        }
        map.put("anchor_connect_status", string);
        if (C20903616kJ.LIZIZ()) {
            str = "pve_participate";
        } else if (C20903616kJ.LIZJ()) {
            str = "pk_participate";
        } else {
            str = "link_participate";
        }
        map.put("source", str);
        C20299114Oc c20299114Oc = this.selectVoteData;
        if (c20299114Oc != null && (str2 = c20299114Oc.LIZIZ) != null) {
            str3 = str2;
        }
        map.put("theme", str3);
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            iLJFF = c20903816kLLJIIIZ.LJFF();
        } else {
            iLJFF = 0;
        }
        map.put("invitee_list", UserListInviteType.LIZ(iLJFF, null));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C20903916kM.LIZIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_vote_setting_panel_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    private final void logThemeSelectClick() {
        String string;
        InterfaceC20941316qO linkUserCenter;
        List<IAnchorLinkUser> onlineUserList;
        String str;
        int iLJFF;
        String str2;
        HashMap map = new HashMap();
        String str3 = "";
        if (C20903616kJ.LIZJ()) {
            string = "2";
        } else {
            InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII == null || (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) == null || (onlineUserList = linkUserCenter.getOnlineUserList()) == null || (string = Integer.valueOf(onlineUserList.size()).toString()) == null) {
                string = "";
            }
        }
        map.put("anchor_connect_status", string);
        if (C20903616kJ.LIZJ()) {
            str = "pk_participate";
        } else {
            str = "link_participate";
        }
        map.put("source", str);
        C20299114Oc c20299114Oc = this.selectVoteData;
        if (c20299114Oc != null && (str2 = c20299114Oc.LIZIZ) != null) {
            str3 = str2;
        }
        map.put("theme", str3);
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            iLJFF = c20903816kLLJIIIZ.LJFF();
        } else {
            iLJFF = 0;
        }
        map.put("invitee_list", UserListInviteType.LIZ(iLJFF, null));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C20903916kM.LIZIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_vote_theme_setting_button_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final Unit getThemeList$lambda$15(Throwable th) {
        return Unit.INSTANCE;
    }

    public final void setMDataCenter(DataCenter dataCenter) {
        this.mDataCenter = dataCenter;
    }

    public final void setVoteStartListener(InterfaceC20986416xf interfaceC20986416xf) {
        this.voteStartListener = interfaceC20986416xf;
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.vote.InteractVoteStartDialog$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, InteractVoteStartDialog.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            ((InteractVoteStartDialog) this.receiver).onMessage(interfaceC1638720sdX);
        }
    }

    public final void onMessage(InterfaceC1638720sdX interfaceC1638720sdX) {
        if (interfaceC1638720sdX != null && (interfaceC1638720sdX instanceof ILinkMicBattleMessageBridge)) {
            dismiss();
        }
    }

    private final void seletct(TextView textView) {
        if (textView != null) {
            textView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0872b2));
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062024));
        }
    }

    private final void unSeletct(TextView textView) {
        if (textView != null) {
            textView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0872b3));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        }
    }

    public final void saveVoteDefaultTheme(C20299114Oc c20299114Oc) {
        if (c20299114Oc != null) {
            Long lValueOf = Long.valueOf(c20299114Oc.LIZ);
            if (lValueOf.longValue() >= 0) {
                AnonymousClass1768.LJJIIJZLJL(lValueOf.longValue());
            }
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Disposable disposableSubscribe;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b77);
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1628450sMy interfaceC1628450sMy = (InterfaceC1628450sMy) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        if (interfaceC1628450sMy != null) {
            C2481609hD.LIZIZ.getClass();
            Observable observableI91 = interfaceC1628450sMy.i91(C2481609hD.LJFF, false, null);
            if (observableI91 != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 919))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
            }
        }
    }

    private final void logClickStartVote(String str) {
        String string;
        InterfaceC20941316qO linkUserCenter;
        List<IAnchorLinkUser> onlineUserList;
        String str2;
        int iLJFF;
        String str3;
        HashMap map = new HashMap();
        String str4 = "";
        if (C20903616kJ.LIZJ()) {
            string = "2";
        } else {
            InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII == null || (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) == null || (onlineUserList = linkUserCenter.getOnlineUserList()) == null || (string = Integer.valueOf(onlineUserList.size()).toString()) == null) {
                string = "";
            }
        }
        map.put("anchor_connect_status", string);
        if (C20903616kJ.LIZJ()) {
            str2 = "pk_participate";
        } else {
            str2 = "link_participate";
        }
        map.put("source", str2);
        C20299114Oc c20299114Oc = this.selectVoteData;
        if (c20299114Oc != null && (str3 = c20299114Oc.LIZIZ) != null) {
            str4 = str3;
        }
        map.put("theme", str4);
        map.put("time_set", String.valueOf(this.selectDuration));
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            iLJFF = c20903816kLLJIIIZ.LJFF();
        } else {
            iLJFF = 0;
        }
        Long lValueOf = null;
        map.put("invitee_list", UserListInviteType.LIZ(iLJFF, null));
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            lValueOf = Long.valueOf(c20903316kGLJJJJIZL.LJIIJJI());
        }
        map.put("pk_id", String.valueOf(lValueOf));
        map.put("click_type", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C20903916kM.LIZIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_vote_setting_panel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    private final void undateDuration(long j) {
        if (j == 30 || j == 300) {
            seletct((TextView) _$_findCachedViewById(R.id._172_res_0x7f0ab719));
            unSeletct((TextView) _$_findCachedViewById(R.id._173_res_0x7f0ab71a));
            unSeletct((TextView) _$_findCachedViewById(R.id._174_res_0x7f0ab71b));
        } else if (j == 600) {
            seletct((TextView) _$_findCachedViewById(R.id._173_res_0x7f0ab71a));
            unSeletct((TextView) _$_findCachedViewById(R.id._172_res_0x7f0ab719));
            unSeletct((TextView) _$_findCachedViewById(R.id._174_res_0x7f0ab71b));
        } else if (j == 900) {
            seletct((TextView) _$_findCachedViewById(R.id._174_res_0x7f0ab71b));
            unSeletct((TextView) _$_findCachedViewById(R.id._172_res_0x7f0ab719));
            unSeletct((TextView) _$_findCachedViewById(R.id._173_res_0x7f0ab71a));
        }
        if (j != 0) {
            this.selectDuration = j;
        }
    }

    public static final void initView$lambda$5(InteractVoteStartDialog interactVoteStartDialog, View view) {
        interactVoteStartDialog.dismiss();
        InterfaceC20906416kl interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI();
        if (interfaceC20906416klLJJIFFI != null) {
            interfaceC20906416klLJJIFFI.mf(0, -1);
        }
    }

    public static final Unit getThemeList$lambda$13(InteractVoteStartDialog interactVoteStartDialog, ExtraResponse extraResponse) {
        List<IVoteSetting> voteConfig;
        ISelfDataConfig selfConfig;
        IBattleDataConfigResponse iBattleDataConfigResponse = (IBattleDataConfigResponse) extraResponse.LIZJ;
        if (iBattleDataConfigResponse != null && (selfConfig = iBattleDataConfigResponse.getSelfConfig()) != null) {
            voteConfig = selfConfig.getVoteConfig();
        } else {
            voteConfig = null;
        }
        interactVoteStartDialog.themeList = voteConfig;
        interactVoteStartDialog.initTheme();
        return Unit.INSTANCE;
    }

    public static final void pkStateObserver$lambda$0(InteractVoteStartDialog interactVoteStartDialog, AbstractC20930516oe abstractC20930516oe) {
        InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
        if (interfaceC20912116lgLJJJJ != null && interfaceC20912116lgLJJJJ.LLLF() && abstractC20930516oe.LIZ()) {
            interactVoteStartDialog.dismiss();
        }
    }

    public static final void initView$lambda$4(final InteractVoteStartDialog interactVoteStartDialog, View view) {
        InteractVoteThemeSelectDialog interactVoteThemeSelectDialog = new InteractVoteThemeSelectDialog();
        interactVoteThemeSelectDialog.setMThemeList(interactVoteStartDialog.themeList);
        interactVoteThemeSelectDialog.setInitSelectVoteData(interactVoteStartDialog.selectVoteData);
        interactVoteThemeSelectDialog.setSelectListener(new InterfaceC210147175i() { // from class: X.175e
            @Override // X.InterfaceC210147175i
            public final void onSelect(C20299114Oc themeData) {
                Intrinsics.checkNotNullParameter(themeData, "themeData");
                InteractVoteStartDialog interactVoteStartDialog2 = this.a;
                interactVoteStartDialog2.selectVoteData = themeData;
                interactVoteStartDialog2.updateTheme();
                InteractVoteStartDialog interactVoteStartDialog3 = this.a;
                interactVoteStartDialog3.saveVoteDefaultTheme(interactVoteStartDialog3.selectVoteData);
            }
        });
        C1408090mdY.LIZ(interactVoteStartDialog.getContext(), interactVoteThemeSelectDialog);
        interactVoteStartDialog.logThemeSelectClick();
    }

    public static final void onDurationSelectListener$lambda$2(InteractVoteStartDialog interactVoteStartDialog, View view) {
        long j;
        int id = view.getId();
        if (id == R.id._172_res_0x7f0ab719) {
            if (interactVoteStartDialog.testTimeEnable) {
                j = 30;
            } else {
                j = 300;
            }
            interactVoteStartDialog.undateDuration(j);
            return;
        }
        if (id == R.id._173_res_0x7f0ab71a) {
            interactVoteStartDialog.undateDuration(600L);
        } else {
            if (id != R.id._174_res_0x7f0ab71b) {
                return;
            }
            interactVoteStartDialog.undateDuration(900L);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        LiveData<AbstractC20930516oe> liveDataN61;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        undateDuration(AnonymousClass1768.LJ());
        initView();
        getThemeList();
        InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
        if (interfaceC20912116lgLJJJJ != null && (liveDataN61 = interfaceC20912116lgLJJJJ.n61()) != null) {
            liveDataN61.observeForever(this.pkStateObserver);
        }
    }

    public static final void initView$lambda$7(InteractVoteStartDialog interactVoteStartDialog, View view) {
        long j;
        String str;
        String strLJJIII;
        long j2;
        IVoteSetting iVoteSetting = (IVoteSetting) C21248617yr.LIZLLL(IVoteSetting.class);
        C20299114Oc c20299114Oc = interactVoteStartDialog.selectVoteData;
        if (c20299114Oc != null) {
            j = c20299114Oc.LIZ;
        } else {
            j = 0;
        }
        iVoteSetting.setVoteType(j);
        C20299114Oc c20299114Oc2 = interactVoteStartDialog.selectVoteData;
        if (c20299114Oc2 == null || (str = c20299114Oc2.LIZIZ) == null) {
            str = "";
        }
        iVoteSetting.setVoteDes(str);
        InterfaceC20986416xf interfaceC20986416xf = interactVoteStartDialog.voteStartListener;
        if (interfaceC20986416xf != null) {
            interfaceC20986416xf.LIZ(interactVoteStartDialog.selectDuration, iVoteSetting);
        }
        long j3 = interactVoteStartDialog.selectDuration;
        Preference preference = AnonymousClass1768.LJLJLLL;
        KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
        preference.setValue(null, kPropertyArr[86], Long.valueOf(j3));
        C20299114Oc c20299114Oc3 = interactVoteStartDialog.selectVoteData;
        if (c20299114Oc3 == null || (strLJJIII = c20299114Oc3.LIZIZ) == null) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d0b);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        }
        AnonymousClass1768.LJLLI.setValue(null, kPropertyArr[88], strLJJIII);
        C20299114Oc c20299114Oc4 = interactVoteStartDialog.selectVoteData;
        if (c20299114Oc4 != null) {
            j2 = c20299114Oc4.LIZ;
        } else {
            j2 = -1;
        }
        AnonymousClass1768.LJJIIJZLJL(j2);
        interactVoteStartDialog.logClickStartVote("start");
        interactVoteStartDialog.dismiss();
    }

    public static final void initView$lambda$8(InteractVoteStartDialog interactVoteStartDialog, View view) {
        String strLJJIII;
        long j;
        long j2 = interactVoteStartDialog.selectDuration;
        Preference preference = AnonymousClass1768.LJLJLLL;
        KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
        preference.setValue(null, kPropertyArr[86], Long.valueOf(j2));
        C20299114Oc c20299114Oc = interactVoteStartDialog.selectVoteData;
        if (c20299114Oc == null || (strLJJIII = c20299114Oc.LIZIZ) == null) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d0b);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        }
        AnonymousClass1768.LJLLI.setValue(null, kPropertyArr[88], strLJJIII);
        C20299114Oc c20299114Oc2 = interactVoteStartDialog.selectVoteData;
        if (c20299114Oc2 != null) {
            j = c20299114Oc2.LIZ;
        } else {
            j = -1;
        }
        AnonymousClass1768.LJJIIJZLJL(j);
        interactVoteStartDialog.logClickStartVote("save");
        InterfaceC20906416kl interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI();
        if (interfaceC20906416klLJJIFFI != null) {
            interfaceC20906416klLJJIFFI.mf(0, -1);
        }
        interactVoteStartDialog.dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39da, viewGroup, false);
    }
}
