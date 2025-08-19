package com.bytedance.android.live.broadcast.dialog;

import X.C2359291HGy;
import X.C301350Bko;
import X.InterfaceC301340Bkn;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveBroadcastMirrorSelectDialog extends BaseLiveDialog {
    public final InterfaceC301340Bkn listener;

    public final InterfaceC301340Bkn getListener() {
        return this.listener;
    }

    private final void initViews() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._4_r_res_0x7f0acaf0), new ACListenerS43S0100000_6(this, 69));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._4_o_res_0x7f0acaed), new ACListenerS43S0100000_6(this, 70));
        if (!C301350Bko.LIZ.getValue().booleanValue()) {
            findViewById(R.id.cbc).setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cbc), new ACListenerS43S0100000_6(this, 71));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b5b), new ACListenerS40S0100000_2(this, 201));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3865, (ViewGroup) null));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        initViews();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveBroadcastMirrorSelectDialog(Context context, InterfaceC301340Bkn listener) {
        super(context, true);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void reportCastScreenEvent(String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", str);
        linkedHashMap.put("action_name", str2);
        linkedHashMap.put("result", str3);
        linkedHashMap.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
        C2359291HGy.LIZLLL().sendLog("livesdk_cast_screen", linkedHashMap, new Object[0]);
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            iHostBusiness.monitorPluginInvoke("com.ss.android.ugc.aweme.bytecast");
        }
    }
}
