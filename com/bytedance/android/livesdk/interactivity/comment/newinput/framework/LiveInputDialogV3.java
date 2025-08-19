package com.bytedance.android.livesdk.interactivity.comment.newinput.framework;

import O.O;
import X.AbstractC1582200rAN;
import X.AbstractC212611182c;
import X.C015E;
import X.C07F3;
import X.C1483580obJ;
import X.C1575350qzK;
import X.C1575360qzL;
import X.C1575430qzS;
import X.C1575450qzU;
import X.C1576060r0T;
import X.C1576070r0U;
import X.C1576530r1E;
import X.C1576650r1Q;
import X.C1578250r40;
import X.C1578260r41;
import X.C1582150rAI;
import X.C1582160rAJ;
import X.C1582180rAL;
import X.C1582890rBU;
import X.C1591070rOg;
import X.C1618310s6c;
import X.C1621630sBy;
import X.C274780Aj3;
import X.C944890aaS;
import X.InterfaceC1162204Zt;
import X.InterfaceC1575990r0M;
import X.InterfaceC1577010r20;
import X.InterfaceC1582650rB6;
import X.InterfaceC1584170rDY;
import X.InterfaceC1591810rPs;
import X.ViewOnClickListenerC1575330qzI;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS716S0100000_32;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.common.keyboard.MeasureLinearLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.event.ImageRelatedInfo;
import com.bytedance.android.livesdk.event.ImageSendInfo;
import com.bytedance.android.livesdk.event.MentionInfo;
import com.bytedance.android.livesdk.event.MentionSendInfo;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.comment.data.InputDraftType;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentBusinessType;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentContentType;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentScene;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityTraceMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.InputDescNode;
import com.bytedance.android.livesdk.interactivity.comment.input.PaymentConfirmDialog;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class LiveInputDialogV3 extends DialogFragment implements InterfaceC1577010r20 {
    public static final C1582180rAL Companion = new Object() { // from class: X.0rAL
    };
    public CommentFlowContext commentFlowContext;
    public boolean confirmDialogShowing;
    public final boolean enableTargetCheck;
    public long endTime;
    public DataCenter innerDataCenter;
    public InterfaceC1575990r0M innerInputListener;
    public C1575450qzU inputAttrs;
    public AbstractC1582200rAN inputPanelBridges;
    public final int keyboardCheckDuration;
    public final C1582150rAI keyboardOptConfig;
    public boolean mKeyboardShown;
    public boolean mRestoreKeyboardWhenResume;
    public MeasureLinearLayout rootView;
    public long startSendCommentTime;
    public long startTime;
    public final int DANMU_MAX_LENGTH = 15;
    public List<InputPanelSectionContainer> containerList = new ArrayList();
    public int dismissFrom = -1;

    public void findViewByIds(ViewGroup layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
    }

    public int getLayoutId() {
        return 0;
    }

    public void hideSoftKeyBoard() {
    }

    public void initFramework(ViewGroup layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
    }

    public boolean needDismissDialogAfterSend() {
        return true;
    }

    public void sendLiveInputEvent() {
    }

    @Override // X.InterfaceC1577010r20
    public void updateBanned(boolean z) {
    }

    @Override // X.InterfaceC1577010r20
    public void updateDanmu(boolean z) {
    }

    public final CommentFlowContext getCommentFlowContext() {
        return this.commentFlowContext;
    }

    public final boolean getConfirmDialogShowing() {
        return this.confirmDialogShowing;
    }

    public final List<InputPanelSectionContainer> getContainerList() {
        return this.containerList;
    }

    public final int getDANMU_MAX_LENGTH() {
        return this.DANMU_MAX_LENGTH;
    }

    public final int getDismissFrom() {
        return this.dismissFrom;
    }

    public final boolean getEnableTargetCheck() {
        return this.enableTargetCheck;
    }

    public final DataCenter getInnerDataCenter() {
        return this.innerDataCenter;
    }

    public final InterfaceC1575990r0M getInnerInputListener() {
        return this.innerInputListener;
    }

    public final C1575450qzU getInputAttrs() {
        return this.inputAttrs;
    }

    public final AbstractC1582200rAN getInputPanelBridges() {
        return this.inputPanelBridges;
    }

    public final int getKeyboardCheckDuration() {
        return this.keyboardCheckDuration;
    }

    public final C1582150rAI getKeyboardOptConfig() {
        return this.keyboardOptConfig;
    }

    public boolean getMKeyboardShown() {
        return this.mKeyboardShown;
    }

    public boolean getMRestoreKeyboardWhenResume() {
        return this.mRestoreKeyboardWhenResume;
    }

    public final MeasureLinearLayout getRootView() {
        return this.rootView;
    }

    public LiveInputDialogV3() {
        C1582150rAI value = new SettingKey<C1582150rAI>() { // from class: X.0rAH
            {
                new C1582150rAI();
                new C1582150rAI();
            }
        }.getValue();
        this.keyboardOptConfig = value;
        this.keyboardCheckDuration = value.LIZ();
        this.enableTargetCheck = value.LIZLLL();
    }

    @Override // X.InterfaceC1577010r20
    public void dismissInputDialog() {
        String typeName;
        InputSectionType inputSectionTypeLJJIJIL;
        try {
            InputDescNode inputDescNode = InputDescNode.LastSubTab;
            AbstractC1582200rAN abstractC1582200rAN = this.inputPanelBridges;
            if (abstractC1582200rAN == null || (inputSectionTypeLJJIJIL = abstractC1582200rAN.LJJIJIL()) == null || (typeName = inputSectionTypeLJJIJIL.getTypeName()) == null) {
                typeName = "unknown";
            }
            C1591070rOg.LIZ(inputDescNode, typeName);
            hideSoftKeyBoard();
            dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.fra1.liv422", "disinpdi", "java/lang/Exception", ProfileManager.VERSION);
            C1582890rBU.LIZIZ(O.C("dismiss input dialog V3 exception: ", e.getMessage()));
        }
    }

    public final boolean isAnchor() {
        InterfaceC1591810rPs roomDataContext;
        Boolean boolIsAnchor;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.innerDataCenter, 0L)) != null && (boolIsAnchor = roomDataContext.isAnchor()) != null) {
            return boolIsAnchor.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x022f  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sendComment() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 828
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3.sendComment():void");
    }

    public final void setCommentFlowContext(CommentFlowContext commentFlowContext) {
        this.commentFlowContext = commentFlowContext;
    }

    public final void setConfirmDialogShowing(boolean z) {
        this.confirmDialogShowing = z;
    }

    @Override // X.InterfaceC1577010r20
    public void setDataCenter(DataCenter dataCenter) {
        this.innerDataCenter = dataCenter;
    }

    public final void setDismissFrom(int i) {
        this.dismissFrom = i;
    }

    public final void setInnerDataCenter(DataCenter dataCenter) {
        this.innerDataCenter = dataCenter;
    }

    public final void setInnerInputListener(InterfaceC1575990r0M interfaceC1575990r0M) {
        this.innerInputListener = interfaceC1575990r0M;
    }

    public final void setInputAttrs(C1575450qzU c1575450qzU) {
        this.inputAttrs = c1575450qzU;
    }

    @Override // X.InterfaceC1577010r20
    public void setInputListener(InterfaceC1575990r0M interfaceC1575990r0M) {
        this.innerInputListener = interfaceC1575990r0M;
    }

    public final void setInputPanelBridges(AbstractC1582200rAN abstractC1582200rAN) {
        this.inputPanelBridges = abstractC1582200rAN;
    }

    public void setMKeyboardShown(boolean z) {
        this.mKeyboardShown = z;
    }

    public void setMRestoreKeyboardWhenResume(boolean z) {
        this.mRestoreKeyboardWhenResume = z;
    }

    public final void setRootView(MeasureLinearLayout measureLinearLayout) {
        this.rootView = measureLinearLayout;
    }

    public void dismissInputDialogWith(int i) {
        this.dismissFrom = i;
        dismissInputDialog();
    }

    public final void setContainerList(List<InputPanelSectionContainer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.containerList = list;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        setMRestoreKeyboardWhenResume(getMKeyboardShown());
    }

    @Override // X.InterfaceC1577010r20
    public void updateInput(String str) {
        AbstractC1582200rAN abstractC1582200rAN;
        EditText editText;
        if (str != null && (abstractC1582200rAN = this.inputPanelBridges) != null && (editText = abstractC1582200rAN.LJIIIZ) != null) {
            editText.setText(str);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        MeasureLinearLayout measureLinearLayout = this.rootView;
        if (measureLinearLayout != null) {
            measureLinearLayout.onScreenChange();
        }
        dismissInputDialog();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        setStyle(1, R.style.__res_0x7f120bd1);
        super.onCreate(bundle);
        setCancelable(true);
        this.startTime = System.currentTimeMillis();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog;
        Window window;
        Window window2;
        super.onActivityCreated(bundle);
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setLayout(-1, -1);
        }
        if (PadConfigUtils.LIZJ() && !OrientationUtils.LJI(getActivity()) && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        boolean z = false;
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0rAG
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i == 4) {
                    this.a.setDismissFrom(2);
                    return false;
                }
                return false;
            }
        });
        FragmentActivity activity = getActivity();
        if (activity != null && (window = dialogOnCreateDialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(19);
            boolean zLJIIIIZZ = OrientationUtils.LJIIIIZZ(activity);
            if (PadConfigUtils.LIZJ()) {
                zLJIIIIZZ = OrientationUtils.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity));
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 1) {
                z = true;
            }
            if (PadConfigUtils.LIZJ()) {
                z = !OrientationUtils.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity));
            }
            if (zLJIIIIZZ || (!isAnchor() && !DigHoleScreenUtil.LIZIZ(activity, z, isAnchor()))) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        }
        return dialogOnCreateDialog;
    }

    public HashMap<String, Object> getSendMessageArgs(ITabItem iTabItem) {
        boolean z;
        long jLJIJJ;
        boolean z2;
        long jLJIJJLI;
        C1575360qzL c1575360qzL;
        JsonObject jsonObject;
        C1575360qzL c1575360qzL2;
        C1575430qzS c1575430qzS;
        C1575450qzU c1575450qzULJJJI;
        C1575360qzL c1575360qzL3;
        C1575450qzU c1575450qzULJJJI2;
        C1575360qzL c1575360qzL4;
        HashMap<String, Object> map = new HashMap<>();
        if (iTabItem != null) {
            map.put("danmu_money", Long.valueOf(iTabItem.getDiamondCount()));
        }
        AbstractC1582200rAN abstractC1582200rAN = this.inputPanelBridges;
        if (abstractC1582200rAN != null && (c1575450qzULJJJI2 = abstractC1582200rAN.LJJJI()) != null && (c1575360qzL4 = c1575450qzULJJJI2.LJI) != null) {
            z = c1575360qzL4.LJI;
        } else {
            z = false;
        }
        map.put("is_from_comment_operate_copy", Boolean.valueOf(z));
        long j = this.startSendCommentTime;
        long jLJIJJLI2 = 0;
        if (j > 0) {
            map.put("start_send_time", Long.valueOf(j));
            this.startSendCommentTime = 0L;
        }
        map.put("is_self_click_send", Boolean.TRUE);
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC1582200rAN abstractC1582200rAN2 = this.inputPanelBridges;
        if (abstractC1582200rAN2 != null) {
            jLJIJJ = abstractC1582200rAN2.LJIJJ();
        } else {
            jLJIJJ = 0;
        }
        map.put("user_send_duration", Long.valueOf(jCurrentTimeMillis - jLJIJJ));
        AbstractC1582200rAN abstractC1582200rAN3 = this.inputPanelBridges;
        if (abstractC1582200rAN3 != null && (c1575450qzULJJJI = abstractC1582200rAN3.LJJJI()) != null && (c1575360qzL3 = c1575450qzULJJJI.LJI) != null) {
            z2 = c1575360qzL3.LJIIZILJ;
        } else {
            z2 = false;
        }
        map.put("is_from_click_event", Boolean.valueOf(z2));
        AbstractC1582200rAN abstractC1582200rAN4 = this.inputPanelBridges;
        if (abstractC1582200rAN4 != null) {
            jLJIJJLI = abstractC1582200rAN4.LJIJJLI();
        } else {
            jLJIJJLI = 0;
        }
        if (jLJIJJLI > 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            AbstractC1582200rAN abstractC1582200rAN5 = this.inputPanelBridges;
            if (abstractC1582200rAN5 != null) {
                jLJIJJLI2 = abstractC1582200rAN5.LJIJJLI();
            }
            map.put("associate_show_send_duration", Long.valueOf(jCurrentTimeMillis2 - jLJIJJLI2));
        } else {
            map.put("associate_show_send_duration", 0);
        }
        C1575450qzU c1575450qzU = this.inputAttrs;
        if (c1575450qzU != null && (c1575360qzL2 = c1575450qzU.LJI) != null && (c1575430qzS = c1575360qzL2.LJIIIIZZ) != null) {
            map.putAll(c1575430qzS.LJII);
            map.put("at_user_id", c1575430qzS.LIZLLL);
        }
        AbstractC1582200rAN abstractC1582200rAN6 = this.inputPanelBridges;
        if (abstractC1582200rAN6 != null) {
            map.put("input_comment_type", Integer.valueOf(abstractC1582200rAN6.LJIILIIL));
        }
        C1575450qzU c1575450qzU2 = this.inputAttrs;
        if (c1575450qzU2 != null && (c1575360qzL = c1575450qzU2.LJI) != null && (jsonObject = c1575360qzL.LJIL) != null) {
            map.put("jsb_track_params", jsonObject);
        }
        return map;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String idStr;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Editable text;
        InputDraftType inputDraftType;
        long j;
        EditText editText;
        C1618310s6c c1618310s6c;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.endTime = System.currentTimeMillis();
        C07F3.LIZLLL().LIZJ = false;
        C07F3.LIZLLL().LJFF();
        RxBus.LIZJ().LIZ(new C1483580obJ(0, false));
        AbstractC1582200rAN abstractC1582200rAN = this.inputPanelBridges;
        if (abstractC1582200rAN != null && (c1618310s6c = abstractC1582200rAN.LJIIJJI) != null) {
            c1618310s6c.clear();
        }
        Iterator<InputPanelSectionContainer> it = this.containerList.iterator();
        while (it.hasNext()) {
            Iterator<Map.Entry<InputSectionType, InterfaceC1582650rB6<?, ?>>> it2 = it.next().getSectionProviders().entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getValue().LIZLLL();
            }
        }
        this.containerList.clear();
        long j2 = this.endTime - this.startTime;
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(j2));
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null) {
            iInteractivityInjectService.buildVsRoomLog(null, map);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_comment_panel_duration", map, IRoom.class, C274780Aj3.class);
        InterfaceC1575990r0M interfaceC1575990r0M = this.innerInputListener;
        if (interfaceC1575990r0M != null) {
            AbstractC1582200rAN abstractC1582200rAN2 = this.inputPanelBridges;
            if (abstractC1582200rAN2 != null && (editText = abstractC1582200rAN2.LJIIIZ) != null) {
                text = editText.getText();
            } else {
                text = null;
            }
            C1576650r1Q c1576650r1Q = InputDraftType.Companion;
            CommentFlowContext commentFlowContext = this.commentFlowContext;
            c1576650r1Q.getClass();
            if (commentFlowContext != null && commentFlowContext.LJ == CommentScene.ChatChannel) {
                inputDraftType = InputDraftType.Channel;
            } else {
                inputDraftType = InputDraftType.Default;
            }
            CommentFlowContext commentFlowContext2 = this.commentFlowContext;
            if (commentFlowContext2 != null) {
                j = commentFlowContext2.LIZ;
            } else {
                j = 0;
            }
            C1576060r0T c1576060r0T = new C1576060r0T(text, inputDraftType, j);
            C1575350qzK c1575350qzK = (C1575350qzK) interfaceC1575990r0M;
            ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI = c1575350qzK.LIZ;
            viewOnClickListenerC1575330qzI.A = null;
            C1576070r0U c1576070r0U = viewOnClickListenerC1575330qzI.b1;
            c1576070r0U.getClass();
            c1576070r0U.LIZ.put(c1576060r0T.LIZLLL, c1576060r0T);
            ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI2 = c1575350qzK.LIZ;
            viewOnClickListenerC1575330qzI2.B.LJIIJ = 0;
            if (viewOnClickListenerC1575330qzI2.f3444X) {
                try {
                    if (!C1582890rBU.LIZ.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        StringBuilder sb = new StringBuilder();
                        int size = C1582890rBU.LIZIZ.size();
                        for (int i = 0; i < size; i++) {
                            sb.append(C1582890rBU.LIZJ.format(C1582890rBU.LIZIZ.get(i)));
                            sb.append(Constants.COLON_SEPARATOR);
                            sb.append(C1582890rBU.LIZ.get(i));
                            sb.append("\n");
                            String string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            arrayList.add(string);
                            StringsKt.clear(sb);
                        }
                        C1582890rBU.LIZ.clear();
                        C1582890rBU.LIZIZ.clear();
                        String string2 = arrayList.toString();
                        if (string2 != null) {
                            C1578260r41 c1578260r41 = C1578250r40.LIZ;
                            if (C1578250r40.LIZ.LJI) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("log", string2);
                                C944890aaS c944890aaS = new C944890aaS(0L, null, 0, linkedHashMap, 7);
                                c944890aaS.LIZ(InteractivityMonitor.Event.InputPanelKeyboardLog);
                                c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.InputPanelKeyboardLog);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.com.ke.key13", "gtra1l", "java/lang/Exception", ProfileManager.VERSION);
                    SafetyGuard.ensureNotReachHere("report keyboard log error", null, e);
                }
            }
            C1582890rBU.LIZ.clear();
            C1582890rBU.LIZIZ.clear();
        }
        setMRestoreKeyboardWhenResume(false);
        setMKeyboardShown(false);
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.innerDataCenter, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null) {
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        DataCenter dataCenter = this.innerDataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_click_preview_comment_enter_room", Boolean.FALSE);
        }
        C1575450qzU c1575450qzU = this.inputAttrs;
        if (c1575450qzU != null && c1575450qzU.LJI.LJIJJLI) {
            List<Integer> list = C015E.LIZ;
            if (C015E.LIZ.contains(Integer.valueOf(this.dismissFrom))) {
                ((IMiddlewareLiveService) ServiceManager.LJIIJ(IMiddlewareLiveService.class)).getCurrentInteractionUiAction().excActionBySetting(idStr);
            } else {
                DataCenter dataCenter2 = this.innerDataCenter;
                if (dataCenter2 != null) {
                    dataCenter2.lambda$put$1("data_click_preview_comment_enter_room", Boolean.TRUE);
                }
                ((IMiddlewareLiveService) ServiceManager.LJIIJ(IMiddlewareLiveService.class)).getCurrentInteractionUiAction().showInteractionAndEnterRoom(idStr);
            }
        }
        super.onDismiss(dialog);
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LJIIJ("ttlive_msg", "input dialog V3 dismiss");
        this.innerInputListener = null;
    }

    @Override // X.InterfaceC1577010r20
    public void show(Activity activity, String str) {
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        show(supportFragmentManager, str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Iterator<InputPanelSectionContainer> it = this.containerList.iterator();
        while (it.hasNext()) {
            Iterator<Map.Entry<InputSectionType, InterfaceC1582650rB6<?, ?>>> it2 = it.next().getSectionProviders().entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getValue().LJFF();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        C07F3.LIZLLL().LIZJ = true;
        C07F3.LIZLLL().LIZ();
        super.show(manager, str);
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LJIIJ("ttlive_msg", "input dialog v3 show");
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        C07F3.LIZLLL().LIZJ = true;
        C07F3.LIZLLL().LIZ();
        super.showNow(manager, str);
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LJIIJ("ttlive_msg", "input dialog V3 showNow");
    }

    public void tryRestoreSoftKeyboard(final long j, final int i, final int i2) {
        final EditText editText;
        AbstractC1582200rAN abstractC1582200rAN = this.inputPanelBridges;
        if (abstractC1582200rAN != null && abstractC1582200rAN.LJIIIZ != null && i <= i2 && abstractC1582200rAN != null && (editText = abstractC1582200rAN.LJIIIZ) != null) {
            TimonTransmit.android_view_View_postDelayed(editText, new Runnable() { // from class: X.0rAC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.isResumed() && this.a.getMKeyboardShown() && this.a.getContext() != null) {
                        C1303204wd.LIZIZ(this.a.getContext(), editText);
                        this.a.tryRestoreSoftKeyboard(j, i + 1, i2);
                    } else {
                        C1582890rBU.LIZIZ("V3 tryRestoreSoftKeyboard return");
                    }
                }
            }, j);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        MeasureLinearLayout measureLinearLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getLayoutId(), viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof MeasureLinearLayout) {
            measureLinearLayout = (MeasureLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            measureLinearLayout = null;
        }
        this.rootView = measureLinearLayout;
        if (measureLinearLayout == null) {
            ALogger.e("InputPanelV3", "inflate root view error");
            return null;
        }
        findViewByIds(measureLinearLayout);
        initFramework(measureLinearLayout);
        return this.rootView;
    }

    private final boolean needShowConfirmDialogNormal(final String str, final ITabItem iTabItem, final ImageRelatedInfo imageRelatedInfo, final MentionInfo mentionInfo) {
        Boolean boolLIZ = InterfaceC1584170rDY.LJIILIIL.LIZ();
        Context context = getContext();
        if (context != null) {
            if (boolLIZ.booleanValue() && iTabItem.getDiamondCount() > 0) {
                String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a0ad, C1582160rAJ.LIZ(iTabItem, iTabItem.getStyle()), Integer.valueOf((int) iTabItem.getDiamondCount()), LiveCoinConfigUtils.INSTANCE.getCurrency());
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a0af);
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a0ab);
                final PaymentConfirmDialog paymentConfirmDialog = new PaymentConfirmDialog(context);
                paymentConfirmDialog.bindData(strLJJIII, strLJJIIJ, strLJJIII2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(paymentConfirmDialog.getLeftButton(), new ACListenerS40S0100000_2(paymentConfirmDialog, 745));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(paymentConfirmDialog.getRightButton(), new View.OnClickListener() { // from class: X.0r9a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1581710r9a.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1581710r9a viewOnClickListenerC1581710r9a, View view) {
                        String simpleName;
                        viewOnClickListenerC1581710r9a.getClass();
                        PluginProperty<Boolean> pluginProperty = InterfaceC1584170rDY.LJIILIIL;
                        Boolean boolValueOf = Boolean.valueOf(!paymentConfirmDialog.getCheckBox().isChecked());
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, boolValueOf);
                        this.actualSendTextMessage(str, true, iTabItem.getStyle(), false, this.getSendMessageArgs(iTabItem), imageRelatedInfo, mentionInfo);
                        C1578250r40.LIZ(true);
                        paymentConfirmDialog.dismiss();
                        this.dismissInputDialog();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1581710r9a.toString());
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
                            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.fra1.LiveInputDialogV3$needShowConfirmDialogNormal$1$2", "com_bytedance_android_livesdk_interactivity_comment_newinput_framework_LiveInputDialogV3$needShowConfirmDialogNormal$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(paymentConfirmDialog, new ADListenerS716S0100000_32(this, 1));
                this.confirmDialogShowing = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(paymentConfirmDialog);
                if (C1578250r40.LIZ.LIZLLL) {
                    C944890aaS c944890aaS = new C944890aaS(0L, null, 0, null, 15);
                    c944890aaS.LIZ(InteractivityMonitor.Event.CostConfirmWindowShow);
                    c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.CostConfirmWindowShow);
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final void actualSendTextMessage(String str, boolean z, int i, boolean z2, HashMap<String, Object> map, ImageRelatedInfo imageRelatedInfo, MentionInfo mentionInfo) {
        CommentContentType contentType;
        List<MentionSendInfo> infoList;
        CommentBusinessType businessType;
        List<ImageSendInfo> infoList2;
        CommentFlowContext commentFlowContext = this.commentFlowContext;
        if (commentFlowContext != null) {
            if ((imageRelatedInfo != null && (infoList2 = imageRelatedInfo.getInfoList()) != null && (!infoList2.isEmpty())) || (mentionInfo != null && (infoList = mentionInfo.getInfoList()) != null && (!infoList.isEmpty()))) {
                contentType = CommentContentType.RichText;
            } else {
                contentType = CommentContentType.Text;
            }
            if (z) {
                businessType = CommentBusinessType.Danmu;
            } else {
                businessType = CommentBusinessType.Normal;
            }
            C1576530r1E c1576530r1E = new C1576530r1E();
            c1576530r1E.LIZ = str;
            c1576530r1E.LIZIZ = mentionInfo;
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            Intrinsics.checkNotNullParameter(businessType, "businessType");
            commentFlowContext.LIZJ = CommentFlowContext.State.Send;
            commentFlowContext.LJI = contentType;
            commentFlowContext.LJII = businessType;
            commentFlowContext.LJIIIIZZ = c1576530r1E;
            if (commentFlowContext.LIZ()) {
                C1578250r40.LJ(UGCMonitor.EVENT_COMMENT, "comment flow intercept", null);
                return;
            }
        }
        InterfaceC1575990r0M interfaceC1575990r0M = this.innerInputListener;
        if (interfaceC1575990r0M != null) {
            ((C1575350qzK) interfaceC1575990r0M).LIZ(str, z, i, z2, map, imageRelatedInfo, mentionInfo);
        }
    }
}
