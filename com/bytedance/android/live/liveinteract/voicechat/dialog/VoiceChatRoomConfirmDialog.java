package com.bytedance.android.live.liveinteract.voicechat.dialog;

import X.C274780Aj3;
import X.C309360Bxj;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_KTV_REAL_TIME_CHORUS_ENABLE;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class VoiceChatRoomConfirmDialog extends CommonBottomDialog {
    public final Context ctx;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d4346;
    }

    private final boolean isRealTimeChorusEnable() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Map<String, String> anchorABMap;
        String str;
        Integer value2 = LiveConfigSettingKeysCollection$LIVE_KTV_REAL_TIME_CHORUS_ENABLE.INSTANCE.getValue();
        if (value2 != null) {
            if (value2.intValue() == 0) {
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && (anchorABMap = value.getAnchorABMap()) != null && (str = anchorABMap.get("real_time_chorus")) != null && Integer.parseInt(str) > 0) {
                    return true;
                }
                return false;
            }
            if (value2.intValue() != 1 && value2.intValue() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceChatRoomConfirmDialog(Context ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.ctx = ctx;
    }

    public final void onVoiceChatRoomOpenClickEvent(String str) {
        HashMap map = new HashMap();
        map.put("room_type", "radio");
        map.put("live_type", "voice_live");
        map.put("function_type", str);
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_detail";
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        middlewareLiveLoggerInst.sendLog("anchor_audience_connection_open", map, c274780Aj3, IRoom.class);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        View viewFindViewById = findViewById(R.id.dga);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 422));
        }
        View viewFindViewById2 = findViewById(R.id.n2k);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 423));
        }
        View viewFindViewById3 = findViewById(R.id.nyw);
        if (viewFindViewById3 != null) {
            if (isRealTimeChorusEnable()) {
                i = 0;
            } else {
                i = 8;
            }
            viewFindViewById3.setVisibility(i);
        }
        View viewFindViewById4 = findViewById(R.id.nyw);
        if (viewFindViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS40S0100000_2(this, 424));
        }
    }
}
