package com.bytedance.android.livesdk.chatroom.ui;

import X.C07F3;
import X.C1261570ipE;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveTabRecomDialog extends Dialog {
    public final Context cont;
    public TextView gotoseeText;
    public TextView iknowText;
    public final Room room;
    public View rootView;

    public void com_bytedance_android_livesdk_chatroom_ui_LiveTabRecomDialog__hide$___twin___() {
        super.hide();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_LiveTabRecomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_LiveTabRecomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_LiveTabRecomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Context getCont() {
        return this.cont;
    }

    public final TextView getGotoseeText() {
        return this.gotoseeText;
    }

    public final TextView getIknowText() {
        return this.iknowText;
    }

    public final Room getRoom() {
        return this.room;
    }

    public final View getRootView() {
        return this.rootView;
    }

    public void com_bytedance_android_livesdk_chatroom_ui_LiveTabRecomDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveTabRecomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        C07F3.LIZLLL().LIZ();
    }

    public void com_bytedance_android_livesdk_chatroom_ui_LiveTabRecomDialog__onStop$___twin___() {
        super.onStop();
        C07F3.LIZLLL().LJFF();
    }

    public final void setGotoseeText(TextView textView) {
        this.gotoseeText = textView;
    }

    public final void setIknowText(TextView textView) {
        this.iknowText = textView;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveTabRecomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LiveTabRecomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveTabRecomDialog liveTabRecomDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveTabRecomDialog, false);
        }
        liveTabRecomDialog.com_bytedance_android_livesdk_chatroom_ui_LiveTabRecomDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LiveTabRecomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveTabRecomDialog liveTabRecomDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveTabRecomDialog, true);
        }
        liveTabRecomDialog.com_bytedance_android_livesdk_chatroom_ui_LiveTabRecomDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LiveTabRecomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveTabRecomDialog liveTabRecomDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveTabRecomDialog, false);
        }
        liveTabRecomDialog.com_bytedance_android_livesdk_chatroom_ui_LiveTabRecomDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        View view = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.cont), R.layout.__res_0x7f0d3a16, null, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            this.iknowText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.k35);
            this.gotoseeText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j7u);
            setContentView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        this.rootView = view;
        TextView textView = this.iknowText;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 604));
        }
        TextView textView2 = this.gotoseeText;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 605));
        }
    }

    public final void log(int i) {
        String str;
        String str2;
        String idString;
        Map<String, String> map;
        Map<String, String> map2;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str3 = "";
        if (filter == null || (map2 = filter.getMap()) == null || (str = map2.get("enter_from_merge")) == null) {
            str = "";
        }
        if (filter == null || (map = filter.getMap()) == null || (str2 = map.get("enter_method")) == null) {
            str2 = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        User owner = this.room.getOwner();
        if (owner == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        linkedHashMap.put("anchor_id", idString);
        String idStr = this.room.getIdStr();
        if (idStr == null) {
            idStr = "";
        }
        linkedHashMap.put("room_id", idStr);
        linkedHashMap.put("enter_from_merge", str);
        linkedHashMap.put("enter_method", str2);
        linkedHashMap.put("action_type", "click");
        String requestId = this.room.getRequestId();
        if (requestId == null) {
            requestId = "";
        }
        linkedHashMap.put("request_id", requestId);
        String log_pb = this.room.getLog_pb();
        if (log_pb != null) {
            str3 = log_pb;
        }
        linkedHashMap.put("log_pb", str3);
        if (i >= 0) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            linkedHashMap.put("is_landing", String.valueOf(i));
            iLiveLoggerLIZLLL.sendLog("livesdk_livextab_landing_button_click", linkedHashMap, new Object[0]);
            return;
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_livextab_landing_show", linkedHashMap, new Object[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabRecomDialog(Context cont, Room room) {
        super(cont, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(cont, "cont");
        Intrinsics.checkNotNullParameter(room, "room");
        this.cont = cont;
        this.room = room;
    }
}
