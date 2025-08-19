package com.bytedance.android.live.broadcast.liveprocast.ui;

import X.C0PLS;
import X.C2359291HGy;
import X.C647710PLy;
import X.C651540PaH;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ConnectDeviceInfoDialog extends LiveDialogFragment {
    public static final C651540PaH Companion = new Object() { // from class: X.0PaH
    };
    public TextView btnDisconnect;
    public View btnExit;
    public final C647710PLy connectDeviceInfo;
    public TextView tvDeviceName;

    public final C647710PLy getConnectDeviceInfo() {
        return this.connectDeviceInfo;
    }

    private final void initListener() {
        TextView textView = this.btnDisconnect;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnDisconnect");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 223));
        View view2 = this.btnExit;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnExit");
        } else {
            view = view2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 224));
    }

    public ConnectDeviceInfoDialog(C647710PLy connectDeviceInfo) {
        Intrinsics.checkNotNullParameter(connectDeviceInfo, "connectDeviceInfo");
        this.connectDeviceInfo = connectDeviceInfo;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ALogger.d("ConnectDeviceInfoDialog", "onCreate");
        setStyle(1, R.style.__res_0x7f120b79);
    }

    private final void initView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w8a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.tvDeviceName = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.chd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.btnDisconnect = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView = this.tvDeviceName;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDeviceName");
            textView = null;
        }
        String str = this.connectDeviceInfo.LIZ;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bf_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.btnExit = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public final void eventTrack(String str) {
        String str2;
        CopyOnWriteArrayList<LiveProByteSinkManager> copyOnWriteArrayList = LiveProByteSinkManager.LJIIIIZZ;
        Pair[] pairArr = new Pair[4];
        if (C0PLS.LIZIZ(UGCMonitor.TYPE_VIDEO) != null) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[0] = TuplesKt.to("is_live", str2);
        pairArr[1] = TuplesKt.to("click_status", "connected");
        pairArr[2] = TuplesKt.to("click_area", str);
        pairArr[3] = TuplesKt.to("live_type", "video_live");
        C2359291HGy.LIZLLL().sendLog("livesdk_multi_device_live_click", MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initListener();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3e2b, viewGroup, false);
    }
}
