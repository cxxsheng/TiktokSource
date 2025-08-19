package com.bytedance.android.livesdk.interactivity.api.anchorsetting;

import X.C1441405dp;
import X.C1442105dw;
import X.C1637570sbg;
import X.C2359291HGy;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1621510sBm;
import X.InterfaceC1950507dk;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.LivePrivilegeSettingApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.AudioCommentApi;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.CommentSettingDialog;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public final class CommentSettingDialog extends LiveDialogFragment {
    public static final C1441405dp Companion = new C1441405dp();
    public int changedCommentSwitch;
    public DataCenter dataCenter;
    public InterfaceC1950507dk dialogAbility;
    public final Map<Integer, Integer> follow2idMap;
    public boolean hasSendComment;
    public boolean hasSendDismissLog;
    public final Map<Integer, Integer> id2followMap;
    public final int initCommentSwitch;
    public boolean isMediaLiveMode;
    public boolean isPaidLive;
    public boolean isPreview;
    public long paidLiveTicketId;
    public long roomId;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String paidLiveTicketName = "";
    public Map<String, String> logParams = new LinkedHashMap();

    @JvmStatic
    public static final void open(Context context, boolean z, boolean z2, DataCenter dataCenter, InterfaceC1950507dk interfaceC1950507dk, boolean z3, long j, String str, Map<String, String> map) {
        Companion.getClass();
        C1441405dp.LIZ(context, z, z2, dataCenter, interfaceC1950507dk, z3, j, str, map);
    }

    public final int getChangedCommentSwitch() {
        return this.changedCommentSwitch;
    }

    public final Map<Integer, Integer> getFollow2idMap() {
        return this.follow2idMap;
    }

    public final Map<Integer, Integer> getId2followMap() {
        return this.id2followMap;
    }

    public final int getInitCommentSwitch() {
        return this.initCommentSwitch;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void sendCommentSetting() {
        Ref.IntRef intRef = new Ref.IntRef();
        int i = this.changedCommentSwitch;
        intRef.element = i;
        if (i != this.initCommentSwitch && !this.hasSendComment) {
            this.hasSendComment = true;
            Observable<C941030aUE<Object>> observableUpdateAudioChatSwitch = ((AudioCommentApi) LiveClient.get().getService(AudioCommentApi.class)).updateAudioChatSwitch(this.roomId, 46, intRef.element, null);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableUpdateAudioChatSwitch.compose(new C945080aal()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS475S0200000_2(intRef, this, 10), 73), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(58), 73));
        }
    }

    public CommentSettingDialog() {
        Integer numValueOf = Integer.valueOf(R.id.jc3);
        Integer numValueOf2 = Integer.valueOf(R.id.jc8);
        Integer numValueOf3 = Integer.valueOf(R.id.jen);
        this.id2followMap = MapsKt__MapsKt.mapOf(TuplesKt.to(numValueOf, 9), TuplesKt.to(numValueOf2, 3), TuplesKt.to(numValueOf3, 5));
        this.follow2idMap = MapsKt__MapsKt.mapOf(TuplesKt.to(9, numValueOf), TuplesKt.to(3, numValueOf2), TuplesKt.to(5, numValueOf3));
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_SETTING_COMMENT_V2_CHAT_SWITCH;
        Integer numLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        this.initCommentSwitch = numLIZ.intValue();
        Integer numLIZ2 = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ2, "getValue(...)");
        this.changedCommentSwitch = numLIZ2.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logCommentDialogDismiss() {
        /*
            r8 = this;
            boolean r0 = r8.hasSendDismissLog
            if (r0 == 0) goto L5
            return
        L5:
            r7 = 1
            r8.hasSendDismissLog = r7
            com.bytedance.android.livesdk.log.ILiveLogger r3 = X.C2359291HGy.LIZLLL()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r1 = "enter_from_merge"
            java.lang.String r0 = "direct_shoot"
            r2.put(r1, r0)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "live_anchor_setting_page"
            r2.put(r1, r0)
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            java.lang.String r1 = r0.getCurrentUserIdStr()
            java.lang.String r0 = "anchor_id"
            r2.put(r0, r1)
            long r0 = r8.roomId
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "room_id"
            r2.put(r0, r1)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r4 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_SETTING_COMMENT_V2_CHAT_SWITCH
            java.lang.Object r0 = r4.LIZ()
            java.lang.Integer r0 = (java.lang.Integer) r0
            java.lang.String r5 = "0"
            java.lang.String r6 = "1"
            if (r0 == 0) goto Ld8
            int r0 = r0.intValue()
            if (r0 != r7) goto Ld8
            r1 = r5
        L54:
            java.lang.String r0 = "comment_right"
            r2.put(r0, r1)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_SETTING_COMMENT_V2_AUDIO_CHAT_OPEN
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Ld6
            r1 = r6
        L68:
            java.lang.String r0 = "speak_right"
            r2.put(r0, r1)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_SETTING_PAID_LIVE_TRIAL_USER_CHAT
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Ld4
            r1 = r6
        L7c:
            java.lang.String r0 = "unpaid_right"
            r2.put(r0, r1)
            java.lang.Object r4 = r4.LIZ()
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto Ld1
            int r1 = r4.intValue()
            r0 = 9
            if (r1 != r0) goto Lbd
            java.lang.String r1 = "all"
        L93:
            java.lang.String r0 = "group"
            r2.put(r0, r1)
            boolean r0 = r8.isPaidLive
            if (r0 == 0) goto L9d
            r5 = r6
        L9d:
            java.lang.String r0 = "is_paidlive"
            r2.put(r0, r5)
            long r0 = r8.paidLiveTicketId
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "ticket_id"
            r2.put(r0, r1)
            java.lang.String r1 = "ticket_name"
            java.lang.String r0 = r8.paidLiveTicketName
            r2.put(r1, r0)
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "livesdk_anchor_interact_right_leave"
            r3.sendLog(r0, r2, r1)
            return
        Lbd:
            int r1 = r4.intValue()
            r0 = 3
            if (r1 != r0) goto Lc7
            java.lang.String r1 = "follow"
            goto L93
        Lc7:
            int r1 = r4.intValue()
            r0 = 5
            if (r1 != r0) goto Ld1
            java.lang.String r1 = "fans"
            goto L93
        Ld1:
            java.lang.String r1 = "null"
            goto L93
        Ld4:
            r1 = r5
            goto L7c
        Ld6:
            r1 = r5
            goto L68
        Ld8:
            r1 = r6
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.api.anchorsetting.CommentSettingDialog.logCommentDialogDismiss():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logCommentGroupClick() {
        /*
            r5 = this;
            com.bytedance.android.livesdk.log.ILiveLogger r3 = X.C2359291HGy.LIZLLL()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r1 = "enter_from_merge"
            java.lang.String r0 = "direct_shoot"
            r2.put(r1, r0)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "live_anchor_setting_page"
            r2.put(r1, r0)
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            java.lang.String r1 = r0.getCurrentUserIdStr()
            java.lang.String r0 = "anchor_id"
            r2.put(r0, r1)
            long r0 = r5.roomId
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "room_id"
            r2.put(r0, r1)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_SETTING_COMMENT_V2_CHAT_SWITCH
            java.lang.Object r4 = r0.LIZ()
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L8d
            int r1 = r4.intValue()
            r0 = 9
            if (r1 != r0) goto L79
            java.lang.String r1 = "all"
        L4b:
            java.lang.String r0 = "group"
            r2.put(r0, r1)
            boolean r0 = r5.isPaidLive
            if (r0 == 0) goto L76
            java.lang.String r1 = "1"
        L56:
            java.lang.String r0 = "is_paidlive"
            r2.put(r0, r1)
            long r0 = r5.paidLiveTicketId
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "ticket_id"
            r2.put(r0, r1)
            java.lang.String r1 = "ticket_name"
            java.lang.String r0 = r5.paidLiveTicketName
            r2.put(r1, r0)
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "livesdk_anchor_comment_group_click"
            r3.sendLog(r0, r2, r1)
            return
        L76:
            java.lang.String r1 = "0"
            goto L56
        L79:
            int r1 = r4.intValue()
            r0 = 3
            if (r1 != r0) goto L83
            java.lang.String r1 = "follow"
            goto L4b
        L83:
            int r1 = r4.intValue()
            r0 = 5
            if (r1 != r0) goto L8d
            java.lang.String r1 = "fans"
            goto L4b
        L8d:
            java.lang.String r1 = "null"
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.api.anchorsetting.CommentSettingDialog.logCommentGroupClick():void");
    }

    private final void initViews() {
        int i;
        boolean z;
        int i2;
        Integer num;
        boolean z2;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Boolean bool;
        Boolean bool2;
        int i3;
        boolean zBooleanValue3;
        Boolean bool3;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.sz1);
        int i4 = 0;
        if (this.isPaidLive) {
            i = 0;
        } else {
            i = 8;
        }
        view_$_findCachedViewById.setVisibility(i);
        LiveSwitchButton liveSwitchButton = (LiveSwitchButton) _$_findCachedViewById(R.id.sz2);
        Boolean boolLIZ = LivePluginProperties.LIVE_SETTING_PAID_LIVE_TRIAL_USER_CHAT.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        liveSwitchButton.setChecked(boolLIZ.booleanValue());
        ((LiveSwitchButton) _$_findCachedViewById(R.id.sz2)).setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.05df
            @Override // X.InterfaceC1621510sBm
            public final void onCheckedChanged(LiveSwitchButton liveSwitchButton2, boolean z3) {
                int i5;
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SETTING_PAID_LIVE_TRIAL_USER_CHAT;
                Boolean boolValueOf = Boolean.valueOf(z3);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, boolValueOf);
                AudioCommentApi audioCommentApi = (AudioCommentApi) LiveClient.get().getService(AudioCommentApi.class);
                long j = this.a.roomId;
                if (z3) {
                    i5 = 53;
                } else {
                    i5 = 54;
                }
                Observable<C941030aUE<Object>> observableUpdateAudioChatSwitch = audioCommentApi.updateAudioChatSwitch(j, i5, 0, null);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                observableUpdateAudioChatSwitch.compose(new C945080aal()).subscribe(new LiveEmptyObserver());
            }
        });
        _$_findCachedViewById(R.id.ue5).setVisibility(0);
        _$_findCachedViewById(R.id.ecl).setVisibility(0);
        _$_findCachedViewById(R.id.j_0_res_0x7f0a459d).setVisibility(0);
        LiveSwitchButton liveSwitchButton2 = (LiveSwitchButton) _$_findCachedViewById(R.id.ecp);
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_SETTING_COMMENT_V2_CHAT_SWITCH;
        Integer numLIZ = pluginProperty.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1) {
            z = false;
        } else {
            z = true;
        }
        liveSwitchButton2.setChecked(z);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.ecn);
        Integer numLIZ2 = pluginProperty.LIZ();
        if (numLIZ2 != null && numLIZ2.intValue() == 1) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        view_$_findCachedViewById2.setVisibility(i2);
        ((LiveSwitchButton) _$_findCachedViewById(R.id.ecp)).setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.05ds
            @Override // X.InterfaceC1621510sBm
            public final void onCheckedChanged(LiveSwitchButton liveSwitchButton3, boolean z3) {
                Integer num2;
                if (z3) {
                    this.a._$_findCachedViewById(R.id.ecn).setVisibility(0);
                    this.a.setChangedCommentSwitch(9);
                    if (this.a.getChangedCommentSwitch() != 1 && (num2 = this.a.getFollow2idMap().get(Integer.valueOf(this.a.getChangedCommentSwitch()))) != null) {
                        ((RadioGroup) this.a._$_findCachedViewById(R.id.j_0_res_0x7f0a459d)).check(num2.intValue());
                        return;
                    }
                    return;
                }
                this.a._$_findCachedViewById(R.id.ecn).setVisibility(8);
                this.a.setChangedCommentSwitch(1);
            }
        });
        Integer numLIZ3 = pluginProperty.LIZ();
        if ((numLIZ3 == null || numLIZ3.intValue() != 1) && (num = this.follow2idMap.get(pluginProperty.LIZ())) != null) {
            ((RadioGroup) _$_findCachedViewById(R.id.j_0_res_0x7f0a459d)).check(num.intValue());
        }
        ((RadioGroup) _$_findCachedViewById(R.id.j_0_res_0x7f0a459d)).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.05dt
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i5) {
                int changedCommentSwitch;
                CommentSettingDialog commentSettingDialog = this.LIZ;
                Integer num2 = commentSettingDialog.getId2followMap().get(Integer.valueOf(i5));
                if (num2 != null) {
                    changedCommentSwitch = num2.intValue();
                } else {
                    changedCommentSwitch = this.LIZ.getChangedCommentSwitch();
                }
                commentSettingDialog.setChangedCommentSwitch(changedCommentSwitch);
                this.LIZ.logCommentGroupClick();
            }
        });
        PluginProperty<Integer> pluginProperty2 = LivePluginProperties.LIVE_SETTING_COMMENT_ROOM_CHANNEL_SWITCH;
        Integer numLIZ4 = pluginProperty2.LIZ();
        if (numLIZ4 != null && numLIZ4.intValue() == 0) {
            _$_findCachedViewById(R.id.wfp).setVisibility(8);
            _$_findCachedViewById(R.id.wfj).setVisibility(8);
            _$_findCachedViewById(R.id.wfi).setVisibility(8);
        } else {
            _$_findCachedViewById(R.id.wfp).setVisibility(0);
            _$_findCachedViewById(R.id.wfj).setVisibility(0);
            _$_findCachedViewById(R.id.wfi).setVisibility(0);
        }
        LiveSwitchButton liveSwitchButton3 = (LiveSwitchButton) _$_findCachedViewById(R.id.wfq);
        Integer numLIZ5 = pluginProperty2.LIZ();
        if (numLIZ5 != null && numLIZ5.intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        liveSwitchButton3.setChecked(z2);
        ((LiveSwitchButton) _$_findCachedViewById(R.id.wfq)).setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.05de
            @Override // X.InterfaceC1621510sBm
            public final void onCheckedChanged(LiveSwitchButton liveSwitchButton4, boolean z3) {
                InterfaceC1485280oe3 interfaceC1485280oe3User;
                String currentUserIdStr;
                InterfaceC1485280oe3 interfaceC1485280oe3User2;
                String currentUserIdStr2;
                String str = "0";
                if (z3) {
                    PluginProperty<Integer> pluginProperty3 = LivePluginProperties.LIVE_SETTING_COMMENT_ROOM_CHANNEL_SWITCH;
                    pluginProperty3.getClass();
                    C289910BHu.LJ(pluginProperty3, 1);
                    ToastUtil.centerToast(R.string.__res_0x7f11ae49);
                    Observable<C941030aUE<Object>> observableUpdateAudioChatSwitch = ((AudioCommentApi) LiveClient.get().getService(AudioCommentApi.class)).updateAudioChatSwitch(this.a.roomId, 30, 0, null);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    observableUpdateAudioChatSwitch.compose(new C945080aal()).subscribe(new LiveEmptyObserver());
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    HashMap map = new HashMap();
                    IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                    if (iUserService != null && (interfaceC1485280oe3User2 = iUserService.user()) != null && (currentUserIdStr2 = interfaceC1485280oe3User2.getCurrentUserIdStr()) != null) {
                        str = currentUserIdStr2;
                    }
                    map.put("anchor_id", str);
                    map.put("set_result", "on");
                    iLiveLoggerLIZLLL.sendLog("livesdk_chat_channel_anchor_set", map, new C274780Aj3(), Room.class);
                    return;
                }
                PluginProperty<Integer> pluginProperty4 = LivePluginProperties.LIVE_SETTING_COMMENT_ROOM_CHANNEL_SWITCH;
                pluginProperty4.getClass();
                C289910BHu.LJ(pluginProperty4, 2);
                ToastUtil.centerToast(R.string.__res_0x7f11ae44);
                Observable<C941030aUE<Object>> observableUpdateAudioChatSwitch2 = ((AudioCommentApi) LiveClient.get().getService(AudioCommentApi.class)).updateAudioChatSwitch(this.a.roomId, 31, 0, null);
                C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                observableUpdateAudioChatSwitch2.compose(new C945080aal()).subscribe(new LiveEmptyObserver());
                ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
                HashMap map2 = new HashMap();
                IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService2 != null && (interfaceC1485280oe3User = iUserService2.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
                    str = currentUserIdStr;
                }
                map2.put("anchor_id", str);
                map2.put("set_result", "off");
                iLiveLoggerLIZLLL2.sendLog("livesdk_chat_channel_anchor_set", map2, new C274780Aj3(), Room.class);
            }
        });
        final DataCenter dataCenter = this.dataCenter;
        if (this.isPreview) {
            Boolean boolLIZ2 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_AUDIO_CHAT_OPEN.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
            zBooleanValue = boolLIZ2.booleanValue();
            ((LiveSwitchButton) _$_findCachedViewById(R.id.a9t)).setChecked(zBooleanValue);
            LiveSwitchButton liveSwitchButton4 = (LiveSwitchButton) _$_findCachedViewById(R.id.a7n);
            Boolean boolLIZ3 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_AUDIO_AUTO_PLAY.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ3, "getValue(...)");
            liveSwitchButton4.setChecked(boolLIZ3.booleanValue());
        } else {
            if (dataCenter != null && (bool2 = (Boolean) dataCenter.get("data_room_audio_comment_enable", (String) Boolean.TRUE)) != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                zBooleanValue = true;
            }
            ((LiveSwitchButton) _$_findCachedViewById(R.id.a9t)).setChecked(zBooleanValue);
            LiveSwitchButton liveSwitchButton5 = (LiveSwitchButton) _$_findCachedViewById(R.id.a7n);
            if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_room_audio_comment_auto_play", (String) Boolean.TRUE)) != null) {
                zBooleanValue2 = bool.booleanValue();
            } else {
                zBooleanValue2 = true;
            }
            liveSwitchButton5.setChecked(zBooleanValue2);
        }
        ((LiveSwitchButton) _$_findCachedViewById(R.id.a9t)).setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.05dq
            @Override // X.InterfaceC1621510sBm
            public final void onCheckedChanged(LiveSwitchButton liveSwitchButton6, boolean z3) {
                int i5;
                if (z3) {
                    C2359291HGy.LIZLLL().sendLog("livesdk_open_vocal_message", new C274780Aj3(), Room.class);
                    ToastUtil.centerToast(R.string.__res_0x7f119051);
                    this.a._$_findCachedViewById(R.id.ecj).setVisibility(0);
                    i5 = 26;
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11904f);
                    this.a._$_findCachedViewById(R.id.ecj).setVisibility(8);
                    i5 = 27;
                }
                PluginProperty<Integer> pluginProperty3 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_AUDIO_ACTION;
                Integer numValueOf = Integer.valueOf(i5);
                pluginProperty3.getClass();
                C289910BHu.LJ(pluginProperty3, numValueOf);
                PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_AUDIO_CHAT_OPEN;
                Boolean boolValueOf = Boolean.valueOf(z3);
                pluginProperty4.getClass();
                C289910BHu.LJ(pluginProperty4, boolValueOf);
                Observable<C941030aUE<Object>> observableUpdateAudioChatSwitch = ((AudioCommentApi) LiveClient.get().getService(AudioCommentApi.class)).updateAudioChatSwitch(this.a.roomId, i5, 0, null);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                observableUpdateAudioChatSwitch.compose(new C945080aal()).subscribe(new LiveEmptyObserver());
                DataCenter dataCenter2 = dataCenter;
                if (dataCenter2 != null) {
                    dataCenter2.lambda$put$1("data_room_audio_comment_enable", Boolean.valueOf(z3));
                }
            }
        });
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.ecj);
        if (zBooleanValue) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        view_$_findCachedViewById3.setVisibility(i3);
        ((LiveSwitchButton) _$_findCachedViewById(R.id.a7n)).setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.05dr
            @Override // X.InterfaceC1621510sBm
            public final void onCheckedChanged(LiveSwitchButton liveSwitchButton6, boolean z3) {
                int i5;
                if (z3) {
                    i5 = 28;
                } else {
                    i5 = 29;
                }
                Observable<C941030aUE<Object>> observableUpdateAudioChatSwitch = ((AudioCommentApi) LiveClient.get().getService(AudioCommentApi.class)).updateAudioChatSwitch(this.a.roomId, i5, 0, null);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                observableUpdateAudioChatSwitch.compose(new C945080aal()).subscribe(new LiveEmptyObserver());
                PluginProperty<Integer> pluginProperty3 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_AUDIO_ACTION;
                Integer numValueOf = Integer.valueOf(i5);
                pluginProperty3.getClass();
                C289910BHu.LJ(pluginProperty3, numValueOf);
                PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_AUDIO_AUTO_PLAY;
                Boolean boolValueOf = Boolean.valueOf(z3);
                pluginProperty4.getClass();
                C289910BHu.LJ(pluginProperty4, boolValueOf);
                if (z3) {
                    C2359291HGy.LIZLLL().sendLog("livesdk_open_vocal_message_autoplay", new C274780Aj3(), Room.class);
                }
                DataCenter dataCenter2 = dataCenter;
                if (dataCenter2 != null) {
                    dataCenter2.lambda$put$1("data_room_audio_comment_auto_play", Boolean.valueOf(z3));
                }
            }
        });
        if (new SSettingKey<Integer>() { // from class: X.05du
        }.getValue().intValue() > 1) {
            _$_findCachedViewById(R.id.ue7).setVisibility(0);
            _$_findCachedViewById(R.id.ue__res_0x7f0a8630).setVisibility(0);
            _$_findCachedViewById(R.id.ecu).setVisibility(0);
            if (this.isPreview) {
                Boolean boolLIZ4 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_VIDEO_SHARE_OPEN.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ4, "getValue(...)");
                ((LiveSwitchButton) _$_findCachedViewById(R.id._4jd_res_0x7f0ac624)).setChecked(boolLIZ4.booleanValue());
            } else {
                if (dataCenter != null && (bool3 = (Boolean) dataCenter.get("data_room_video_comment_share_enable", (String) Boolean.TRUE)) != null) {
                    zBooleanValue3 = bool3.booleanValue();
                } else {
                    zBooleanValue3 = true;
                }
                ((LiveSwitchButton) _$_findCachedViewById(R.id._4jd_res_0x7f0ac624)).setChecked(zBooleanValue3);
            }
            ((LiveSwitchButton) _$_findCachedViewById(R.id._4jd_res_0x7f0ac624)).setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.05dg
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton6, boolean z3) {
                    int i5;
                    String str;
                    String ownerUserIdString;
                    InterfaceC1162204Zt<Room> room;
                    Room value;
                    if (z3) {
                        ToastUtil.centerToast(R.string.__res_0x7f11b1ff);
                        i5 = 51;
                        str = "on";
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f11b1fd);
                        i5 = 52;
                        str = "off";
                    }
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
                        ownerUserIdString = "0";
                    }
                    CommentSettingDialog commentSettingDialog = this.a;
                    commentSettingDialog.logGuestVideoSendPermissionSwitch(ownerUserIdString, commentSettingDialog.roomId, str);
                    Observable<C941030aUE<Object>> observableUpdateAudioChatSwitch = ((AudioCommentApi) LiveClient.get().getService(AudioCommentApi.class)).updateAudioChatSwitch(this.a.roomId, i5, 0, null);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    observableUpdateAudioChatSwitch.compose(new C945080aal()).subscribe(new LiveEmptyObserver());
                    DataCenter dataCenter2 = dataCenter;
                    if (dataCenter2 != null) {
                        dataCenter2.lambda$put$1("data_room_video_comment_share_enable", Boolean.valueOf(z3));
                    }
                    PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_VIDEO_SHARE_OPEN;
                    Boolean boolValueOf = Boolean.valueOf(z3);
                    pluginProperty3.getClass();
                    C289910BHu.LJ(pluginProperty3, boolValueOf);
                }
            });
        } else {
            _$_findCachedViewById(R.id.ue7).setVisibility(8);
            _$_findCachedViewById(R.id.ue__res_0x7f0a8630).setVisibility(8);
            _$_findCachedViewById(R.id.ecu).setVisibility(8);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.j7o);
        PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_PRIVILEGE_SETTING;
        if (!pluginProperty3.LIZ().booleanValue()) {
            i4 = 8;
        }
        view_$_findCachedViewById4.setVisibility(i4);
        C1442105dw c1442105dw = C1442105dw.LIZ;
        if (!Intrinsics.areEqual(c1442105dw.getValue(), Boolean.TRUE) || this.isMediaLiveMode) {
            _$_findCachedViewById(R.id.ue6).setVisibility(8);
            _$_findCachedViewById(R.id.uqg).setVisibility(8);
            _$_findCachedViewById(R.id.ue4).setVisibility(8);
            _$_findCachedViewById(R.id.j7o).setVisibility(8);
        }
        if (c1442105dw.getValue().booleanValue()) {
            LiveSwitchButton liveSwitchButton6 = (LiveSwitchButton) _$_findCachedViewById(R.id.uqh);
            Boolean boolLIZ5 = pluginProperty3.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ5, "getValue(...)");
            liveSwitchButton6.setChecked(boolLIZ5.booleanValue());
            ((LiveSwitchButton) _$_findCachedViewById(R.id.uqh)).setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.05do
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton7, boolean z3) {
                    if (z3) {
                        this.a._$_findCachedViewById(R.id.j7o).setVisibility(0);
                    } else {
                        this.a._$_findCachedViewById(R.id.j7o).setVisibility(8);
                    }
                    HashMap map = new HashMap();
                    map.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
                    C2359291HGy.LIZLLL().sendLog("livesdk_anchor_danmu_open_button_click", map, new Object[0]);
                    PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_PRIVILEGE_SETTING;
                    Boolean boolValueOf = Boolean.valueOf(z3);
                    pluginProperty4.getClass();
                    C289910BHu.LJ(pluginProperty4, boolValueOf);
                    this.a.sendPrivilegeBarrageSetting(z3);
                }
            });
            TextView textView = (TextView) _$_findCachedViewById(R.id.aly);
            if (textView != null) {
                textView.setSelected(true);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.j7o), new ACListenerS40S0100000_2(this, 713));
    }

    public final void setChangedCommentSwitch(int i) {
        this.changedCommentSwitch = i;
    }

    private final void initDialogUI(View view) {
        DialogUIHelper.INSTANCE.updateUI(true, new ALambdaS833S0100000_2(view, 106));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        sendCommentSetting();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b7e);
        setAnimationType("right");
        setShouldUseNewPanel(true);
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

    public final void sendPrivilegeBarrageSetting(boolean z) {
        Integer numLIZ = LivePluginProperties.LIVE_PRIVILEGE_SETTING_FOLLOW.LIZ();
        Integer numLIZ2 = LivePluginProperties.LIVE_PRIVILEGE_SETTING_FANS.LIZ();
        Integer numLIZ3 = LivePluginProperties.LIVE_PRIVILEGE_SETTING_LIVE.LIZ();
        LivePrivilegeSettingApi livePrivilegeSettingApi = (LivePrivilegeSettingApi) LiveClient.get().getService(LivePrivilegeSettingApi.class);
        Intrinsics.checkNotNull(numLIZ);
        int iIntValue = numLIZ.intValue();
        Intrinsics.checkNotNull(numLIZ2);
        int iIntValue2 = numLIZ2.intValue();
        Intrinsics.checkNotNull(numLIZ3);
        Observable<C941030aUE<Unit>> privilegeBarrageSetting = livePrivilegeSettingApi.setPrivilegeBarrageSetting(z, iIntValue, iIntValue2, numLIZ3.intValue());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        privilegeBarrageSetting.compose(new C945080aal()).subscribe(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(59), 73), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(60), 73));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initDialogUI(view);
        initViews();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3954, viewGroup, false);
    }

    public final void logGuestVideoSendPermissionSwitch(String str, long j, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        str.toString();
        linkedHashMap.put("anchor_id", str);
        linkedHashMap.put("room_id", String.valueOf(j));
        linkedHashMap.put("action_type", str2);
        linkedHashMap.putAll(this.logParams);
        C2359291HGy.LIZLLL().sendLog("livesdk_guest_video_send_permission_switch", linkedHashMap, new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_guest_video_send_permission_switch: actionType=");
        sb.append(str2);
        ALogger.i("LiveVideoCommentPlayLog", StringBuilderCache.release(sb));
    }
}
