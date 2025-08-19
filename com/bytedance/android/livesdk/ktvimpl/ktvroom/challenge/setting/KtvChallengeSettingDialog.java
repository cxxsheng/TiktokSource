package com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.setting;

import X.C0BP6;
import X.C0C07;
import X.C0PSE;
import X.C0PSX;
import X.C0PWP;
import X.C0XNL;
import X.C1621630sBy;
import X.C268700AYf;
import X.C270760AcZ;
import X.C271160AdD;
import X.C289910BHu;
import X.C298680BgV;
import X.C298690BgW;
import X.C309360Bxj;
import X.C651400Pa3;
import X.C849740XEz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import Y.AObjectS146S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.model.api.KtvSingingChallengeOptionParamsResponse;
import com.bytedance.android.live.ktv.common.model.bean.ChallengeChangeType;
import com.bytedance.android.live.ktv.common.model.bean.SwitchStatus;
import com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvChallengeSettingViewModel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvChallengeType;
import com.bytedance.android.livesdk.message.model.KtvChallengeTypeConfig;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvChallengeSettingDialog extends BaseKtvDialogFragment implements View.OnClickListener {
    public static final C298680BgV Companion = new Object() { // from class: X.0BgV
    };
    public TextView mChallengeCountTipsText;
    public RecyclerView mChallengeTargetRv;
    public RecyclerView mChallengeTypeRv;
    public TextView mOpenButton;
    public View mRuleButton;
    public KtvChallengeSettingViewModel mViewModel;
    public String source;
    public C849740XEz mChallengeTypeAdapter = new C849740XEz();
    public C849740XEz mChallengeTargetAdapter = new C849740XEz();

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public String getFragmentTag() {
        return "KtvChallengeSettingDialog";
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39e5;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final void openRulePage() {
        Context context = getContext();
        if (context != null) {
            C0BP6.LIZLLL(context, 4, null);
        }
    }

    private final void tryOpenChallenge() {
        C298690BgW.f.getClass();
        if (C271160AdD.LIZLLL() && !C0PSE.LIZ()) {
            Context context = getContext();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a821);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a820);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            LiveDialog liveDialogLJFF = C0PSX.LJFF(context, strLJJIII, strLJJIII2, new ALambdaS837S0100000_6(this, 206), AFLambdaS302S0000000_6.get$arr$(239));
            if (liveDialogLJFF != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialogLJFF);
                return;
            }
            return;
        }
        realOpenChallenge();
    }

    private final void initView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        View rootView = getRootView();
        TextView textView2 = null;
        if (rootView != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.nyi);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.mRuleButton = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        }
        View rootView2 = getRootView();
        if (rootView2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.nyd);
        } else {
            textView = null;
        }
        this.mOpenButton = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        View rootView3 = getRootView();
        if (rootView3 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView3, R.id.nyq);
        } else {
            recyclerView = null;
        }
        this.mChallengeTypeRv = recyclerView;
        View rootView4 = getRootView();
        if (rootView4 != null) {
            recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView4, R.id.nyn);
        } else {
            recyclerView2 = null;
        }
        this.mChallengeTargetRv = recyclerView2;
        RecyclerView recyclerView3 = this.mChallengeTypeRv;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new SSLinearLayoutManager(getContext(), 0));
        }
        this.mChallengeTypeAdapter.LLLLJI(C268700AYf.class, new KtvChallengeSettingViewBinder(this.mViewModel));
        RecyclerView recyclerView4 = this.mChallengeTypeRv;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(this.mChallengeTypeAdapter);
        }
        RecyclerView recyclerView5 = this.mChallengeTargetRv;
        if (recyclerView5 != null) {
            recyclerView5.setLayoutManager(new SSLinearLayoutManager(getContext(), 0));
        }
        this.mChallengeTargetAdapter.LLLLJI(C268700AYf.class, new KtvChallengeSettingViewBinder(this.mViewModel));
        RecyclerView recyclerView6 = this.mChallengeTargetRv;
        if (recyclerView6 != null) {
            recyclerView6.setAdapter(this.mChallengeTargetAdapter);
        }
        View rootView5 = getRootView();
        if (rootView5 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView5, R.id.nx__res_0x7f0a5d4a);
        }
        this.mChallengeCountTipsText = textView2;
        updateChallengeSettingData();
    }

    public final void realOpenChallenge() {
        Long lValueOf;
        Long lValueOf2;
        long jLongValue;
        Long defaultDurationSecond;
        boolean z;
        List<KtvChallengeTypeConfig> challengeTypeConfigList;
        Integer ktvChallengeType;
        int size;
        Pair<Integer, Long> pair;
        KtvChallengeSettingViewModel ktvChallengeSettingViewModel = this.mViewModel;
        Integer numValueOf = null;
        if (ktvChallengeSettingViewModel != null) {
            int iYk1 = ktvChallengeSettingViewModel.Yk1();
            Pair<Integer, Integer> value = ktvChallengeSettingViewModel.a.getValue();
            if (value != null && value.getSecond().intValue() == 3) {
                z = true;
            } else {
                z = false;
            }
            long jLongValue2 = 100;
            if (z && (pair = ktvChallengeSettingViewModel.c) != null && pair.getFirst().intValue() == iYk1) {
                Pair<Integer, Long> pair2 = ktvChallengeSettingViewModel.c;
                if (pair2 != null) {
                    jLongValue2 = pair2.getSecond().longValue();
                }
            } else {
                KtvSingingChallengeOptionParamsResponse ktvSingingChallengeOptionParamsResponse = ktvChallengeSettingViewModel.d;
                if (ktvSingingChallengeOptionParamsResponse != null && (challengeTypeConfigList = ktvSingingChallengeOptionParamsResponse.getChallengeTypeConfigList()) != null) {
                    loop0: while (true) {
                        jLongValue2 = 100;
                        for (KtvChallengeTypeConfig ktvChallengeTypeConfig : challengeTypeConfigList) {
                            if (ktvChallengeTypeConfig.getKtvChallengeType() != null && (ktvChallengeType = ktvChallengeTypeConfig.getKtvChallengeType()) != null && iYk1 == ktvChallengeType.intValue() && value != null && value.getSecond() != null) {
                                int iIntValue = value.getSecond().intValue();
                                List<Long> challengeScoreList = ktvChallengeTypeConfig.getChallengeScoreList();
                                if (challengeScoreList != null) {
                                    size = challengeScoreList.size();
                                } else {
                                    size = 0;
                                }
                                if (iIntValue >= size) {
                                    continue;
                                } else {
                                    List<Long> challengeScoreList2 = ktvChallengeTypeConfig.getChallengeScoreList();
                                    if (challengeScoreList2 != null) {
                                        jLongValue2 = challengeScoreList2.get(value.getSecond().intValue()).longValue();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            lValueOf = Long.valueOf(jLongValue2);
        } else {
            lValueOf = null;
        }
        KtvChallengeSettingViewModel ktvChallengeSettingViewModel2 = this.mViewModel;
        if (ktvChallengeSettingViewModel2 != null) {
            KtvSingingChallengeOptionParamsResponse ktvSingingChallengeOptionParamsResponse2 = ktvChallengeSettingViewModel2.d;
            if (ktvSingingChallengeOptionParamsResponse2 != null && (defaultDurationSecond = ktvSingingChallengeOptionParamsResponse2.getDefaultDurationSecond()) != null) {
                jLongValue = defaultDurationSecond.longValue();
            } else {
                jLongValue = 90;
            }
            lValueOf2 = Long.valueOf(jLongValue);
        } else {
            lValueOf2 = null;
        }
        KtvChallengeSettingViewModel ktvChallengeSettingViewModel3 = this.mViewModel;
        if (ktvChallengeSettingViewModel3 != null) {
            numValueOf = Integer.valueOf(ktvChallengeSettingViewModel3.Yk1());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("score: ");
        sb.append(lValueOf);
        sb.append(", duration: ");
        sb.append(lValueOf2);
        sb.append(", type: ");
        sb.append(numValueOf);
        ALogger.i("KtvChallengeSettingDialog", StringBuilderCache.release(sb));
        if (lValueOf != null && lValueOf2 != null && numValueOf != null) {
            int iIntValue2 = numValueOf.intValue();
            long jLongValue3 = lValueOf2.longValue();
            long jLongValue4 = lValueOf.longValue();
            KtvContext.L1.getClass();
            C0PWP.LJI().Bl1().LIZ(new C651400Pa3(jLongValue4, jLongValue3, ChallengeChangeType.SWITCH_TURN_ON, SwitchStatus.OPEN.getValue(), "sing_challenge_setting_panel", this.source, iIntValue2, 256));
        }
        dismiss();
    }

    public final void updateChallengeSettingData() {
        ArrayList<C268700AYf> arrayList;
        ArrayList arrayList2;
        String strLJJIII;
        boolean z;
        String element;
        Pair<Integer, Integer> value;
        List<KtvChallengeTypeConfig> challengeTypeConfigList;
        List<Long> challengeScoreList;
        C849740XEz c849740XEz = this.mChallengeTypeAdapter;
        KtvChallengeSettingViewModel ktvChallengeSettingViewModel = this.mViewModel;
        if (ktvChallengeSettingViewModel == null || (arrayList = ktvChallengeSettingViewModel.b) == null) {
            arrayList = new ArrayList<>();
        }
        c849740XEz.setItems(arrayList);
        this.mChallengeTypeAdapter.notifyDataSetChanged();
        KtvChallengeSettingViewModel ktvChallengeSettingViewModel2 = this.mViewModel;
        int iYk1 = 0;
        if (ktvChallengeSettingViewModel2 != null) {
            arrayList2 = new ArrayList();
            int iYk12 = ktvChallengeSettingViewModel2.Yk1();
            KtvSingingChallengeOptionParamsResponse ktvSingingChallengeOptionParamsResponse = ktvChallengeSettingViewModel2.d;
            if (ktvSingingChallengeOptionParamsResponse != null && (challengeTypeConfigList = ktvSingingChallengeOptionParamsResponse.getChallengeTypeConfigList()) != null) {
                for (KtvChallengeTypeConfig ktvChallengeTypeConfig : challengeTypeConfigList) {
                    Integer ktvChallengeType = ktvChallengeTypeConfig.getKtvChallengeType();
                    if (ktvChallengeType != null && ktvChallengeType.intValue() == iYk12 && (challengeScoreList = ktvChallengeTypeConfig.getChallengeScoreList()) != null) {
                        Iterator<T> it = challengeScoreList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(new C268700AYf(iYk12, 2, String.valueOf(((Number) it.next()).longValue()), false));
                        }
                    }
                }
            }
            Pair<Integer, Long> pair = ktvChallengeSettingViewModel2.c;
            if (pair != null && pair.getFirst().intValue() == iYk12) {
                z = true;
            } else {
                z = false;
            }
            if (z && (value = ktvChallengeSettingViewModel2.a.getValue()) != null && 3 == value.getSecond().intValue()) {
                element = C1621630sBy.LJJIII(R.string.__res_0x7f119d94);
                Pair<Integer, Long> pair2 = ktvChallengeSettingViewModel2.c;
                if (pair2 != null) {
                    long jLongValue = pair2.getSecond().longValue();
                    if (jLongValue >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        StringBuilder sb = StringBuilderCache.get();
                        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(jLongValue / 10000.0f)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        sb.append(str);
                        sb.append((char) 19975);
                        element = StringBuilderCache.release(sb);
                    } else {
                        element = String.valueOf(jLongValue);
                    }
                }
                Intrinsics.checkNotNullExpressionValue(element, "element");
            } else {
                element = C1621630sBy.LJJIII(R.string.__res_0x7f119d94);
            }
            Intrinsics.checkNotNull(element);
            arrayList2.add(new C268700AYf(iYk12, 2, element, true));
        } else {
            arrayList2 = new ArrayList();
        }
        this.mChallengeTargetAdapter.setItems(arrayList2);
        this.mChallengeTargetAdapter.notifyDataSetChanged();
        KtvChallengeSettingViewModel ktvChallengeSettingViewModel3 = this.mViewModel;
        if (ktvChallengeSettingViewModel3 != null) {
            iYk1 = ktvChallengeSettingViewModel3.Yk1();
        }
        TextView textView = this.mChallengeCountTipsText;
        if (textView != null) {
            if (iYk1 == KtvChallengeType.KTV_CHALLENGE_TYPE_GIFT.getValue()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119dab);
            } else if (iYk1 == KtvChallengeType.KTV_CHALLENGE_TYPE_MIDI.getValue()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119dae);
            } else if (iYk1 == KtvChallengeType.KTV_CHALLENGE_TYPE_LIKE.getValue()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119dad);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119dab);
            }
            textView.setText(strLJJIII);
        }
    }

    public void com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeSettingDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.nyi) {
                openRulePage();
            } else {
                if (numValueOf.intValue() != R.id.nyd) {
                    return;
                }
                tryOpenChallenge();
            }
        }
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        MutableLiveData<Pair<Integer, Integer>> mutableLiveData;
        super.onCreate(bundle);
        KtvChallengeSettingViewModel ktvChallengeSettingViewModel = (KtvChallengeSettingViewModel) ViewModelProviders.of(this).get(KtvChallengeSettingViewModel.class);
        this.mViewModel = ktvChallengeSettingViewModel;
        if (ktvChallengeSettingViewModel != null) {
            ktvChallengeSettingViewModel.Zk1();
        }
        KtvChallengeSettingViewModel ktvChallengeSettingViewModel2 = this.mViewModel;
        if (ktvChallengeSettingViewModel2 != null && (mutableLiveData = ktvChallengeSettingViewModel2.a) != null) {
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 98));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    public static void com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(KtvChallengeSettingDialog ktvChallengeSettingDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ktvChallengeSettingDialog, view);
        } else {
            OperateMonitor.onClick(view, ktvChallengeSettingDialog.getClass().getName());
            com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ktvChallengeSettingDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(KtvChallengeSettingDialog ktvChallengeSettingDialog, View view) {
        String simpleName;
        ktvChallengeSettingDialog.com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeSettingDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(ktvChallengeSettingDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.cha2.set.KtvChallengeSettingDialog", "com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void show(Context context, String source) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        show(context);
        this.source = source;
        PluginProperty<Boolean> pluginProperty = C0C07.LJJIII;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
            String liveType = C270760AcZ.LIZLLL();
            String ownerUserIdString = value.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            long roomId = value.getRoomId();
            String functionType = C270760AcZ.LIZJ();
            Intrinsics.checkNotNullParameter(liveType, "liveType");
            Intrinsics.checkNotNullParameter(functionType, "functionType");
            HashMap map = new HashMap();
            map.put("anchor_id", ownerUserIdString);
            map.put("room_id", String.valueOf(roomId));
            map.put("function_type", KtvLoggerHelper.LJJIJIIJI(functionType));
            map.put("live_type", KtvLoggerHelper.LJJIIZI());
            map.put("source", source);
            MiddlewareLiveLogger.inst().sendLog("livesdk_ktv_sing_challenge_open_settings_page_show", map, new Object[0]);
        }
    }
}
